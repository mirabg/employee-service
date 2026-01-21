package com.greg.employee.service;

import com.greg.employee.dto.EmployeeCreateDTO;
import com.greg.employee.dto.EmployeeDTO;
import com.greg.employee.dto.EmployeeUpdateDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface EmployeeService {
    List<EmployeeDTO> getAllEmployees();
    EmployeeDTO getEmployeeById(String id);
    EmployeeDTO createEmployee(EmployeeCreateDTO employeeCreateDTO);
    EmployeeDTO updateEmployee(EmployeeUpdateDTO employeeUpdateDTO);
    EmployeeDTO deleteEmployeeById(String id);
    Page<EmployeeDTO> getAllEmployees(int page, int size, String sortBy, String direction);
}
