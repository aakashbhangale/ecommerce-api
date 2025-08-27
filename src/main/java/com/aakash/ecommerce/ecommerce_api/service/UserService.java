package com.aakash.ecommerce.ecommerce_api.service;

import com.aakash.ecommerce.ecommerce_api.dto.UserResponse;
import com.aakash.ecommerce.ecommerce_api.model.User;
import com.aakash.ecommerce.ecommerce_api.repository.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {
    @Autowired
    IUserRepository repo;
    private BCryptPasswordEncoder encoder=new BCryptPasswordEncoder(12);

    public List<UserResponse> getUsers(){
        return repo.findAll().stream()
                .map(user -> new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getRole()))
                .collect(Collectors.toList());
    }

    public UserResponse addUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        User userAdded = repo.save(user);
        UserResponse userResponse = new UserResponse();
        userResponse.setUsername(userAdded.getUsername());
        userResponse.setEmail(userAdded.getEmail());
        userResponse.setId(userAdded.getId());
        return userResponse;
    }

    public void deleteUser(Integer id){
        repo.deleteById(id);
    }
}
