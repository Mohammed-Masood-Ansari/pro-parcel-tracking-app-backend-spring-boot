package com.spider.pro_parcel_tracking.commandline_runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.spider.pro_parcel_tracking.entity.Admin;
import com.spider.pro_parcel_tracking.entity.Role;
import com.spider.pro_parcel_tracking.repository.AdminRepository;
import com.spider.pro_parcel_tracking.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@Service(value = "Runner-Admin-Service")
@RequiredArgsConstructor
@Order(2)
public class AdminService implements CommandLineRunner{
	
	private final AdminRepository adminRepository;
	
	private final RoleRepository roleRepository;
	
	private final PasswordEncoder passwordEncoder;

	@Override
	public void run(String... args) throws Exception {
		
		Role role = roleRepository.findByName("ROLE_ADMIN").orElseThrow(()->new RuntimeException("admin role not found"));
		
		Admin admin = new Admin("Admin", "admin@gmail.com", passwordEncoder.encode("Admin@123"), 8907654321l, role);
		
		if(!adminRepository.existsByEmail(admin.getEmail())) {
			
			adminRepository.save(admin);
		}
		
	}

}
