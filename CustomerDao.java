package com.codegnan.web.dao;

import java.util.List;

import com.codegnan.web.exception.CustomerNotFoundException;
import com.codegnan.web.model.Customer;

public interface CustomerDao {

    public void save(Customer customer);

    public List<Customer> findAll();

    public Customer findById(int id) throws CustomerNotFoundException;

    public void update(Customer customer) throws CustomerNotFoundException;

    public void deleteById(int id) throws CustomerNotFoundException;

}