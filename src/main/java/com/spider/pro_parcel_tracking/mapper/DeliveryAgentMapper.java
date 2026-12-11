package com.spider.pro_parcel_tracking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.spider.pro_parcel_tracking.dto.request.DeliveryAgentRequestDto;
import com.spider.pro_parcel_tracking.dto.response.DeliveryAgentResponseDto;
import com.spider.pro_parcel_tracking.entity.DeliveryAgent;

@Mapper(componentModel = "spring")
public interface DeliveryAgentMapper  {

	 // Request DTO to Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    DeliveryAgent toEntity(DeliveryAgentRequestDto requestDto);

    // Entity to Response DTO
    @Mapping(target = "roleName", source = "role.name")
    DeliveryAgentResponseDto toResponseDto(DeliveryAgent deliveryAgent);
}
