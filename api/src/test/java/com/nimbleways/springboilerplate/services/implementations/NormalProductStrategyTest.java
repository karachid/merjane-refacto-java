package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.strategies.NormalProductStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NormalProductStrategyTest {

    @Mock
    ProductRepository productRepository;

    @Mock
    NotificationService notificationService;

    @InjectMocks
    NormalProductStrategy strategy;

    @Test
    void shouldDecrementWhenAvailable() {
        Product p = new Product(null, 5, 3, "NORMAL", "USB", null, null, null);
        strategy.process(p);
        verify(productRepository).save(p);
        verifyNoInteractions(notificationService);
    }

    @Test
    void shouldNotifyDelayWhenOutOfStock() {
        Product p = new Product(null, 5, 0, "NORMAL", "USB", null, null, null);
        strategy.process(p);
        verify(notificationService).sendDelayNotification(5, "USB");
    }
}

