package com.harsh.Airbnb.Airbnb.Dto;

import com.harsh.Airbnb.Airbnb.Enums.Gender;
import lombok.Data;

@Data
public class GuestDTO {
    private Long id;
    private String name;
    private Gender gender;
    private Integer age;
}
