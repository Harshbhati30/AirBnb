package com.harsh.Airbnb.Airbnb.Repositories;

import com.harsh.Airbnb.Airbnb.Entities.HotelEntity;
import com.harsh.Airbnb.Airbnb.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<HotelEntity,Long> {
    List<HotelEntity> findByOwner(UserEntity user);
}
