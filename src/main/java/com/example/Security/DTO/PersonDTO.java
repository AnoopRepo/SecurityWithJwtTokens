package com.example.Security.DTO;

import com.example.Security.Enum.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.util.Date;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PersonDTO {
    @Id
    private Integer id;
    private String name;
    private List<Role> list;
    private Double salary;
    private Date dateOfJoin;


}
