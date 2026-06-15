package com.ecommerce.customer.domain.repository;

import com.ecommerce.customer.domain.entity.Customer;
import java.util.Optional;

public interface CustomerRepository {
    Customer save(Customer customer);
    Optional<Customer> findById(Long id);
    Optional<Customer> findByEmail(String email);
    void delete(Customer customer);
}
