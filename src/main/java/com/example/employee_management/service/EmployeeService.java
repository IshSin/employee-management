package com.example.employee_management.service;

import com.example.employee_management.dto.EmployeeDTO;
import com.example.employee_management.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee create(EmployeeDTO dto);

    Employee getById(Long id);

    List<Employee> getAll();

    Employee update(Long id, EmployeeDTO dto);

    void delete(Long id);
}
