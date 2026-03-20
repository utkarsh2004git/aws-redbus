package com.example.Redbus.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Redbus.entity.Booking;
import com.example.Redbus.entity.User;

@Repository
public interface BookingRepostiory extends JpaRepository<Booking, Long>{

    List<Booking> findByUser(User user);
    
}
