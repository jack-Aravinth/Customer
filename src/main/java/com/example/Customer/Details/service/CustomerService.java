package com.example.Customer.Details.service;

import com.example.Customer.Details.model.Customer;
import com.example.Customer.Details.model.CustomerRegistry;
import com.example.Customer.Details.repository.CustomerRegistryRepo;
import com.example.Customer.Details.repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    CustomerRepo customerRepo;
   


    @Autowired
    CustomerRegistryRepo customerRegistryRepo;

    public List<Customer> availableCustomer() {

        return customerRepo.findAll();
    }


    public List<CustomerRegistry> enrolledCustomer() {
       return customerRegistryRepo.findAll();
    }

    public void addCustomer(String name, String emailId, String customerName) {
        CustomerRegistry customerRegistry = new CustomerRegistry(name,emailId,customerName);
        customerRegistryRepo.save(customerRegistry);
    }


    public Customer updateCustomer(Long id, Customer customerDetails) {

            CustomerRegistry customer = customerRegistryRepo.findById((id)).orElse(null);
            if (customer !=null){

                customer.setCustomerName(customerDetails.getCustomerName());
                customer.setCustomerEmailId(customerDetails.getCustomerEmailId());
                return
                        customerRepo.save(customer);
            }
            return null;
    }
}
