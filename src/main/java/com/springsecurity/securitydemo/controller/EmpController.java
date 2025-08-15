package com.springsecurity.securitydemo.controller;

import com.springsecurity.securitydemo.entity.Employee;
import com.springsecurity.securitydemo.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("emp")
public class EmpController {

    @Autowired
    EmpService service;

    @PostMapping("/create")
    public Employee createEmp(@RequestBody Employee emp){
        return service.create(emp);
    }

    @GetMapping("/getAll")
    public List<Employee> getAllEmp(){
        return service.getAllEmp();
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id){
        service.delete(id);
        return "Deleted Successfully.";
    }

    @PutMapping("/update/{id}")
    public String updateEmp(@RequestBody Employee emp, @PathVariable int id){
        return service.update(emp, id);
    }
}
