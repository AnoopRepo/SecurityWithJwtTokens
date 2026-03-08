package com.example.Security.Authentication;

import com.example.Security.Entity.Persons;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Data
@Component
public class jwtToken {

    @Value("${jwt.secretKey}")
    public String secrateKey;

    public SecretKey getSignature(){
        return Keys.hmacShaKeyFor(secrateKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(Persons user){
        return Jwts.builder()
                .subject(user.getName())
                .claim("user_id",user.getId().toString())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis()+1000*60*10))
                .signWith(getSignature())
                .compact();
    }

    public String getUserNameFromToken(String token) {
        Claims claims= Jwts.parser()
                .verifyWith(getSignature())//ye hota hai signature add jo ki server per hi rhita hai jise ki verify hota hai user same hai ki nahi
                .build()
                .parseSignedClaims(token)//aur ye hai token diya jata jise verufy karte hai jo ki response ata hai client se
                .getPayload();
        return claims.getSubject();
    }
}
