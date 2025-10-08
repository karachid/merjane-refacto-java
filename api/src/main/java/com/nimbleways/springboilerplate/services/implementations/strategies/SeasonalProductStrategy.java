package com.nimbleways.springboilerplate.services.implementations.strategies;

import org.springframework.stereotype.Component;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.NotificationService;
import com.nimbleways.springboilerplate.entities.Product;

import java.time.LocalDate;

@Component
public class SeasonalProductStrategy implements ProductStrategy {

    private final ProductRepository productRepository;
    private final NotificationService notificationService;

    public SeasonalProductStrategy(ProductRepository productRepository, NotificationService notificationService) {
        this.productRepository = productRepository;
        this.notificationService = notificationService;
    }

    @Override
    public String getType() {
        return "SEASONAL";
    }

    @Override
    public void process(Product product) {
        LocalDate now = LocalDate.now();

        if (now.isAfter(product.getSeasonStartDate()) && now.isBefore(product.getSeasonEndDate())
                && product.getAvailable() > 0) {
            product.setAvailable(product.getAvailable() - 1);
            productRepository.save(product);
        } else if (now.plusDays(product.getLeadTime()).isAfter(product.getSeasonEndDate())) {
            product.setAvailable(0);
            productRepository.save(product);
            notificationService.sendOutOfStockNotification(product.getName());
        } else {
            notificationService.sendDelayNotification(product.getLeadTime(), product.getName());
        }
    }
}
