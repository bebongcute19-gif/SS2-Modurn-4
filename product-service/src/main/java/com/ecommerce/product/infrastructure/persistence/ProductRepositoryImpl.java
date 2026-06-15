package com.ecommerce.product.infrastructure.persistence;

import com.ecommerce.product.domain.entity.Product;
import com.ecommerce.product.domain.repository.ProductRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public class ProductRepositoryImpl implements ProductRepository {

    private final SpringDataProductRepository springDataProductRepository;

    public ProductRepositoryImpl(SpringDataProductRepository springDataProductRepository) {
        this.springDataProductRepository = springDataProductRepository;
    }

    @Override
    public Product save(Product product) {
        return springDataProductRepository.save(product);
    }

    @Override
    public Optional<Product> findById(Long id) {
        return springDataProductRepository.findById(id);
    }

    @Override
    public List<Product> findAll() {
        return springDataProductRepository.findAll();
    }

    @Override
    public void delete(Product product) {
        springDataProductRepository.delete(product);
    }
}
