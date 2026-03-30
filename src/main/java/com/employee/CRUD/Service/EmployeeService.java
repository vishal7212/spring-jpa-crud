package com.employee.CRUD.Service;

import com.employee.CRUD.Repository.EmployeeRepository;
import com.employee.CRUD.entity.EmployeeEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public EmployeeEntity getEmployeeByID(int id){
        Optional<EmployeeEntity> emp = employeeRepository.findById(id);

        if (emp.isPresent()) {
            return emp.get();
        } else {
            throw new RuntimeException("Employee not found with id: " + id);
        }

    }
}
