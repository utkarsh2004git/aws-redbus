package com.example.Redbus.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.Redbus.entity.Booking;
import com.example.Redbus.entity.Bus;
import com.example.Redbus.entity.Passanger;
import com.example.Redbus.entity.User;
import com.example.Redbus.exception.ResourceNotFound;
import com.example.Redbus.repository.BookingRepostiory;
import com.example.Redbus.repository.BusRepository;
import com.example.Redbus.repository.PassangerRepository;
import com.example.Redbus.repository.UserRepository;

@Service
public class BookingService {

    @Autowired
    UserRepository userRepo;

    @Autowired
    BusRepository busRepo;

    @Autowired
    BookingRepostiory bookingRepo;

    @Autowired
    PassangerRepository passangerRepo;

    public Booking createBooking(Long bus_id, List<Passanger> passangers) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        User user = userRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFound("user not found"));

        Bus bus = busRepo.findById(bus_id).orElseThrow(() -> new ResourceNotFound("Bus not found"));
        int available = bus.getAvailableSeats();
        int seats = passangers.size();
        if (available - seats < 0) {
            throw new ResourceNotFound("Not enough available seats on the bus");
        }
        Booking booking = new Booking();
        booking.setBus(bus);
        booking.setUser(user);
        booking.setPassangers(passangers);
        booking.setAmount(bus.getFare() * seats);
        Booking myBooking = bookingRepo.save(booking);

        for (Passanger p : passangers) {
            p.setBooking(myBooking);
            passangerRepo.save(p);
        }
        bus.setAvailableSeats(available - seats);
        busRepo.save(bus);

        return myBooking;
    }

    public Booking getBookingById(Long booking_id) {
        return bookingRepo.findById(booking_id).orElseThrow(() -> new ResourceNotFound("Booking not found"));
    }

    public List<Booking> getAllBookingOfUser() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        User user = userRepo.findByEmail(email).orElseThrow(() -> new ResourceNotFound("User not found"));
        return bookingRepo.findByUser(user);
    }

    public ResponseEntity<String> cancelBooking(Long book_id, List<Long> passangerIds) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFound("User not found"));

        Booking booking = bookingRepo.findById(book_id)
                .orElseThrow(() -> new ResourceNotFound("Booking not found"));

        if (!booking.getUser().getId().equals(user.getId())) {
            return new ResponseEntity<>("Unauthorized user", HttpStatus.UNAUTHORIZED);
        }

        List<Passanger> all_passanger = booking.getPassangers();

        List<Passanger> cancel_passanger = new ArrayList<>();
        List<String> names = new ArrayList<>();

        for(Long pid:passangerIds){
            Passanger passanger = passangerRepo.findById(pid).orElseThrow(()->new ResourceNotFound("Passanger not found"));
            cancel_passanger.add(passanger);
            names.add(passanger.getName());
        }
        
        passangerRepo.deleteAll(cancel_passanger);
        all_passanger.removeAll(cancel_passanger);

        Bus bus = booking.getBus();
        bus.setAvailableSeats(bus.getAvailableSeats()+cancel_passanger.size());
        
        booking.setPassangers(all_passanger);
        booking.setAmount(booking.getAmount()- bus.getFare()*cancel_passanger.size() );

        busRepo.save(bus);
        bookingRepo.save(booking);
        
        return new ResponseEntity<>("Booking cancelled successfully for passangers -> "+names, HttpStatus.OK);
    }

}
