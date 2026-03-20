package com.example.Redbus.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Redbus.entity.Booking;
import com.example.Redbus.entity.Passanger;
import com.example.Redbus.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {
    
    @Autowired
    BookingService bookingService;

    @PostMapping("/bus/{bus_id}")
    public Booking createBooking(@PathVariable Long bus_id,@RequestBody List<Passanger> passangers){
        return bookingService.createBooking(bus_id, passangers);

    }
    
    @GetMapping("/{book_id}")
    public Booking getBookingById( @PathVariable Long book_id){
        return bookingService.getBookingById(book_id);
    }    
    
    @GetMapping("")
    public List<Booking>  getAllBookingOfUser(){
        return bookingService.getAllBookingOfUser();
    } 
    
    @DeleteMapping("/{book_id}")
    public ResponseEntity<String> cancelBooking(@PathVariable Long book_id,@RequestBody List<Long> passangerIds){
        return bookingService.cancelBooking( book_id,passangerIds);
    }
}
