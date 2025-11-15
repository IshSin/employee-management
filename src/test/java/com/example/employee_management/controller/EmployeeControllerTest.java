package com.example.employee_management.controller;

import com.example.employee_management.model.Employee;
import com.example.employee_management.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper mapper;

    @Mock
    private EmployeeService employeeService;


    @Test
    void testCreateEmployee() throws Exception {
        Employee employee = new Employee(null, "John", "john@test.com", "IT", 50000.0);
        Employee saved = new Employee(null, "John", "john@test.com", "IT", 50000.0);

        when(employeeService.createEmployee(employee)).thenReturn(saved);
        mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(employee)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("John"));
    }

    @Test
    void testGetAllEmployees() throws Exception {
        mockMvc.perform(get("/employees"))
                .andExpect(status().isOk());
    }

    @Test
    void testGetEmployeeById() throws Exception {

        Employee emp = new Employee(null, "A", "a@test.com", "HR", 40000.0);

        String response = mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(emp)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = mapper.readTree(response).get("id").asLong();


        mockMvc.perform(get("/employees/" + id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.email").value("a@test.com"));
    }

    @Test
    void testUpdateEmployee() throws Exception {
        Employee emp = new Employee(null, "Old", "old@test.com", "IT", 30000.0);

        String response = mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(emp)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = mapper.readTree(response).get("id").asLong();

        Employee updated = new Employee(id, "New", "new@test.com", "Finance", 60000.0);

        mockMvc.perform(put("/employees/" + id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New"));
    }

    @Test
    void testDeleteEmployee() throws Exception {
        Employee emp = new Employee(null, "Delete", "del@test.com", "Ops", 20000.0);

        String response = mockMvc.perform(post("/employees")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(emp)))
                .andReturn()
                .getResponse()
                .getContentAsString();

        Long id = mapper.readTree(response).get("id").asLong();

        mockMvc.perform(delete("/employees/" + id))
                .andExpect(status().isNoContent());
    }
}
