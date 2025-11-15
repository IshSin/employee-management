package com.example.employee_management.service;

import static org.junit.jupiter.api.Assertions.*;

import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeServiceImpl service;

    private Employee employee;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        employee = new Employee(1L, "John", "john@test.com", "IT", 50000.0);
    }

    @Test
    void testCreateEmployee() {
        when(repository.save(employee)).thenReturn(employee);
        Employee saved = service.createEmployee(employee);
        assertNotNull(saved);
        assertEquals("John", saved.getName());
    }

    @Test
    void testGetAllEmployees() {
        when(repository.findAll()).thenReturn(List.of(employee));
        List<Employee> list = service.getAllEmployees();
        assertEquals(1, list.size());
    }

    @Test
    void testGetEmployeeById() {
        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        Employee result = service.getEmployeeById(1L);
        assertEquals("John", result.getName());
    }

    @Test
    void testGetEmployeeById_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getEmployeeById(1L));
    }

    @Test
    void testUpdateEmployee() {
        Employee updated = new Employee(1L, "Updated", "u@test.com", "HR", 60000.0);

        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        when(repository.save(any(Employee.class))).thenReturn(updated);

        Employee result = service.updateEmployee(1L, updated);

        assertEquals("Updated", result.getName());
        assertEquals("HR", result.getDepartment());
    }

    @Test
    void testDeleteEmployee() {
        doNothing().when(repository).deleteById(1L);
        service.deleteEmployee(1L);
        verify(repository, times(1)).deleteById(1L);
    }
}
