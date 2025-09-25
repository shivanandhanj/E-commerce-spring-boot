package com.example.SpringBasics;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Service
@RestController
@RequestMapping("api/users")
public class GreetingService {

    private final ModelRepository modelRepository;

    public GreetingService(ModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    @GetMapping
    public List<Model> getUsers() {
        return modelRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Model> getUserById(@PathVariable String id){
        return modelRepository.findById(id);
    }

    @PostMapping
    public Model createUser(@RequestBody Model user) {
        System.out.println("User data:"+user.getName()+" "+user.getAge());
        return modelRepository.save(user);
    }
}
