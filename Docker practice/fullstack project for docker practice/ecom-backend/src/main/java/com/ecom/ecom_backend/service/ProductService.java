package com.ecom.ecom_backend.service;

import com.ecom.ecom_backend.entity.Product;
import com.ecom.ecom_backend.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo) {
        this.repo = repo;
    }

    public List<Product> getAll() {
        return repo.findAll();
    }

    public Optional<Product> getById(Integer id) {
        return repo.findById(id);
    }

    public Product save(Product product) {
        return repo.save(product);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public List<Product> findProductsByIds(List<Integer> ids) {
      return repo.findAllByIdIn(ids);
    }
}
