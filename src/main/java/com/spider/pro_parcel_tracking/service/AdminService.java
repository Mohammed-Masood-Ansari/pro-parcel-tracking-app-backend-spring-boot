package com.spider.pro_parcel_tracking.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.spider.pro_parcel_tracking.dto.request.LoginRequestDTO;
import com.spider.pro_parcel_tracking.dto.response.AuthResponseDTO;
import com.spider.pro_parcel_tracking.entity.Admin;
import com.spider.pro_parcel_tracking.repository.AdminRepository;
import com.spider.pro_parcel_tracking.security_config.ParcelJwtCodeGenerator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AdminService {

	private final AdminRepository adminRepository;

	// jwt code generator
	private final ParcelJwtCodeGenerator codeGenerator;

	private final AuthenticationManager authenticationManager;

	public AuthResponseDTO loginAdmin(LoginRequestDTO requestDTO) {

		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(requestDTO.getEmail(), requestDTO.getPassword()));

		Admin admin = adminRepository.findByEmail(authentication.getName())
				.orElseThrow(() -> new RuntimeException("admin not found"));

		String adminToken = codeGenerator.generateJwtCode(authentication);

		AuthResponseDTO authResponseDTO = new AuthResponseDTO();
		authResponseDTO.setEmail(admin.getEmail());
		authResponseDTO.setMessage("admin has been loggedin successfully!!!");
		authResponseDTO.setRole(admin.getRole().getName());
		authResponseDTO.setToken(adminToken);

		return authResponseDTO;
	}
}
