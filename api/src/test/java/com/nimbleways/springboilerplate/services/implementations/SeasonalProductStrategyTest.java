package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.strategies.SeasonalProductStrategy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SeasonalProductStrategyTest {

    @Mock
    ProductRepository productRepository;

    @Mock
    NotificationService notificationService;

    @InjectMocks
    SeasonalProductStrategy strategy;

    @Test
    void shouldDecrementWhenInSeasonAndAvailable() {
        Product p = new Product(null, 10, 5, "SEASONAL", "Watermelon",
                null, LocalDate.now().minusDays(1), LocalDate.now().plusDays(10));
        strategy.process(p);
        verify(productRepository).save(p);
        verifyNoInteractions(notificationService);
    }

    @Test
    void shouldNotifyOutOfStockIfSeasonEnded() {
        Product p = new Product(null, 10, 0, "SEASONAL", "Grape",
                null, LocalDate.now().minusDays(10), LocalDate.now().minusDays(1));
        strategy.process(p);
        verify(notificationService).sendOutOfStockNotification("Grape");
    }

    @Test
    void shouldNotifyDelayIfSeasonNotStartedYet() {
        Product p = new Product(null, 10, 0, "SEASONAL", "Chery",
                null, LocalDate.now().plusDays(5), LocalDate.now().plusDays(20));
        strategy.process(p);
        verify(notificationService).sendDelayNotification(10, "Chery");
    }
}
