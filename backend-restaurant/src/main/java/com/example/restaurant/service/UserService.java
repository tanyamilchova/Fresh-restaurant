package com.example.restaurant.service;

import com.example.restaurant.dto.UserRegisterDTO;
import com.example.restaurant.model.User;
import com.example.restaurant.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UserService {

    @Autowired
   UserRepository userRepository;

    public String saveUser(UserRegisterDTO userRegisterDTO){
        User user = new User(userRegisterDTO.getFirstName(),
                userRegisterDTO.getLastName(),
                userRegisterDTO.getEmail(),
                userRegisterDTO.getRole(),
                null);

       return userRepository.save(user).getId();
    }

    public User getUserById(String id){
        return userRepository.findById(id).orElse(null);
    }

    public List<User> findAll() {
        return userRepository.findAll();
    }

}
