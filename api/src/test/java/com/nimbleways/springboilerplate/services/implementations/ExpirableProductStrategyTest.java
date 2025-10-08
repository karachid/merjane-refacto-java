package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.strategies.ExpirableProductStrategy;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpirableProductStrategyTest {

    @Mock
    ProductRepository productRepository;

    @Mock
    NotificationService notificationService;

    @InjectMocks
    ExpirableProductStrategy strategy;

    @Test
    void shouldDecrementIfNotExpired() {
        Product p = new Product(null, 5, 3, "EXPIRABLE", "Zbda",
                LocalDate.now().plusDays(5), null, null);
        strategy.process(p);
        verify(productRepository).save(p);
        verifyNoInteractions(notificationService);
    }

    @Test
    void shouldNotifyExpirationIfExpired() {
        Product p = new Product(null, 5, 3, "EXPIRABLE", "Milk",
                LocalDate.now().minusDays(1), null, null);
        strategy.process(p);
        verify(notificationService).sendExpirationNotification("Milk", p.getExpiryDate());
    }
}

