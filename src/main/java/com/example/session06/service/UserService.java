package com.example.session06.service;

import com.example.session06.model.Customer;
import com.example.session06.repository.CustomerRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    CustomerRepository customerRepository;
    public Customer login(String username,String password){
        return customerRepository.login(username,password);

    }

}
