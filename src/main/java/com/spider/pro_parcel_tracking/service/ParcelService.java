package com.spider.pro_parcel_tracking.service;

import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.spider.pro_parcel_tracking.dto.request.ParcelBookingRequestDto;
import com.spider.pro_parcel_tracking.dto.response.ParcelBookingResponseDto;
import com.spider.pro_parcel_tracking.entity.Customer;
import com.spider.pro_parcel_tracking.entity.Parcel;
import com.spider.pro_parcel_tracking.mapper.ParcelMapper;
import com.spider.pro_parcel_tracking.repository.CustomerRepository;
import com.spider.pro_parcel_tracking.repository.ParcelRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ParcelService {

	private final ParcelRepository parcelRepository;
	
	private final ParcelMapper parcelMapper;
	
	private final CustomerRepository customerRepository;
	
	public ParcelBookingResponseDto bookParcel(ParcelBookingRequestDto bookingRequestDto,Authentication authentication) {
		
		Parcel parcel =parcelMapper.toEntity(bookingRequestDto);
		
		String email=authentication.getName();
		
		Customer customer =customerRepository.findByEmail(email).orElseThrow(()->new RuntimeException("customer is not found...."));
		
		parcel.setCustomer(customer);
		
		String trackingNUmber = "PARCEL-" + UUID.randomUUID()
         .toString()
         .replace("-", "")
         .substring(0, 8)
         .toUpperCase();
		
		parcel.setTrackingNumber(trackingNUmber);
		
		Parcel dbParcel=parcelRepository.save(parcel);
		
		return parcelMapper.toParcelBookingResponseDto(dbParcel);
	}
	
}
