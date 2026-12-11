package com.spider.pro_parcel_tracking.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spider.pro_parcel_tracking.entity.DeliveryAgent;

public interface DeliveryAgentRepository extends JpaRepository<DeliveryAgent, Integer> {

	 boolean existsByEmail(String email);
	 
	 Optional<DeliveryAgent> findByEmail(String email);
}
