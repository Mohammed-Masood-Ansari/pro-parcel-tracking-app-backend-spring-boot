package com.spider.pro_parcel_tracking.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.spider.pro_parcel_tracking.dto.request.CustomerRequestDTO;
import com.spider.pro_parcel_tracking.dto.response.CustomerResponseDTO;
import com.spider.pro_parcel_tracking.entity.Customer;
import com.spider.pro_parcel_tracking.entity.Role;
import com.spider.pro_parcel_tracking.mapper.CustomerMapper;
import com.spider.pro_parcel_tracking.repository.CustomerRepository;
import com.spider.pro_parcel_tracking.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerService {

	private final CustomerRepository customerRepository;

	private final CustomerMapper customerMapper;
	
	private final PasswordEncoder passwordEncoder;
	
	private final RoleRepository roleRepository;

	public CustomerResponseDTO saveCustomer(CustomerRequestDTO requestDTO) {

		// Convert DTO into Entity
		Customer customer = customerMapper.toEntity(requestDTO);
		
		customer.setPassword(passwordEncoder.encode(requestDTO.getPassword()));
		
		Role role=roleRepository.findByName(requestDTO.getRole()).orElseThrow(()->new RuntimeException("role not found"));

		customer.setRole(role);
		
		// Save customer into database
		Customer savedCustomer = customerRepository.save(customer);

		// Convert Entity into ResponseDTO
		return customerMapper.toResponseDTO(savedCustomer);
	}
}
