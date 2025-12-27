package com.backend.WHOLESALE_ORDER.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.backend.WHOLESALE_ORDER.model.Supplier;
import com.backend.WHOLESALE_ORDER.service.SupplierService;

public class SupplierController {
    @Autowired
    private SupplierService service;

    @PostMapping
    public ResponseEntity<Supplier> add(@RequestBody Supplier s) {
        return new ResponseEntity<>(service.add(s), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Supplier>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> get(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Supplier> update(@PathVariable Long id, @RequestBody Supplier s) {
        return ResponseEntity.ok(service.update(id, s));
    }
}
