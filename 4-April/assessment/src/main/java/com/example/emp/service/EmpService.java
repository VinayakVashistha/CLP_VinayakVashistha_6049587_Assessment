package com.example.emp.service;

import java.util.List;
import com.example.emp.dto.EmpDto;

public interface EmpService {

    List<EmpDto> getAllEmployees();

    EmpDto getEmployeeById(Integer id);

    void updateEmployee(EmpDto dto);

    void deleteEmployee(Integer id);
}