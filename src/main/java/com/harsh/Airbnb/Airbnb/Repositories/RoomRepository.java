package com.harsh.Airbnb.Airbnb.Repositories;

import com.harsh.Airbnb.Airbnb.Entities.RoomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<RoomEntity,Long> {
}
