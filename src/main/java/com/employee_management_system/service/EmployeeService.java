package com.employee_management_system.service;

import java.util.List;

import com.employee_management_system.dto.EmployeeRequestDTO;
import com.employee_management_system.dto.EmployeeResponseDTO;

public interface EmployeeService {

    EmployeeResponseDTO addEmployee(EmployeeRequestDTO dto);
    
    EmployeeResponseDTO getEmployeeById(Long id);
    

    List<EmployeeResponseDTO> getAllEmployees();

    String deleteEmployee(Long id);

    EmployeeResponseDTO updateEmployee(Long id, EmployeeRequestDTO dto);



}