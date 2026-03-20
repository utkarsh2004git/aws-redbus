package com.example.Redbus.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Redbus.entity.Bus;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long>{
    Optional<Bus> findByBusNo(String bus_no);
    
}
