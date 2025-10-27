package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString

public class Employee {
    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String dept;
    private String email;
    private double salary;
    @Column(name = "USERNAME")
    private String userName;
    private String password;
    private String roles;//ROLE_HR, ROLE_EMPLOYEE
}
