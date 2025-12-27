package com.backend.WHOLESALE_ORDER.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.backend.WHOLESALE_ORDER.model.CustomerReturn;
import com.backend.WHOLESALE_ORDER.repository.CustomerReturnRepo;


@Service
public class CustomerReturnServiceImpl implements CustomerReturnService {
    private final CustomerReturnRepo repo;

    public CustomerReturnServiceImpl(CustomerReturnRepo repo) {
        this.repo = repo;
    }

    @Override
    public CustomerReturn addCustomerReturn(CustomerReturn customerReturn) {
        return repo.save(customerReturn);
    }

    @Override
    public List<CustomerReturn> getAllCustomerReturns() {
        return repo.findAll();
    }

    @Override
    public CustomerReturn getCustomerReturnById(Long id) {
        Optional<CustomerReturn> opt = repo.findById(id);
        return opt.orElse(null);
    }
}
