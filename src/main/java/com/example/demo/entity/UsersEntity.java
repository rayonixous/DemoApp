package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name= "users")
public class UsersEntity {
    @Id
    @Column(name= "username")
    private String username;

    @Column(name= "password")
    private String password;

    @Column(name= "role")
    private String role;
}
