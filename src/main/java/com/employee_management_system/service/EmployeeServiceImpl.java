package com.employee_management_system.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.employee_management_system.dto.EmployeeRequestDTO;
import com.employee_management_system.dto.EmployeeResponseDTO;
import com.employee_management_system.entity.Department;
import com.employee_management_system.entity.Employee;
import com.employee_management_system.exception.ResourceNotFoundException;
import com.employee_management_system.repository.DepartmentRepository;
import com.employee_management_system.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    @Autowired
    private DepartmentRepository departmentRepo;


    // CREATE
    @Override
    public EmployeeResponseDTO addEmployee(EmployeeRequestDTO dto) {

        if (repo.existsByEmail(dto.getEmail())) {
            throw new ResourceNotFoundException("Email already exists");
        }

        // Validate department
        Department dept = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid Department Id"));

        Employee emp = new Employee();
        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());
        emp.setDepartmentId(dto.getDepartmentId());

        Employee saved = repo.save(emp);

        return toDTO(saved, dept.getName());
    }


    // READ ONE
    @Override
    public EmployeeResponseDTO getEmployeeById(Long id) {

        Employee emp = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        Department dept = departmentRepo.findById(emp.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        return toDTO(emp, dept.getName());
    }


    // READ ALL
    @Override
    public List<EmployeeResponseDTO> getAllEmployees() {

        List<Employee> list = repo.findAll();

        return list.stream()
                .map(emp -> {
                    Department dept = departmentRepo.findById(emp.getDepartmentId())
                            .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
                    return toDTO(emp, dept.getName());
                })
                .collect(Collectors.toList());
    }


    // DELETE
    @Override
    public String deleteEmployee(Long id) {

        Employee emp = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        repo.delete(emp);

        return "Employee deleted successfully";
    }


    // UPDATE
    @Override
    public EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto) {

        Employee emp = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        Department dept = departmentRepo.findById(dto.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Invalid Department Id"));

        emp.setName(dto.getName());
        emp.setEmail(dto.getEmail());
        emp.setSalary(dto.getSalary());
        emp.setDepartmentId(dto.getDepartmentId());

        Employee updated = repo.save(emp);

        return toDTO(updated, dept.getName());
    }


    // Helper Method: Convert Entity to DTO
    private EmployeeResponseDTO toDTO(Employee emp, String departmentName) {

        EmployeeResponseDTO dto = new EmployeeResponseDTO();
        dto.setId(emp.getId());
        dto.setName(emp.getName());
        dto.setEmail(emp.getEmail());
        dto.setSalary(emp.getSalary());
        dto.setDepartmentName(departmentName);

        return dto;
    }
}
