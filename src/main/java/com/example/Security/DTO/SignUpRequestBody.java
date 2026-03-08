package com.example.Security.DTO;

import com.example.Security.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class SignUpRequestBody {
    private Integer id;
    private String name;
    private String password;
    private Set<Role> roles;
    private Double salary;
    private Date dateOfJoin;
}
