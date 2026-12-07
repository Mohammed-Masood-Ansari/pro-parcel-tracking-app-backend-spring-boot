package com.spider.pro_parcel_tracking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spider.pro_parcel_tracking.dto.request.CustomerRequestDTO;
import com.spider.pro_parcel_tracking.dto.response.CustomerResponseDTO;
import com.spider.pro_parcel_tracking.service.CustomerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping(value = "/auth/api")
@RequiredArgsConstructor
public class AuthController {

	private final CustomerService customerService;

	// Register Customer
	@PostMapping("/customerRegister")
	public ResponseEntity<CustomerResponseDTO> saveCustomer(@Valid @RequestBody CustomerRequestDTO requestDTO) {

		CustomerResponseDTO response = customerService.saveCustomer(requestDTO);

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
}
