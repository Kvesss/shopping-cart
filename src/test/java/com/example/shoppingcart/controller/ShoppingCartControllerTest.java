package com.example.shoppingcart.controller;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.example.shoppingcart.config.ShoppingCartControllerTestConfig;
import com.example.shoppingcart.dto.CartItemDto;
import com.example.shoppingcart.dto.ShoppingCartDto;
import com.example.shoppingcart.model.price.Price;
import com.example.shoppingcart.service.ShoppingCartService;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ShoppingCartController.class)
@Import(ShoppingCartControllerTestConfig.class)
class ShoppingCartControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ShoppingCartService shoppingCartService;

    @Test
    void testAddItemReturns200() throws Exception {
        String json = """
            {
              "productId": "656511",
              "action": "ADD",
              "price": {
                "amount": 9.99,
                "recurrences": 1
              }
            }
        """;

        mockMvc.perform(post("/api/v1/cart/1/items")
                          .contentType(MediaType.APPLICATION_JSON)
                          .content(json))
               .andExpect(status().isOk());
    }

    @Test
    void testAddItemReturns400() throws Exception {
        String json = """
            {
              "productId": "656511",
              "price": {
                "amount": 9.99,
                "recurrences": 1
              }
            }
        """;

        mockMvc.perform(post("/api/v1/cart/1/items")
                          .contentType(MediaType.APPLICATION_JSON)
                          .content(json))
               .andExpect(status().isBadRequest());
    }

    @Test
    void testGetCartReturnsCart() throws Exception {
        ShoppingCartDto cart = new ShoppingCartDto("1", List.of(
          new CartItemDto("454232", "ADD", new Price(BigDecimal.valueOf(19.99), 2))
        ), Instant.now(), Instant.now());

        Mockito.when(shoppingCartService.getCart("1")).thenReturn(cart);

        mockMvc.perform(get("/api/v1/cart/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.userId").value("1"))
               .andExpect(jsonPath("$.itemList", hasSize(1)))
               .andExpect(jsonPath("$.itemList[0].productId").value("454232"));
    }

    @Test
    void testRemoveItemReturns200() throws Exception {
        ShoppingCartDto cart = new ShoppingCartDto("1", List.of(), Instant.now(), Instant.now());
        Mockito.when(shoppingCartService.removeItem("1", "32322")).thenReturn(cart);

        mockMvc.perform(delete("/api/v1/cart/1/items/32322"))
               .andExpect(status().isOk());
    }

    @Test
    void testEvictCartReturns204() throws Exception {
        Mockito.when(shoppingCartService.evictCart("1")).thenReturn(true);

        mockMvc.perform(delete("/api/v1/cart/1/evict"))
               .andExpect(status().isNoContent());
    }
}
