package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name= "worker")
public class MyTestEntity {
    @Id
    @Column(name= "worker_id")
    private int worker_id;

    @Column(name= "first_name")
    private String first_name;

    @Column(name= "last_name")
    private String last_name;

    @Column(name= "salary")
    private int salary;

    @Column(name= "joining_date")
    private String joining_date;

    @Column(name= "department")
    private String department;
}

