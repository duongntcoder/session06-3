package com.example.session04_1.repository;

import com.example.session04_1.dto.VehicleResponse;
import com.example.session04_1.entity.Vehicle;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    @Query("""
    SELECT new com.example.session04_1.dto.VehicleResponse(
        v.id,
        v.licensePlate,
        v.color,
        v.type
    )
    FROM Vehicle v
    WHERE (
        COALESCE(:keyword,'') = ''
        OR LOWER(v.licensePlate) LIKE LOWER(CONCAT('%', :keyword, '%'))
    )
    """)
    Page<VehicleResponse> findAllByKeyword(
            @Param("keyword") String keyword,
            Pageable pageable
    );
}