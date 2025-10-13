package com.mcena.spring_file_processing.service;

import com.mcena.spring_file_processing.entity.Customer;
import org.springframework.batch.item.ItemProcessor;

public class CustomerProcessor implements ItemProcessor<Customer, Customer> {
    @Override
    public Customer process(Customer customer) {
        // Pass-through processor; add transformation logic if needed
        return customer;
    }
}

