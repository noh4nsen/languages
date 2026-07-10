package com.noh4nsen.spring_crud.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.noh4nsen.spring_crud.entity.Product;
import com.noh4nsen.spring_crud.repository.ProductRepository;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> findByName(String name) {
        return repository.findByName(name);
    }

    public List<Product> findByPriceLessThan(Double price) {
        return repository.findByPriceLessThan(price);
    }

    public List<Product> findExpensiveProducts(Double minPrice) {
        return repository.findExpensiveProducts(minPrice);
    }

    public int applyPriceIncrease(Double factor, Double threshold) {
        return repository.applyPriceIncrease(factor, threshold);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Optional<Product> findById(Long id) {
        return repository.findById(id);
    }

    public Product save(Product product) {
        return repository.save(product);
    }

    public boolean deleteById(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}