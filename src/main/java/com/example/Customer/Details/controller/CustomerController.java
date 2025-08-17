package com.example.Customer.Details.controller;

import com.example.Customer.Details.model.Customer;
import com.example.Customer.Details.model.CustomerRegistry;
import com.example.Customer.Details.repository.CustomerRegistryRepo;
import com.example.Customer.Details.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerController {

    @Autowired
    CustomerService customerService;

  

    @GetMapping("customers")
    public List<Customer> availableCustomer(){

        return customerService.availableCustomer();

    }
    @GetMapping("customers/enrolled")
    public  List<CustomerRegistry> enrolledCustomer(){
        return customerService.enrolledCustomer();
    }
    @PostMapping("/customers/add")
      public String addCustomer( @RequestParam("name") String name,
                                 @RequestParam("emailId") String emailId,
                                 @RequestParam("customerName") String customerName){
        customerService.addCustomer(name,emailId,customerName);
        return  "Congertulation ! "+name+" Suesscful   " + customerName;
    }
    @PutMapping("/customers/{id}")
    public Customer updateCustomer (@PathVariable Long id, 
                                    @RequestBody  Customer customerDetails) {
        return customerService.updateCustomer (id,customerDetails);
    }
        
       
}
