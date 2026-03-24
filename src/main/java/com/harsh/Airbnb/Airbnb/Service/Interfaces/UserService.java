package com.harsh.Airbnb.Airbnb.Service.Interfaces;

import com.harsh.Airbnb.Airbnb.Dto.ProfileUpdateRequestDTO;
import com.harsh.Airbnb.Airbnb.Dto.UserDTO;
import com.harsh.Airbnb.Airbnb.Entities.UserEntity;

public interface UserService {
    UserEntity getUserById(Long id);

    void updateProfile(ProfileUpdateRequestDTO profileUpdateRequestDto);

    UserDTO getMyProfile();
}
