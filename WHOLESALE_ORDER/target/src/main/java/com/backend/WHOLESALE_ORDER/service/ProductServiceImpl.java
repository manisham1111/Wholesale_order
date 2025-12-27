package com.backend.WHOLESALE_ORDER.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.backend.WHOLESALE_ORDER.model.Product;
import com.backend.WHOLESALE_ORDER.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepo repo;

    public Product add(Product p) { return repo.save(p); }
    public List<Product> getAll() { return repo.findAll(); }
    public Product getById(Long id) { return repo.findById(id).orElse(null); }
    public Product update(Long id, Product p) {
        p.setProductId(id);
        return repo.save(p);
    }
}
