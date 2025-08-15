package com.springsecurity.securitydemo.service;

import com.springsecurity.securitydemo.entity.Employee;
import com.springsecurity.securitydemo.repository.EmpRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmpService {

    @Autowired
    EmpRepo repo;

    public Employee create(Employee emp){
        return repo.save(emp);
    }

    public List<Employee> getAllEmp(){
        return repo.findAll();
    }
    public void delete(int id){
        repo.deleteById(id);
    }
    public String update(Employee emp, int id){
        Employee newEmp = repo.findById(id).orElse(null);
        if(newEmp != null){
            newEmp.setName(emp.getName());
            newEmp.setDomain(emp.getDomain());
            newEmp.setSalary(emp.getSalary());
            repo.save(newEmp);
            return "Update Successfully.";
        }
        return "User not found";
    }
}
