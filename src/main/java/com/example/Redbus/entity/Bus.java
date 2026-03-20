package com.example.Redbus.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Entity
@Data
public class Bus {
    
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(unique=true)    
    private String busNo;

    private String source;
    private String destination;
    private Integer totalSeats;
    private Integer availableSeats;
    private Double fare;

    @JsonIgnore
    @OneToMany(mappedBy="bus")
    private List<Booking> bookings;



}
