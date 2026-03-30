package com.employee.CRUD.Controller;

import com.employee.CRUD.Service.EmployeeService;
import com.employee.CRUD.entity.EmployeeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    @GetMapping("/getByID/{id}")
    public EmployeeEntity getEmployeeByID(@PathVariable int id){
         return employeeService.getEmployeeByID(id);
    }

}
