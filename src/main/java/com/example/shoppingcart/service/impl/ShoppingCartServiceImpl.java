package com.example.shoppingcart.service.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.example.shoppingcart.client.ProductCatalogClient;
import com.example.shoppingcart.client.dto.ProductDto;
import com.example.shoppingcart.dto.CartItemDto;
import com.example.shoppingcart.dto.OfferStatsDto;
import com.example.shoppingcart.dto.ShoppingCartDto;
import com.example.shoppingcart.mapper.CartItemMapper;
import com.example.shoppingcart.mapper.ShoppingCartMapper;
import com.example.shoppingcart.model.OfferActionEvent;
import com.example.shoppingcart.model.ShoppingCart;
import com.example.shoppingcart.repository.OfferTrackingRepository;
import com.example.shoppingcart.repository.ShoppingCartRepository;
import com.example.shoppingcart.service.ShoppingCartService;

import feign.FeignException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
public class ShoppingCartServiceImpl implements ShoppingCartService {

    private static final Logger logger = LoggerFactory.getLogger(ShoppingCartServiceImpl.class);

    private final ShoppingCartRepository shoppingCartRepository;

    private final OfferTrackingRepository offerTrackingRepository;

    private final ProductCatalogClient productCatalogClient;

    public ShoppingCartServiceImpl(final ShoppingCartRepository shoppingCartRepository, final OfferTrackingRepository offerTrackingRepository, final ProductCatalogClient productCatalogClient) {
        this.shoppingCartRepository = shoppingCartRepository;
        this.offerTrackingRepository = offerTrackingRepository;
        this.productCatalogClient = productCatalogClient;
    }

    @Override
    public OfferStatsDto getStats(final String productId, final String action, final Integer days) {
        Instant since = Instant.now().minus(days, ChronoUnit.DAYS);
        long count = this.offerTrackingRepository.countByProductIdAndActionAndTimestampBetween(productId, action, since, Instant.now());
        return new OfferStatsDto(productId, action, count);
    }

    @Override
    public ShoppingCartDto getCart(final String userId) {
        final Optional<ShoppingCart> shoppingCart = this.shoppingCartRepository.findByUserId(userId);
        try {
            ProductDto productDto = this.productCatalogClient.getProduct(userId);   // Do something
            logger.info("Calling Product Catalog service.");
        } catch (final FeignException exception) {
            logger.error("Feign Exception encountered {}", exception.getMessage());
        }

        return shoppingCart.map(ShoppingCartMapper::toShoppingCartDto)
                           .orElseGet(() -> ShoppingCartMapper.toShoppingCartDto(this.createNewCart(userId)));

    }

    @Override
    public ShoppingCartDto addItem(final String userId, final CartItemDto cartItemDto) {
        final Optional<ShoppingCart> shoppingCart = this.shoppingCartRepository.findByUserId(userId);
        if (shoppingCart.isPresent()) {
            shoppingCart.get().addItem(CartItemMapper.toCartItem(cartItemDto));
            shoppingCart.get().setUpdatedAt(Instant.now());
            this.logOfferAction(cartItemDto, userId);
            return ShoppingCartMapper.toShoppingCartDto(this.shoppingCartRepository.save(shoppingCart.get()));
        }
        final ShoppingCart newCart = this.createNewCart(userId);
        newCart.addItem(CartItemMapper.toCartItem(cartItemDto));
        this.logOfferAction(cartItemDto, userId);
        return ShoppingCartMapper.toShoppingCartDto(this.shoppingCartRepository.save(newCart));
    }

    @Override
    public ShoppingCartDto removeItem(final String userId, final String productId) {
        final Optional<ShoppingCart> shoppingCart = this.shoppingCartRepository.findByUserId(userId);
        if (shoppingCart.isPresent()) {
            shoppingCart.get()
                        .getItemList()
                        .removeIf(item -> item.getProductId().equals(productId));
            shoppingCart.get().setUpdatedAt(Instant.now());
            return ShoppingCartMapper.toShoppingCartDto(this.shoppingCartRepository.save(shoppingCart.get()));
        }
        return ShoppingCartMapper.toShoppingCartDto(this.createNewCart(userId));
    }

    @Override
    public boolean evictCart(final String userId) {
        final Optional<ShoppingCart> shoppingCart = this.shoppingCartRepository.findByUserId(userId);
        if (shoppingCart.isPresent()) {
            this.shoppingCartRepository.delete(shoppingCart.get());
            return true;
        }
        return false;
    }

    private ShoppingCart createNewCart(final String userId) {
        final ShoppingCart newCart = new ShoppingCart();
        newCart.setUserId(userId);
        newCart.setCreatedAt(Instant.now());
        newCart.setUpdatedAt(Instant.now());
        return this.shoppingCartRepository.save(newCart);
    }

    private void logOfferAction(final CartItemDto cartItemDto, final String userId) { // won't work, we need to know if it's a purchase, out of scope here
        this.offerTrackingRepository.save(new OfferActionEvent(cartItemDto.productId(), cartItemDto.action(), userId, Instant.now()));
    }

}
