package com.example.Security.Entity;

import com.example.Security.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;
import java.util.Set;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Document
@Builder
public class Persons {
    @Id
    private Integer id;
    private String name;
    private String password;
    private Set<Role> roles;
    private Double salary;
    private Date dateOfJoin;

}
