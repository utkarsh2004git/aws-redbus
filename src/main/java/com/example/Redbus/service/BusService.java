package com.example.Redbus.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Redbus.entity.Bus;
import com.example.Redbus.exception.AlreadyExists;
import com.example.Redbus.exception.ResourceNotFound;
import com.example.Redbus.repository.BusRepository;

@Service
public class BusService {
    
    @Autowired
    BusRepository busRepo;

    public Bus createBus(Bus bus){
        Bus exists = busRepo.findByBusNo(bus.getBusNo()).orElse(null);
        if(exists!=null){
            throw new AlreadyExists("Bus Already Exists.");
        }
        Bus myBus = busRepo.save(bus);
        return myBus;
    }

    public Bus getBusById(Long id){
        return busRepo.findById(id).orElseThrow(()-> new ResourceNotFound("Bus not found"));
    }

    public Bus getBusByBusNo(String bus_no){
        return busRepo.findByBusNo(bus_no).orElseThrow(()-> new ResourceNotFound("Bus not found"));
    }

    public List<Bus> getAllBus(){
        return busRepo.findAll();
    }

}
