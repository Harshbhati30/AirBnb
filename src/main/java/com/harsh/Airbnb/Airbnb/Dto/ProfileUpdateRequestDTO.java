package com.harsh.Airbnb.Airbnb.Dto;

import com.harsh.Airbnb.Airbnb.Enums.Gender;
import lombok.Data;

import java.time.LocalDate;

@Data
public class ProfileUpdateRequestDTO {
    private String name;
    private LocalDate dateOfBirth;
    private Gender gender;
}
