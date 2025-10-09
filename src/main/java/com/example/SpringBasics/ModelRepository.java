package com.example.SpringBasics;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface ModelRepository extends MongoRepository<Model, String> {
    Model findByUsername(String name);

}
