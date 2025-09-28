package com.sathya.restapi.RestApiProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.RestApiProject.models.Employee;
import com.sathya.restapi.RestApiProject.service.EmployeeService;

@RestController
public class EmployController {

    @Autowired
    private EmployeeService employeeService;   // ✅ Autowired on field (no @PostMapping here)

    // ✅ @PostMapping should be on the method
    @PostMapping("/save")
    public void saveEmployee(@RequestBody Employee employee) {
        employeeService.saveEmployee(employee);
        System.out.println("Employee saved: " + employee.getName());
    }
}
