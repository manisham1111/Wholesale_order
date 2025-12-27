package com.backend.WHOLESALE_ORDER.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.backend.WHOLESALE_ORDER.model.CustomerReturn;
import com.backend.WHOLESALE_ORDER.service.CustomerReturnService;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/api/customer-returns")
public class CustomerReturnController {

    private final CustomerReturnService service;

    public CustomerReturnController(CustomerReturnService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CustomerReturn> addCustomerReturn(@RequestBody CustomerReturn cr) {
        CustomerReturn saved = service.addCustomerReturn(cr);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<CustomerReturn> getAllCustomerReturns() {
        return service.getAllCustomerReturns();
    }

    @GetMapping("/{id}")
    public CustomerReturn getCustomerReturnById(@PathVariable Long id) {
        return service.getCustomerReturnById(id);
    }
}
