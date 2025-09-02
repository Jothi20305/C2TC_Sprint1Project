package com.tnsif.ShoppingMallManagement_Customer;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.tnsif.ShoppingMallManagement_Customer.Customer;
import com.tnsif.ShoppingMallManagement_Customer.CustomerRepo;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class CustomerService {

    @Autowired
    private CustomerRepo repo;

    // Get all customers
    public List<Customer> listAll() {
        return repo.findAll();
    }

    // Save customer
    public void save(Customer customer) {
        repo.save(customer);
    }

    // Get customer by ID
    public Customer get(Integer id) {
        return repo.findById(id).get();
    }

    // Delete customer
    public void delete(Integer id) {
        repo.deleteById(id);
    }

    // Update customer
    public void update(Customer customer) {
        repo.save(customer);
    }
}
