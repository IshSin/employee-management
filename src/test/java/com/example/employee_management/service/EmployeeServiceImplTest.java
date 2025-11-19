package com.example.employee_management.service;

import com.example.employee_management.dto.EmployeeDTO;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository repository;

    @InjectMocks
    private EmployeeServiceImpl service;

    private Employee employee;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        employee = new Employee();
    }

    @Test
    void testCreateEmployee() {
        when(repository.save(employee)).thenReturn(employee);
        Employee saved = service.create(any(EmployeeDTO.class));
        assertNotNull(saved);
        assertEquals("John", saved.getName());
    }

    @Test
    void testGetAllEmployees() {
        when(repository.findAll()).thenReturn(List.of(employee));
        List<Employee> list = service.getAll();
        assertEquals(1, list.size());
    }

    @Test
    void testGetEmployeeById() {
        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        Employee result = service.getById(1L);
        assertEquals("John", result.getName());
    }

    @Test
    void testGetEmployeeById_NotFound() {
        when(repository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.getById(1L));
    }

    @Test
    void testUpdateEmployee() {
        Employee updated = new Employee();

        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        when(repository.save(any(Employee.class))).thenReturn(updated);

        Employee result = service.update(eq(1L), any(EmployeeDTO.class));

        assertEquals("Updated", result.getName());

    }

    @Test
    void testDeleteEmployee() {
        doNothing().when(repository).deleteById(1L);
        service.delete(1L);
        verify(repository, times(1)).deleteById(1L);
    }
}
