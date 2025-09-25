package com.example.SpringBasics;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Service;
@Service
public interface ModelRepository extends MongoRepository<Model, String> {
}