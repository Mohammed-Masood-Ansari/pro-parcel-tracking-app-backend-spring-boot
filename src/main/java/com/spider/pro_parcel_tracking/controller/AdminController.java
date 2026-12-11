package com.spider.pro_parcel_tracking.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spider.pro_parcel_tracking.dto.request.DeliveryAgentRequestDto;
import com.spider.pro_parcel_tracking.dto.response.DeliveryAgentResponseDto;
import com.spider.pro_parcel_tracking.service.DeliveryAgentService;

import lombok.RequiredArgsConstructor;

@RequestMapping("/admin/api")
@RequiredArgsConstructor
@RestController
public class AdminController {

    private final DeliveryAgentService deliveryAgentService;

    // Admin registers Delivery Agent
    @PostMapping("/register-delivery-agent")
    public ResponseEntity<DeliveryAgentResponseDto> registerDeliveryAgent(
            @RequestBody DeliveryAgentRequestDto requestDto) {

        DeliveryAgentResponseDto responseDto =
                deliveryAgentService.createDeliveryAgent(requestDto);

        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }
}