package com.example.Security.DTO;

import com.example.Security.Enum.Role;
import lombok.Data;

import java.util.Date;
import java.util.Set;

@Data
public class LoginRequestBody {
    private Integer id;
    private String name;
    private String password;
    private Set<Role> roles;
    private Double salary;
    private Date dateOfJoin;

}
