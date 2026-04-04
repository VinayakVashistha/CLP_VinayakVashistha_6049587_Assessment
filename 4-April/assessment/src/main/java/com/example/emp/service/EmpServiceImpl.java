package com.example.emp.service;

import java.util.List;
import java.util.stream.Collectors;
import java.time.LocalDate;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

import com.example.emp.dto.EmpDto;
import com.example.emp.entity.Emp;
import com.example.emp.repository.EmpRepository;

@Service
public class EmpServiceImpl implements EmpService {

    private final EmpRepository repo;

    public EmpServiceImpl(EmpRepository repo) {
        this.repo = repo;
    }

    @PostConstruct
    public void loadData() {
        repo.save(new Emp(null, "Rahul", 20000.0, LocalDate.now(), "hr"));
        repo.save(new Emp(null, "Amit", 35000.0, LocalDate.now().plusDays(1), "production"));
        repo.save(new Emp(null, "Neha", 45000.0, LocalDate.now().plusDays(2), "hr"));
    }

    private EmpDto mapToDto(Emp e) {
        return new EmpDto(
            e.getEmpId(),
            e.getEmpName(),
            e.getEmpSal(),
            e.getEmpDoj(),
            e.getDeptName()
        );
    }

    private Emp mapToEntity(EmpDto d) {
        Emp e = new Emp();
        e.setEmpId(d.getEmpId());
        e.setEmpName(d.getEmpName());
        e.setEmpSal(d.getEmpSal());
        e.setEmpDoj(d.getEmpDoj());
        e.setDeptName(d.getDeptName());
        return e;
    }

    public List<EmpDto> getAllEmployees() {
        return repo.findAll()
                   .stream()
                   .map(this::mapToDto)
                   .collect(Collectors.toList());
    }

    public EmpDto getEmployeeById(Integer id) {
        return repo.findById(id)
                   .map(this::mapToDto)
                   .orElse(null);
    }

    public void updateEmployee(EmpDto dto) {
        repo.save(mapToEntity(dto));
    }

    public void deleteEmployee(Integer id) {
        repo.deleteById(id);
    }
}