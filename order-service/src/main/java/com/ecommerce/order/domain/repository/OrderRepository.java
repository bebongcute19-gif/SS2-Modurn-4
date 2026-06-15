package com.ecommerce.order.domain.repository;

import com.ecommerce.order.domain.entity.Order;
import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
    List<Order> findByCustomerId(Long customerId);
    void delete(Order order);
}
