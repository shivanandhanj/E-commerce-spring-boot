package com.example.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

import com.example.SpringBasics.Model;
import com.example.SpringBasics.ModelRepository;

@Service
public class CustomUserServiceDetails implements UserDetailsService {

    private final ModelRepository modelRepository;

    @Autowired
    public CustomUserServiceDetails(ModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Make sure ModelRepository has a method: findByUsername
        Model user = modelRepository.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("User not found: " + username);
        }
        return new User(user.getName(), user.getPassword(), new ArrayList<>());
    }
}
