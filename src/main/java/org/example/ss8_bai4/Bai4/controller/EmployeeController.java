package org.example.ss8_bai4.Bai4.controller;

import jakarta.validation.Valid;

import org.example.ss8_bai4.Bai4.model.UserDto;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class EmployeeController {

    @PostMapping("/hr/add-employee")
    public String saveEmployee(@Valid @ModelAttribute UserDto employeeDto,
                               BindingResult result,
                               Model model

    ) {

        if (result.hasErrors()) {

            model.addAttribute("employee", employeeDto);
            return "employee-form";
        }

        return "redirect:/success";
    }
}