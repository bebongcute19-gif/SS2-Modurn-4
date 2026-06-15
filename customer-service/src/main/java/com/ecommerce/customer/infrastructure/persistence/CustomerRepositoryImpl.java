package com.ecommerce.customer.infrastructure.persistence;

import com.ecommerce.customer.domain.entity.Customer;
import com.ecommerce.customer.domain.repository.CustomerRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public class CustomerRepositoryImpl implements CustomerRepository {

    private final SpringDataCustomerRepository springDataCustomerRepository;

    public CustomerRepositoryImpl(SpringDataCustomerRepository springDataCustomerRepository) {
        this.springDataCustomerRepository = springDataCustomerRepository;
    }

    @Override
    public Customer save(Customer customer) {
        return springDataCustomerRepository.save(customer);
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return springDataCustomerRepository.findById(id);
    }

    @Override
    public Optional<Customer> findByEmail(String email) {
        return springDataCustomerRepository.findByEmail(email);
    }

    @Override
    public void delete(Customer customer) {
        springDataCustomerRepository.delete(customer);
    }
}
