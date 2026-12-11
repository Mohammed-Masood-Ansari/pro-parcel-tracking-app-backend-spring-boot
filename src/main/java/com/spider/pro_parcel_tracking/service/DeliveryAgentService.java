package com.spider.pro_parcel_tracking.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.spider.pro_parcel_tracking.dto.request.DeliveryAgentRequestDto;
import com.spider.pro_parcel_tracking.dto.request.LoginRequestDTO;
import com.spider.pro_parcel_tracking.dto.response.AuthResponseDTO;
import com.spider.pro_parcel_tracking.dto.response.DeliveryAgentResponseDto;
import com.spider.pro_parcel_tracking.entity.DeliveryAgent;
import com.spider.pro_parcel_tracking.entity.Role;
import com.spider.pro_parcel_tracking.mapper.DeliveryAgentMapper;
import com.spider.pro_parcel_tracking.repository.DeliveryAgentRepository;
import com.spider.pro_parcel_tracking.repository.RoleRepository;
import com.spider.pro_parcel_tracking.security_config.ParcelJwtCodeGenerator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DeliveryAgentService {

	private final DeliveryAgentRepository deliveryAgentRepository;
	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;
	private final DeliveryAgentMapper agentMapper;
	private final AuthenticationManager authenticationManager;
	private final ParcelJwtCodeGenerator codeGenerator;

	public DeliveryAgentResponseDto createDeliveryAgent(DeliveryAgentRequestDto requestDto) {

		// Check email already exists
		if (deliveryAgentRepository.existsByEmail(requestDto.getEmail())) {
			throw new RuntimeException("Email already exists");
		}

		// Fetch role from database
		Role role = roleRepository.findByName(requestDto.getRole())
				.orElseThrow(() -> new RuntimeException("Role not found"));

		// Convert Request DTO into Entity
		DeliveryAgent deliveryAgent = agentMapper.toEntity(requestDto);

		// Set role
		deliveryAgent.setRole(role);

		// Encrypt password
		deliveryAgent.setPassword(passwordEncoder.encode(requestDto.getPassword()));

		// Save entity
		DeliveryAgent savedAgent = deliveryAgentRepository.save(deliveryAgent);

		// Convert Entity into Response DTO
		return agentMapper.toResponseDto(savedAgent);
	}

	public AuthResponseDTO loginAgent(LoginRequestDTO requestDto) {

		// Authenticate email and password
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(requestDto.getEmail(), requestDto.getPassword()));

		// Fetch DeliveryAgent from database
		DeliveryAgent agent = deliveryAgentRepository.findByEmail(requestDto.getEmail())
				.orElseThrow(() -> new RuntimeException("Delivery Agent not found"));

		String agentCode=codeGenerator.generateJwtCode(authentication);
		
		AuthResponseDTO authResponseDTO = new AuthResponseDTO();
		
		authResponseDTO.setEmail(agent.getEmail());
		authResponseDTO.setRole(agent.getRole().getName());
		authResponseDTO.setMessage("login ---- success ----");
		authResponseDTO.setToken(agentCode);
		// Convert Entity into Response DTO
		return authResponseDTO;
	}

}
