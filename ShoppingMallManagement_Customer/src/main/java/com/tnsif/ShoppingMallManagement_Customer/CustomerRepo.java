package com.tnsif.ShoppingMallManagement_Customer;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.ShoppingMallManagement_Customer.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Integer> {

}
