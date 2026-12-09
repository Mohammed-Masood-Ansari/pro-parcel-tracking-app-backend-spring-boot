package com.spider.pro_parcel_tracking.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.spider.pro_parcel_tracking.dto.request.ParcelBookingRequestDto;
import com.spider.pro_parcel_tracking.dto.response.ParcelBookingResponseDto;
import com.spider.pro_parcel_tracking.entity.Parcel;

@Mapper(componentModel = "spring")
public interface ParcelMapper {

	 // Request DTO to Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "trackingNumber", ignore = true)
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "customer", ignore = true)
    Parcel toEntity(ParcelBookingRequestDto dto);

    // Entity to Response DTO
    @Mapping(target = "parcelId", source = "id")
    ParcelBookingResponseDto toParcelBookingResponseDto(Parcel parcel);
}
