package com.cts.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cts.model.Customer;
import com.cts.repository.CustomerRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CustomerService {
	@Autowired
	private CustomerRepository customerRepository;
	
	public List<Customer> getAllCustomers(){
		log.info("Getting all Customer details");
		return customerRepository.findAll();
	}
	
	public Customer getCustomerById(Long id ) {
		log.info("Getting customers by id");
		return customerRepository.findById(id).orElse(null);
	}
	public Customer saveCustomer(Customer customer) {
		log.info("Saving customers");
		return customerRepository.save(customer);
	}
	public void deleteCustomer(Long id) {
		log.info("Deleting");
	     customerRepository.deleteById(id);
	}
}
