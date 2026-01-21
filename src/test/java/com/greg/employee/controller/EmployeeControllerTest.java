package com.greg.employee.controller;

import com.greg.employee.dto.EmployeeCreateDTO;
import com.greg.employee.dto.EmployeeDTO;
import com.greg.employee.dto.EmployeeUpdateDTO;
import com.greg.employee.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

class EmployeeControllerTest {

    @Mock
    private EmployeeService employeeService;

    @InjectMocks
    private EmployeeController employeeController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void getAllEmployees_ShouldReturnAllEmployees() {
        // Arrange
        EmployeeDTO employee1 = new EmployeeDTO("1", "John", "Doe", "john@example.com", "Developer", 30);
        EmployeeDTO employee2 = new EmployeeDTO("2", "Jane", "Smith", "jane@example.com", "Manager", 35);
        List<EmployeeDTO> employees = Arrays.asList(employee1, employee2);
        
        when(employeeService.getAllEmployees()).thenReturn(employees);
        
        // Act
        ResponseEntity<List<EmployeeDTO>> response = employeeController.getAllEmployees();
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(employees, response.getBody());
    }

    @Test
    void getEmployeeById_WhenEmployeeExists_ShouldReturnEmployee() {
        // Arrange
        EmployeeDTO employee = new EmployeeDTO("1", "John", "Doe", "john@example.com", "Developer", 30);
        
        when(employeeService.getEmployeeById("1")).thenReturn(employee);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.getEmployeeById("1");
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(employee, response.getBody());
    }

    @Test
    void getEmployeeById_WhenEmployeeDoesNotExist_ShouldReturnNotFound() {
        // Arrange
        when(employeeService.getEmployeeById("999")).thenReturn(null);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.getEmployeeById("999");
        
        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void createEmployee_ShouldReturnCreatedEmployee() {
        // Arrange
        EmployeeCreateDTO createDTO = new EmployeeCreateDTO("John", "Doe", "john@example.com", "Developer", 30);
        EmployeeDTO createdEmployee = new EmployeeDTO("1", "John", "Doe", "john@example.com", "Developer", 30);
        
        when(employeeService.createEmployee(any(EmployeeCreateDTO.class))).thenReturn(createdEmployee);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.createEmployee(createDTO);
        
        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdEmployee, response.getBody());
    }

    @Test
    void updateEmployee_WhenEmployeeExistsAndIdsMatch_ShouldReturnUpdatedEmployee() {
        // Arrange
        EmployeeUpdateDTO updateDTO = new EmployeeUpdateDTO("1", "John", "Doe", "john@example.com", "Senior Developer", 31);
        EmployeeDTO updatedEmployee = new EmployeeDTO("1", "John", "Doe", "john@example.com", "Senior Developer", 31);
        
        when(employeeService.updateEmployee(any(EmployeeUpdateDTO.class))).thenReturn(updatedEmployee);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.updateEmployee("1", updateDTO);
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(updatedEmployee, response.getBody());
    }

    @Test
    void updateEmployee_WhenIdsDoNotMatch_ShouldReturnBadRequest() {
        // Arrange
        EmployeeUpdateDTO updateDTO = new EmployeeUpdateDTO("2", "John", "Doe", "john@example.com", "Developer", 30);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.updateEmployee("1", updateDTO);
        
        // Assert
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void updateEmployee_WhenEmployeeDoesNotExist_ShouldReturnNotFound() {
        // Arrange
        EmployeeUpdateDTO updateDTO = new EmployeeUpdateDTO("1", "John", "Doe", "john@example.com", "Developer", 30);
        
        when(employeeService.updateEmployee(any(EmployeeUpdateDTO.class))).thenReturn(null);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.updateEmployee("1", updateDTO);
        
        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void deleteEmployee_WhenEmployeeExists_ShouldReturnDeletedEmployee() {
        // Arrange
        EmployeeDTO deletedEmployee = new EmployeeDTO("1", "John", "Doe", "john@example.com", "Developer", 30);
        
        when(employeeService.deleteEmployeeById("1")).thenReturn(deletedEmployee);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.deleteEmployee("1");
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(deletedEmployee, response.getBody());
    }

    @Test
    void deleteEmployee_WhenEmployeeDoesNotExist_ShouldReturnNotFound() {
        // Arrange
        when(employeeService.deleteEmployeeById("999")).thenReturn(null);
        
        // Act
        ResponseEntity<EmployeeDTO> response = employeeController.deleteEmployee("999");
        
        // Assert
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void getPaginatedEmployees_ShouldReturnPaginatedEmployees() {
        // Arrange
        EmployeeDTO employee1 = new EmployeeDTO("1", "John", "Doe", "john@example.com", "Developer", 30);
        EmployeeDTO employee2 = new EmployeeDTO("2", "Jane", "Smith", "jane@example.com", "Manager", 35);
        List<EmployeeDTO> employees = Arrays.asList(employee1, employee2);
        Page<EmployeeDTO> employeePage = new PageImpl<>(employees);
        
        when(employeeService.getAllEmployees(anyInt(), anyInt(), anyString(), anyString())).thenReturn(employeePage);
        
        // Act
        ResponseEntity<Page<EmployeeDTO>> response = employeeController.getPaginatedEmployees(0, 10, "id", "ASC");
        
        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(employeePage, response.getBody());
    }
}