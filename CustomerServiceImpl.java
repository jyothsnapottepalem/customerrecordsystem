package com.codegnan.web.service;

import java.util.List;

import com.codegnan.web.dao.CustomerDao;
import com.codegnan.web.dao.CustomerDaoImpl;
import com.codegnan.web.exception.CustomerNotFoundException;
import com.codegnan.web.model.Customer;

public class CustomerServiceImpl implements CustomerService {

    // DAO object
    private final CustomerDao dao = new CustomerDaoImpl();

    @Override
    public void addCustomer(Customer customer) {
        dao.save(customer);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return dao.findAll();
    }

    @Override
    public Customer getCustomerById(int id) throws CustomerNotFoundException {
        return dao.findById(id);
    }

    @Override
    public void updateCustomer(Customer customer) throws CustomerNotFoundException {
        dao.update(customer);
    }

    @Override
    public void deleteCustomer(int id) throws CustomerNotFoundException {
        dao.deleteById(id);
    }
}