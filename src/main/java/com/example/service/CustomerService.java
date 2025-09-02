package com.example.service;

import com.example.dto.request.CustomerDTO;
import com.example.dto.request.CustomerLoginDTO;
import com.example.dto.response.CustomerLoginResponse;
import com.example.entity.Customer;
import com.example.role.Role;
import com.example.jwt.JWTProvider;
import com.example.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTProvider jwtProvider;

    public Customer registerCustomer(CustomerDTO customerDTO) {
        Customer customer = Customer
                .builder()
                .name(customerDTO.getName())
                .email(customerDTO.getEmail())
                .password(passwordEncoder.encode(customerDTO.getPassword()))
                .phoneNumber(customerDTO.getPhoneNumber())
                .role(Role.USER)
                .build();
        try {
            return  customerRepository.save(customer);
        }catch (Exception e){
            e.printStackTrace();
            return null;
        }
    }

    public CustomerLoginResponse login(CustomerLoginDTO customerLoginDTO) {
        Customer customer = customerRepository.findByEmail(customerLoginDTO.getEmail());
        if (customer != null && passwordEncoder.matches(customerLoginDTO.getPassword(), customer.getPassword())) {
            return CustomerLoginResponse
                    .builder()
                    .email(customer.getEmail())
                    .accessToken(jwtProvider.generateToken(customer.getEmail()))
                    .build();
        } else {
            return null;
        }
    }
}
