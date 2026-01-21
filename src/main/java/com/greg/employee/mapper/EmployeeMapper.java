package com.greg.employee.mapper;

import com.greg.employee.dto.EmployeeCreateDTO;
import com.greg.employee.dto.EmployeeDTO;
import com.greg.employee.dto.EmployeeUpdateDTO;
import com.greg.employee.entity.Employee;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public EmployeeDTO toDTO(Employee employee) {
        if (employee == null) {
            return null;
        }

        return new EmployeeDTO(
            employee.getId(),
            employee.getName(),
            employee.getSurname(),
            employee.getEmail(),
            employee.getPosition(),
            employee.getAge(),
            employee.getCreatedAt(),
            employee.getUpdatedAt()
        );
    }

    public Employee toEntity(EmployeeDTO employeeDTO) {
        if (employeeDTO == null) {
            return null;
        }

        return new Employee(
            employeeDTO.getId(),
            employeeDTO.getName(),
            employeeDTO.getSurname(),
            employeeDTO.getEmail(),
            employeeDTO.getPosition(),
            employeeDTO.getAge(),
            employeeDTO.getCreatedAt(),
            employeeDTO.getUpdatedAt()
        );
    }

    public Employee toEntity(EmployeeCreateDTO createDTO) {
        if (createDTO == null) {
            return null;
        }

        Employee employee = new Employee();
        employee.setName(createDTO.getName());
        employee.setSurname(createDTO.getSurname());
        employee.setEmail(createDTO.getEmail());
        employee.setPosition(createDTO.getPosition());
        employee.setAge(createDTO.getAge());

        return employee;
    }

    public Employee updateEntityFromDTO(EmployeeUpdateDTO updateDTO, Employee employee) {
        if (updateDTO == null || employee == null) {
            return employee;
        }

        employee.setName(updateDTO.getName());
        employee.setSurname(updateDTO.getSurname());
        employee.setEmail(updateDTO.getEmail());
        employee.setPosition(updateDTO.getPosition());
        employee.setAge(updateDTO.getAge());

        return employee;
    }
}
