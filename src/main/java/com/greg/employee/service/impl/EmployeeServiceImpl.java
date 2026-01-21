package com.greg.employee.service.impl;

import com.greg.employee.dto.EmployeeCreateDTO;
import com.greg.employee.dto.EmployeeDTO;
import com.greg.employee.dto.EmployeeUpdateDTO;
import com.greg.employee.entity.Employee;
import com.greg.employee.mapper.EmployeeMapper;
import com.greg.employee.repository.EmployeeRepository;
import com.greg.employee.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDTO getEmployeeById(String id) {
        return employeeRepository.findById(id)
                .map(employeeMapper::toDTO)
                .orElse(null);
    }

    @Override
    public EmployeeDTO createEmployee(EmployeeCreateDTO employeeCreateDTO) {
        Employee employee = employeeMapper.toEntity(employeeCreateDTO);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMapper.toDTO(savedEmployee);
    }

    @Override
    public EmployeeDTO updateEmployee(EmployeeUpdateDTO employeeUpdateDTO) {
        return employeeRepository.findById(employeeUpdateDTO.getId())
                .map(employee -> {
                    Employee updatedEmployee = employeeMapper.updateEntityFromDTO(employeeUpdateDTO, employee);
                    return employeeMapper.toDTO(employeeRepository.save(updatedEmployee));
                })
                .orElse(null);
    }

    @Override
    public EmployeeDTO deleteEmployeeById(String id) {
        return employeeRepository.findById(id)
                .map(employee -> {
                    employeeRepository.delete(employee);
                    return employeeMapper.toDTO(employee);
                })
                .orElse(null);
    }

    @Override
    public Page<EmployeeDTO> getAllEmployees(int page, int size, String sortBy, String direction) {
        Sort sort = Sort.by(Sort.Direction.fromString(direction), sortBy);
        PageRequest pageRequest = PageRequest.of(page, size, sort);
        return employeeRepository.findAll(pageRequest)
                .map(employeeMapper::toDTO);
    }
}
