package com.greg.employee.controller;

import com.greg.employee.dto.EmployeeCreateDTO;
import com.greg.employee.dto.EmployeeDTO;
import com.greg.employee.dto.EmployeeUpdateDTO;
import com.greg.employee.service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<List<EmployeeDTO>> getAllEmployees() {
        List<EmployeeDTO> employees = employeeService.getAllEmployees();
        return ResponseEntity.ok(employees);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDTO> getEmployeeById(@PathVariable String id) {
        EmployeeDTO employee = employeeService.getEmployeeById(id);
        if (employee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(employee);
    }

    @PostMapping
    public ResponseEntity<EmployeeDTO> createEmployee(@Valid @RequestBody EmployeeCreateDTO employeeCreateDTO) {
        EmployeeDTO createdEmployee = employeeService.createEmployee(employeeCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEmployee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployeeDTO> updateEmployee(
            @PathVariable String id,
            @Valid @RequestBody EmployeeUpdateDTO employeeUpdateDTO) {

        // Ensure the ID in the path matches the ID in the DTO
        if (!id.equals(employeeUpdateDTO.getId())) {
            return ResponseEntity.badRequest().build();
        }

        EmployeeDTO updatedEmployee = employeeService.updateEmployee(employeeUpdateDTO);
        if (updatedEmployee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedEmployee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<EmployeeDTO> deleteEmployee(@PathVariable String id) {
        EmployeeDTO deletedEmployee = employeeService.deleteEmployeeById(id);
        if (deletedEmployee == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(deletedEmployee);
    }

    @GetMapping("/paginated")
    public ResponseEntity<Page<EmployeeDTO>> getPaginatedEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") String direction) {

        Page<EmployeeDTO> employees = employeeService.getAllEmployees(page, size, sortBy, direction);
        return ResponseEntity.ok(employees);
    }
}
