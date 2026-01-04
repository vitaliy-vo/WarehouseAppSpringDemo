package com.example.Warehourse.service;

import com.example.Warehourse.dal.repository.UserRepository;
import com.example.Warehourse.infrastructure.entity.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public UserEntity createUser(UserEntity userEntity){
        return userRepository.save(userEntity);
    }

    public List<UserEntity> getAllActiveUsers(){
       return userRepository.findByActive(true);
    }

    public List<UserEntity> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<UserEntity> getUserByLogin(String login){
        return userRepository.findByLogin(login);
    }

    public long getActiveUserCount() {
        return userRepository.countByActiveTrue();
    }

}
