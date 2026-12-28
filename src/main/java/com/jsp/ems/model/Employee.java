package com.jsp.ems.model;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "employees")
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO,generator = "myemployees")
    @SequenceGenerator(allocationSize = 1,initialValue = 101,name = "myemployees")
    private Long id;
    private String name;
    private double sal;
    private String email;
    private String password;
    private String gender;
    private String status;
}
