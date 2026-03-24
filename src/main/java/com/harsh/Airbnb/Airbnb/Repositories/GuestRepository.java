package com.harsh.Airbnb.Airbnb.Repositories;

import com.harsh.Airbnb.Airbnb.Dto.GuestDTO;
import com.harsh.Airbnb.Airbnb.Entities.GuestEntity;
import com.harsh.Airbnb.Airbnb.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GuestRepository extends JpaRepository<GuestEntity, Long> {
    List<GuestDTO> findByUser(UserEntity user);
}