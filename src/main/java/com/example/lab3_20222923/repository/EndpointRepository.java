package com.example.lab3_20222923.repository;

import com.example.lab3_20222923.entity.Endpoints;
import com.example.lab3_20222923.entity.Equipos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface    EndpointRepository extends JpaRepository<Endpoints, Integer> {
    @Query(value = "select e.* from endpoints e " +
            "where e.api_id = ?1" , nativeQuery = true)
    List<Endpoints> findEndpointPorApi(Integer id);
}
