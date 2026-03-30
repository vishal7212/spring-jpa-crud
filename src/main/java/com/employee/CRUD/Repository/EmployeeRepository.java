package com.employee.CRUD.Repository;

import com.employee.CRUD.entity.EmployeeEntity;
import org.springframework.data.repository.CrudRepository;

public interface EmployeeRepository extends CrudRepository<EmployeeEntity, Integer> {

}
