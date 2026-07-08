package com.example.NetoNoSQL.repository;

import com.example.NetoNoSQL.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface UserRepository extends MongoRepository<User, String> {

    List<User> findByName(String name);

    List<User> findByAge(int age);
}