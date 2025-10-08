package com.nimbleways.springboilerplate.services.implementations;
import org.springframework.stereotype.Service;

import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.services.implementations.strategies.ProductStrategy;
import java.util.Map;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final Map<String, ProductStrategy> strategies;

    public ProductService(List<ProductStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(ProductStrategy::getType, s -> s));
    }

    public void processProduct(Product product) {
        ProductStrategy strategy = strategies.get(product.getType());
        if (strategy == null) {
            throw new UnsupportedOperationException("Unsupported product type: " + product.getType());
        }
        strategy.process(product);
    }
}