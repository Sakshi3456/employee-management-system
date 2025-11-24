package com.employee_management_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.employee_management_system.dto.EmployeeRequestDTO;
import com.employee_management_system.dto.EmployeeResponseDTO;
import com.employee_management_system.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;


    // CREATE
    @PostMapping
    public EmployeeResponseDTO addEmployee(@RequestBody EmployeeRequestDTO dto) {
        return service.addEmployee(dto);
    }


    // READ ONE
    @GetMapping("/{id}")
    public EmployeeResponseDTO getEmployee(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }


    // READ ALL
    @GetMapping
    public List<EmployeeResponseDTO> getAll() {
        return service.getAllEmployees();
    }


    // UPDATE
    @PutMapping("/{id}")
    public EmployeeResponseDTO updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeRequestDTO dto) {

        return service.updateEmployee(id, dto);
    }


    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return service.deleteEmployee(id);
    }
}














