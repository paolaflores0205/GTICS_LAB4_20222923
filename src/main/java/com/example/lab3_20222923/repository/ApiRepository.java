package com.example.lab3_20222923.repository;

import com.example.lab3_20222923.entity.Apis;
import com.example.lab3_20222923.entity.Equipos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApiRepository  extends JpaRepository<Apis, Integer> {
}
