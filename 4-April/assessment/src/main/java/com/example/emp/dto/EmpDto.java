package com.example.emp.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.FutureOrPresent;

public class EmpDto {

    private Integer empId;

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 25, message = "Name must be 3 to 25 characters")
    @Pattern(regexp = "^[A-Za-z ]+$", message = "Name must contain only alphabets")
    private String empName;

    @DecimalMin(value = "1000", message = "Salary must be at least 1000")
    @DecimalMax(value = "500000", message = "Salary must not exceed 500000")
    private Double empSal;

    @FutureOrPresent(message = "DOJ must be present or future date")
    private LocalDate empDoj;

    @Pattern(regexp = "^(hr|production)$", message = "Department must be hr or production")
    private String deptName;

    public EmpDto() {
    }

    public EmpDto(Integer empId, String empName, Double empSal, LocalDate empDoj, String deptName) {
        this.empId = empId;
        this.empName = empName;
        this.empSal = empSal;
        this.empDoj = empDoj;
        this.deptName = deptName;
    }

    public Integer getEmpId() {
        return empId;
    }

    public void setEmpId(Integer empId) {
        this.empId = empId;
    }

    public String getEmpName() {
        return empName;
    }

    public void setEmpName(String empName) {
        this.empName = empName;
    }

    public Double getEmpSal() {
        return empSal;
    }

    public void setEmpSal(Double empSal) {
        this.empSal = empSal;
    }

    public LocalDate getEmpDoj() {
        return empDoj;
    }

    public void setEmpDoj(LocalDate empDoj) {
        this.empDoj = empDoj;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }
}