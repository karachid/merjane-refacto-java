package com.nimbleways.springboilerplate.services.implementations;

import com.nimbleways.springboilerplate.dto.product.ProcessOrderResponse;
import com.nimbleways.springboilerplate.entities.Order;
import com.nimbleways.springboilerplate.entities.Product;
import com.nimbleways.springboilerplate.repositories.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    OrderRepository orderRepository;

    @Mock
    ProductService productService;

    @InjectMocks
    OrderService orderService;

    @Test
    void processOrder_ShouldCallProductServiceForEachItem() {
        Product p1 = new Product();
        Product p2 = new Product();
        Order order = new Order(1L, Set.of(p1, p2));

        when(orderRepository.findById(1L)).thenReturn(Optional.of(order));

        ProcessOrderResponse response = orderService.processOrder(1L);

        assertEquals(order.getId(), response.id());
        verify(productService, times(2)).processProduct(any());
    }

    @Test
    void processOrder_ShouldThrowException_WhenOrderNotFound() {
        when(orderRepository.findById(anyLong())).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> orderService.processOrder(99L));
    }
}
