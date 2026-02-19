package com.codegnan.web.controller;

import java.util.List;

import com.codegnan.web.model.Customer;
import com.codegnan.web.service.CustomerService;
import com.codegnan.web.service.CustomerServiceImpl;
import com.codegnan.web.exception.CustomerNotFoundException;

public class CustomerApp {

    public static void main(String[] args) {

        CustomerService service = new CustomerServiceImpl();

        // ================= ADD CUSTOMERS =================

        service.addCustomer(new Customer(1, "Ravi", "Chennai"));
        service.addCustomer(new Customer(2, "Sita", "Hyderabad"));
        service.addCustomer(new Customer(3, "Amit", "Bangalore"));
        service.addCustomer(new Customer(4, "Priya", "Delhi"));
        service.addCustomer(new Customer(5, "Kiran", "Mumbai"));


        // ================= FETCH ALL =================

        System.out.println("ID\tNAME\tADDRESS");
        System.out.println("--------------------------------");

        List<Customer> all = service.getAllCustomers();

        for (Customer c : all) {
            System.out.println(c);
        }


        // ================= FETCH BY ID =================

        try {

            Customer customer = service.getCustomerById(2);
            System.out.println("\nFound: " + customer);

        } catch (CustomerNotFoundException e) {

            System.out.println(e.getMessage());
        }


        // ================= UPDATE =================

        try {

            service.updateCustomer(
                new Customer(5, "Kiran Kumar", "Pune")
            );

        } catch (CustomerNotFoundException e) {

            System.out.println(e.getMessage());
        }


        // ================= DELETE =================

        try {

            service.deleteCustomer(1);

        } catch (CustomerNotFoundException e) {

            System.out.println(e.getMessage());
        }
    }
}