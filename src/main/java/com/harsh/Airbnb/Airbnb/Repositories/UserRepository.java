package com.harsh.Airbnb.Airbnb.Repositories;

import com.harsh.Airbnb.Airbnb.Entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);
}
