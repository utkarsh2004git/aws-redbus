package com.example.Redbus.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.Redbus.entity.User;
import com.example.Redbus.exception.AlreadyExists;
import com.example.Redbus.exception.ResourceNotFound;
import com.example.Redbus.repository.UserRepository;

@Repository
public class UserService {

    @Autowired
    UserRepository userRepo;

    public User createUser(User user){

        User exists = userRepo.findByEmail(user.getEmail()).orElse(null);
        if(exists!=null){
            throw new AlreadyExists("User already exists");
        }

        User myUser = userRepo.save(user);
    
        return myUser;
    }
    
    public List<User> getAllUsers(){
        return userRepo.findAll();
    }

    public User getUserById(Long id){
        return userRepo.findById(id)
        .orElseThrow(()-> new ResourceNotFound("User not found."));
    }


}
