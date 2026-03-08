package com.example.Security.Authentication;

import com.example.Security.Entity.Persons;
import com.example.Security.Repo.PersonRepo;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {
    private PersonRepo repo;
    private jwtToken util;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        log.info("icoming request {}" ,request.getRequestURI());

        final String requestztokenHeader= request.getHeader("Authorization");
        if(requestztokenHeader==null || !requestztokenHeader.startsWith("Bearer")){
            filterChain.doFilter(request,response);
            return;
        }
        String token=requestztokenHeader.split("Bearer")[1];
        String username=util.getUserNameFromToken(token);
        if (username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            Persons persons=repo.findByName(username);
            UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(persons,null
            ,null);
            SecurityContextHolder.getContext().setAuthentication(authToken);
        }
        filterChain.doFilter(request,response);
    }

    //this above part is verifiyng the token that is it correct or not
}
