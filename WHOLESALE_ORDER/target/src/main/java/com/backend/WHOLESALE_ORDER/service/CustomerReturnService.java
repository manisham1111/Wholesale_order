package com.backend.WHOLESALE_ORDER.service;

import java.util.List;

import com.backend.WHOLESALE_ORDER.model.CustomerReturn;

public interface CustomerReturnService {
    CustomerReturn addCustomerReturn(CustomerReturn customerReturn);
    List<CustomerReturn> getAllCustomerReturns();
    CustomerReturn getCustomerReturnById(Long id);
}
