package com.example.SpringBasics;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("api/users")
public class GreetingService {

    private final ModelRepository modelRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;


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
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        System.out.println("User data:"+user.getName()+" "+user.getAge());
        return modelRepository.save(user);
    }
    @PutMapping("/{id}")
    // public Model updateUser(@RequestBody Model user, @PathVariable String id){
    //     Model Existinguser=modelRepository.findById(id).orElse(null);
    //     if(Existinguser==null){
    //         throw new RuntimeException("User not found with id: "+id);
    //     }

    //     Existinguser.setName(user.getName());
    //     Existinguser.setAge(user.getAge());
    //     return modelRepository.save(Existinguser);

    // }
    public Model updateUser(@RequestBody Model user, @PathVariable String id){
        Model existingUser=modelRepository.findById(id).orElse(null);
        if(existingUser==null){
            throw new RuntimeException("User not found with id: "+id);
        }

        String[] nullPropertyNames = NullPropertyUtils.getNullPropertyNames(user);
        org.springframework.beans.BeanUtils.copyProperties(user, existingUser, nullPropertyNames);
        return modelRepository.save(existingUser);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id){
        Model user=modelRepository.findById(id).orElse(null);
        if(user!=null){
            modelRepository.delete(user);
        }
        return ResponseEntity.ok().build();



    }




}
