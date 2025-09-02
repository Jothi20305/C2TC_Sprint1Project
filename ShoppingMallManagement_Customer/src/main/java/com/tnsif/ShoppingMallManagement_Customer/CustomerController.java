package com.tnsif.ShoppingMallManagement_Customer;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.tnsif.ShoppingMallManagement_Customer.Customer;
import com.tnsif.ShoppingMallManagement_Customer.CustomerService;
import jakarta.persistence.NoResultException;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping("/customers")
    public List<Customer> list() {
        return service.listAll();
    }

    @PostMapping("/customers")
    public void add(@RequestBody Customer customer) {
        service.save(customer);
    }

    @GetMapping("/customers/{id}")
    public ResponseEntity<Customer> get(@PathVariable Integer id) {
        try {
            Customer customer = service.get(id);
            return new ResponseEntity<>(customer, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/customers/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }

    @PutMapping("/customers/{id}")
    public ResponseEntity<Customer> update(@PathVariable Integer id, @RequestBody Customer updatedCustomer) {
        try {
            Customer existing = service.get(id);
            existing.setCustomerName(updatedCustomer.getCustomerName());
            existing.setEmail(updatedCustomer.getEmail());
            existing.setPhone(updatedCustomer.getPhone());
            existing.setAddress(updatedCustomer.getAddress());
            service.update(existing);
            return new ResponseEntity<>(existing, HttpStatus.OK);
        } catch (NoResultException e) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
