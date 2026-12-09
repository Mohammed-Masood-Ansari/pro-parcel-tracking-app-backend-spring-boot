package com.spider.pro_parcel_tracking.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ParcelBookingResponseDto {

    private Long parcelId;

    private String description;

    private String parcelType;

    private String status;

    private AddressResponseDto pickupAddress;

    private AddressResponseDto droppedAddress;

    private String message;
}