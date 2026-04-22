package com.restaurant.bai1.controller;

import com.restaurant.bai1.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    @GetMapping("/employees")
    public String showEmployeeList(Model model) {
        List<Employee> employeess = new ArrayList<>();
        employeess.add(new Employee(1,"Tran Minh Duc","Phong Kinh doanh",7.6));
        employeess.add(new Employee(2,"Tran Minh B","Phong Kinh doanh",8.6));
        employeess.add(new Employee(3,"Doan Nhat Cuong","Phong ke toan",5.6));


        model.addAttribute("employees", employeess);
        return "employees";
    }
}