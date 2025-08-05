package com.example.shoppingcart.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.example.shoppingcart.client.ProductCatalogClient;
import com.example.shoppingcart.dto.ShoppingCartDto;
import com.example.shoppingcart.mapper.CartItemMapper;
import com.example.shoppingcart.model.CartItem;
import com.example.shoppingcart.model.ShoppingCart;
import com.example.shoppingcart.model.price.Price;
import com.example.shoppingcart.repository.OfferTrackingRepository;
import com.example.shoppingcart.repository.ShoppingCartRepository;
import com.example.shoppingcart.service.impl.ShoppingCartServiceImpl;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(MockitoExtension.class)
class ShoppingCartServiceTest {

    @Mock
    private ShoppingCartRepository cartRepository;

    @Mock
    private OfferTrackingRepository offerTrackingRepository;

    @Mock
    private ProductCatalogClient productCatalogClient;

    private ShoppingCartService shoppingCartService;

    @BeforeEach
    void setUp() {
        this.shoppingCartService = new ShoppingCartServiceImpl(cartRepository, offerTrackingRepository, productCatalogClient);
    }

    @Test
    void testAddItemToNewCart() {
        String userId = "2";
        CartItem cartItem = new CartItem("123456789", "ADD", new Price(BigDecimal.valueOf(19.99), 1));

        Mockito.when(cartRepository.findByUserId(userId)).thenReturn(Optional.empty());
        Mockito.when(cartRepository.save(Mockito.any(ShoppingCart.class))).thenAnswer(invocationOnMock -> invocationOnMock.getArgument(0));

        ShoppingCartDto savedCart = shoppingCartService.addItem(userId, CartItemMapper.toCartItemDto(cartItem));

        Assertions.assertAll(
          () -> assertEquals(userId, savedCart.userId()),
          () -> assertEquals(1, savedCart.itemList().size()),
          () -> assertEquals(BigDecimal.valueOf(19.99), savedCart.itemList().getFirst().price().getAmount()),
          () -> assertEquals(1, savedCart.itemList().getFirst().price().getRecurrences()),
          () -> assertEquals("ADD", savedCart.itemList().getFirst().action()),
          () -> assertEquals("123456789", savedCart.itemList().getFirst().productId()));
    }

    @Test
    void testRemoveItem() {
        String userId = "2";
        CartItem item = new CartItem("12345", "ADD", new Price(BigDecimal.TEN, 1));
        ShoppingCart cart = new ShoppingCart();
        cart.setUserId(userId);
        List<CartItem> items = new ArrayList<>();
        items.add(item);
        cart.setItemList(items);

        Mockito.when(cartRepository.findByUserId(userId)).thenReturn(Optional.of(cart));
        Mockito.when(cartRepository.save(Mockito.any(ShoppingCart.class))).thenReturn(cart);

        this.shoppingCartService.removeItem(userId, "12345");

        Assertions.assertTrue(cart.getItemList().isEmpty());
        Mockito.verify(cartRepository).save(cart);
    }

    @Test
    void testEvictCart() {
        String userId = "12345";

        final Optional<ShoppingCart> mockCart = Optional.of(new ShoppingCart());
        mockCart.get().setUserId("12345");

        Mockito.when(cartRepository.findByUserId(userId)).thenReturn(mockCart);

        this.shoppingCartService.evictCart(userId);

        Mockito.verify(cartRepository).delete(mockCart.get());
    }

    @Test
    void testGetCartWhenNotExists() {
        Mockito.when(cartRepository.findByUserId("1")).thenReturn(Optional.empty());
        Mockito.when(cartRepository.save(Mockito.any(ShoppingCart.class))).thenReturn(new ShoppingCart("1", new ArrayList<>(), Instant.now(), Instant.now()));

        ShoppingCartDto shoppingCartDto = this.shoppingCartService.getCart("1");

        Assertions.assertEquals("1", shoppingCartDto.userId());
        Assertions.assertTrue(shoppingCartDto.itemList().isEmpty());
        Mockito.verify(cartRepository).save(Mockito.any(ShoppingCart.class));
    }
}
