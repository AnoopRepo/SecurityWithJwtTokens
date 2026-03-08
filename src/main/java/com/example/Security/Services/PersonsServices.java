package com.example.Security.Services;

import com.example.Security.Entity.Persons;
import com.example.Security.Repo.PersonRepo;
import org.springframework.security.core.Authentication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonsServices {

    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private BCryptPasswordEncoder encoder;

//    public PersonsServices(BCryptPasswordEncoder encoder) {
//        this.encoder = encoder;
//    }
    private PersonRepo repo;

    public PersonsServices(PersonRepo repo) {
        this.repo = repo;
    }

    public List<Persons> allUser(String user) {
        List<Persons> list = repo.findByRoles(user);
        return list;
    }

    public boolean savePerson(List<Persons> person) {
        for(Persons per:person){
            per.setPassword(encoder.encode(per.getPassword()));
        }
        repo.saveAll(person);
        return true;
    }

    public String verify(Persons persons) {
        Authentication authentication= authManager.authenticate(new UsernamePasswordAuthenticationToken(persons.getName(),persons.getPassword()));
        if(authentication.isAuthenticated()){
            return persons.getRoles().toString();
        }
        return "Unautherized user";
    }
}
