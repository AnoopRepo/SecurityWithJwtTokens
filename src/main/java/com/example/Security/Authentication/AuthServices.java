package com.example.Security.Authentication;

import com.example.Security.DTO.LoginRequestBody;
import com.example.Security.DTO.LoginResponseBody;
import com.example.Security.DTO.SignUpRequestBody;
import com.example.Security.DTO.SignUpResponseBody;
import com.example.Security.Entity.Persons;
import com.example.Security.Repo.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class AuthServices {

    private final AuthenticationManager manager;

    private final jwtToken jwtToken;
    @Autowired
     private PersonRepo repo;

    public AuthServices(AuthenticationManager manager, jwtToken token, jwtToken jwtToken) {
        this.manager = manager;
        this.jwtToken = jwtToken;

    }


    public LoginResponseBody Login(LoginRequestBody authRequestBody) {
        Authentication authentication=manager.authenticate(
                new UsernamePasswordAuthenticationToken(authRequestBody.getName(),authRequestBody.getPassword())
        );

        Persons persons= repo.findByName(authRequestBody.getName());
        String token=jwtToken.generateToken(persons) ;

        return new LoginResponseBody(token, persons.getId()) ;
    }

    public SignUpResponseBody SignUp(SignUpRequestBody signRequestBody) throws IllegalAccessException {
        Persons person=repo.findByName(signRequestBody.getName());
        if(person!=null)  throw  new RuntimeException("User Already Exist !!");
        person=repo.save(Persons.builder()
                        .id(signRequestBody.getId())
                        .roles(signRequestBody.getRoles())
                        .name(signRequestBody.getName())
                        .password(signRequestBody.getPassword())
                        .dateOfJoin(new Date(System.currentTimeMillis()))
                        .salary(signRequestBody.getSalary())
                .build());
        return new SignUpResponseBody(person.getId(), person.getName());
    }
}
