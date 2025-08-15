package com.springsecurity.securitydemo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "securityEmp")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private Double salary;
    private String Domain;

    public Employee() {
    }

    public Employee(int id, String name, Double salary, String domain) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        Domain = domain;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public String getDomain() {
        return Domain;
    }

    public void setDomain(String domain) {
        Domain = domain;
    }
}
