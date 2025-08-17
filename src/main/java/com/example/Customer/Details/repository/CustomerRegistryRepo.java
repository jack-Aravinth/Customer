package com.example.Customer.Details.repository;

import com.example.Customer.Details.model.CustomerRegistry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository

public interface CustomerRegistryRepo extends JpaRepository<CustomerRegistry,Integer> {


}
