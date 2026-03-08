package com.example.Security.Authentication;

import com.example.Security.DTO.LoginRequestBody;
import com.example.Security.DTO.LoginResponseBody;
import com.example.Security.DTO.SignUpRequestBody;
import com.example.Security.DTO.SignUpResponseBody;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthControler {
    @Autowired
    private AuthServices services;

//    public AuthControler(AuthServices services) {
//        this.services = services;
//    }

    @PostMapping("/Login")
    public ResponseEntity<LoginResponseBody>login(@RequestBody LoginRequestBody authRequestBody){
        LoginResponseBody auth=services.Login(authRequestBody);
        if (auth!=null){
            return new ResponseEntity<>(auth, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NON_AUTHORITATIVE_INFORMATION);
    }

    @PostMapping("/signUp")
    public ResponseEntity<SignUpResponseBody>signUp(@RequestBody SignUpRequestBody signRequestBody) throws IllegalAccessException {
        SignUpResponseBody auth=services.SignUp(signRequestBody);
        if (auth!=null){

            return new ResponseEntity<>(auth, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NON_AUTHORITATIVE_INFORMATION);
    }

}
