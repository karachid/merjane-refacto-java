package com.nimbleways.springboilerplate.services.implementations.strategies;

import org.springframework.stereotype.Component;
import com.nimbleways.springboilerplate.repositories.ProductRepository;
import com.nimbleways.springboilerplate.services.implementations.NotificationService;
import com.nimbleways.springboilerplate.entities.Product;

import java.time.LocalDate;

@Component
public class ExpirableProductStrategy implements ProductStrategy {

    private final ProductRepository productRepository;
    private final NotificationService notificationService;

    public ExpirableProductStrategy(ProductRepository productRepository, NotificationService notificationService) {
        this.productRepository = productRepository;
        this.notificationService = notificationService;
    }

    @Override
    public String getType() {
        return "EXPIRABLE";
    }

    @Override
    public void process(Product product) {
        if (product.getAvailable() > 0 && product.getExpiryDate().isAfter(LocalDate.now())) {
            product.setAvailable(product.getAvailable() - 1);
            productRepository.save(product);
        } else {
            product.setAvailable(0);
            productRepository.save(product);
            notificationService.sendExpirationNotification(product.getName(), product.getExpiryDate());
        }
    }
}

