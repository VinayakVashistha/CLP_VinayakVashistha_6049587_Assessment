package com.example.emp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import com.example.emp.dto.EmpDto;
import com.example.emp.service.EmpService;

@Controller
public class EmpController {

    private final EmpService service;

    public EmpController(EmpService service) {
        this.service = service;
    }

    @GetMapping("/viewall")
    public String viewAll(Model model) {
        model.addAttribute("emps", service.getAllEmployees());
        return "view";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("emp", service.getEmployeeById(id));
        return "edit";
    }

    @PostMapping("/edit")
    public String updateEmp(@Valid @ModelAttribute("emp") EmpDto dto,
                            BindingResult result,
                            Model model) {

        if (result.hasErrors()) {
            return "edit";
        }

        service.updateEmployee(dto);
        model.addAttribute("message", "Employee Edited");
        model.addAttribute("emps", service.getAllEmployees());
        return "view";
    }

    @GetMapping("/delete/{id}")
    public String deleteEmp(@PathVariable Integer id, Model model) {
        service.deleteEmployee(id);
        model.addAttribute("message", "Employee Deleted");
        model.addAttribute("emps", service.getAllEmployees());
        return "view";
    }
}