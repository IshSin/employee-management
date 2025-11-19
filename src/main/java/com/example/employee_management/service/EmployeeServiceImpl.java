package com.example.employee_management.service;

import com.example.employee_management.dto.EmployeeDTO;
import com.example.employee_management.exception.EmployeeNotFoundException;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    @Override
    public Employee create(EmployeeDTO dto) {
        log.info("Creating employee: {}", dto);
        Employee employee = Employee.builder()
                .name(dto.name())
                .designation(dto.designation())
                .salary(dto.salary())
                .build();

        return repository.save(employee);
    }

    @Override
    public Employee getById(Long id) {
        log.info("Fetching employee with id {}", id);
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException(id));
    }

    @Override
    public List<Employee> getAll() {
        log.info("Fetching all employees");
        return repository.findAll();
    }

    @Override
    public Employee update(Long id, EmployeeDTO dto) {
        log.info("Updating employee {}", id);
        Employee employee = getById(id);

        employee.setName(dto.name());
        employee.setDesignation(dto.designation());
        employee.setSalary(dto.salary());

        return repository.save(employee);
    }

    @Override
    public void delete(Long id) {
        log.warn("Deleting employee {}", id);
        Employee employee = getById(id);
        repository.delete(employee);
    }
}
