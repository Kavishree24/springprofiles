package com.ssm.Employee.service;

import com.ssm.Employee.dto.EmployeeDTO;
import com.ssm.Employee.entity.EmployeeEntity;
import com.ssm.Employee.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeDTO add(EmployeeDTO employeeDTO){
        EmployeeEntity employeeEntity = EmployeeEntity.builder()
                .name(employeeDTO.getName())
                .designation(employeeDTO.getDesignation())
                .build();
        employeeRepository.save(employeeEntity);
        return EmployeeDTO.builder()
                .name(employeeEntity.getName())
                .designation(employeeEntity.getDesignation())
                .build();

    }

    public EmployeeDTO get(String id){
        EmployeeEntity employeeEntity = employeeRepository.findById(id).orElseThrow();
        return EmployeeDTO.builder()
                .name(employeeEntity.getName())
                .designation(employeeEntity.getDesignation())
                .build();

    }

    public EmployeeDTO update(EmployeeDTO employeeDTO,String id){
        EmployeeEntity employeeEntity = employeeRepository.findById(id).orElseThrow();
        employeeEntity.setName(employeeDTO.getName());
        employeeEntity.setDesignation(employeeDTO.getDesignation());
        employeeRepository.save(employeeEntity);
        return EmployeeDTO.builder()
                .name(employeeEntity.getName())
                .designation(employeeEntity.getDesignation())
                .build();
    }

    public String delete(String id){
        EmployeeEntity employeeEntity = employeeRepository.findById(id).orElseThrow();
        employeeRepository.delete(employeeEntity);
        return "deleted successfully";
    }
    public List<EmployeeDTO> getAll() {
        List<EmployeeEntity> employeeEntities = employeeRepository.findAll();
        List<EmployeeDTO> employeeDTOs = new ArrayList<>();

        for (EmployeeEntity e : employeeEntities) {
            employeeDTOs.add(EmployeeDTO.builder()
                    .name(e.getName())
                    .designation(e.getDesignation())
                    .build());
        }

        return employeeDTOs;
    }




}
