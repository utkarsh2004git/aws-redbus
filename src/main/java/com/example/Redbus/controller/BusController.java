package com.example.Redbus.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Redbus.entity.Bus;
import com.example.Redbus.service.BusService;

@RestController
@RequestMapping("/bus")
public class BusController {

    @Autowired
    BusService busService;

    @PostMapping("")
    public Bus createBus(@RequestBody Bus bus){
        return busService.createBus(bus);
    }

    @GetMapping("/{id}")
    public Bus getBusById(@PathVariable Long id){
        return busService.getBusById(id);
    }

    @GetMapping("")
    public List<Bus> getAllBus(){
        return busService.getAllBus();
    }

    @GetMapping("/busNo/{bus_no}")
    public Bus getBusByBusNo(@PathVariable String bus_no){
        return busService.getBusByBusNo(bus_no);
    }
}
