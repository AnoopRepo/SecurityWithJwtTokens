package com.example.Security.Repo;

import com.example.Security.Entity.Persons;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PersonRepo extends MongoRepository<Persons ,Integer> {

    List<Persons> findByRoles(String user);

    Persons findByName(String username);
}
