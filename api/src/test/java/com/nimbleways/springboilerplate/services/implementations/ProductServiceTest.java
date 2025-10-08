package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.services.implementations.strategies.ProductStrategy;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    ProductStrategy normal = mock(ProductStrategy.class);
    ProductStrategy expirable = mock(ProductStrategy.class);
    Product product = new Product(null, 2, 10, "NORMAL", "USB", null, null, null);

    ProductService service;

    @BeforeEach
    void setup() {
        when(normal.getType()).thenReturn("NORMAL");
        when(expirable.getType()).thenReturn("EXPIRABLE");
        service = new ProductService(List.of(normal, expirable));
    }

    @Test
    void shouldUseCorrectStrategy() {
        service.processProduct(product);
        verify(normal).process(product);
    }

    @Test
    void shouldThrowWhenStrategyNotFound() {
        Product unknown = new Product(null, 1, 1, "OOPS", "Thing", null, null, null);
        assertThrows(UnsupportedOperationException.class, () -> service.processProduct(unknown));
    }
}
