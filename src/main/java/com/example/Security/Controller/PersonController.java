package com.example.Security.Controller;

import com.example.Security.DTO.PersonDTO;
import com.example.Security.Entity.Persons;
import com.example.Security.Services.PersonsServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    private PersonsServices service;

    public PersonController(PersonsServices service) {
        this.service = service;
    }
    @PostMapping()
    public ResponseEntity<?> postPerson(@RequestBody List<Persons> person) {
        boolean ok = service.savePerson(person);
        if (ok) {
            return new ResponseEntity<>(HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_ACCEPTABLE);
    }

    @GetMapping("/user")
    public ResponseEntity<?> userResponse() {
        List<Persons> list = service.allUser("USER");
        if (list != null) {
            return new ResponseEntity<>(list, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/employee")
    public ResponseEntity<?> employeeResponse() {
        List<Persons> list = service.allUser("EMPLOYEE");
        if (list != null) {
            return new ResponseEntity<>(list, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/admin")
    public ResponseEntity<?> adminResponse() {
        List<Persons> list = service.allUser("ADMIN");
        if (list != null) {
            return new ResponseEntity<>(list, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
