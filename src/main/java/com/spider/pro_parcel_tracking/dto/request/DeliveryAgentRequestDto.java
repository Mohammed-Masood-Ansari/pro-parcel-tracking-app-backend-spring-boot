package com.spider.pro_parcel_tracking.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryAgentRequestDto {

    private String name;

    private String email;

    private String password;

    private Long phone;

    private String role;
}