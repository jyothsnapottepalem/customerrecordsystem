package com.codegnan.web.service;

import java.util.List;

import com.codegnan.web.model.Customer;
import com.codegnan.web.exception.CustomerNotFoundException;

public interface CustomerService {

    void addCustomer(Customer customer);

    List<Customer> getAllCustomers();

    Customer getCustomerById(int id) throws CustomerNotFoundException;

    void updateCustomer(Customer customer) throws CustomerNotFoundException;

    void deleteCustomer(int id) throws CustomerNotFoundException;
}