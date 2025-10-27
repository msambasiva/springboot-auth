package com.example.demo.controller;

import com.example.demo.dto.AuthRequest;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;
import com.example.demo.service.JwtService;
import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    AuthenticationManager authenticationManager;
    @GetMapping("/welcome")
    public String greeting(){
        System.out.println("Hello World");
        return "Welcome to Java Techie";
    }
    //user - samba

    //samba -employee
    //viswa-HR
    //kondal - manager & hr
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Integer id) {
//
//        public Employee getEmployee(int id){
        return employeeService.findEmployeeById(id);
    }

    //samba -employee
    //viswa-HR
    //kondal - manager & hr

    //all - manager-hr -
    @GetMapping("/all")
    public List<Employee> getEmployees(){
        return employeeService.findEmployees();
    }

    //hr

    //samba -employee
    //viswa-HR
    //kondal - manager & hr

    @PostMapping("/create")
    public void addEmployee(@RequestBody Employee employee){
        System.out.println(employee.getName());
        employeeService.createEmployee(employee);
    }
    @PostMapping("/authenticate")
    public String authenticate(@RequestBody AuthRequest authRequest) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.getUserName(), authRequest.getPassword()));
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(authRequest.getUserName());
        } else{
            throw new  UsernameNotFoundException("User Not Found");
        }
    }

    @GetMapping("/favicon.ico")
    @ResponseBody
    void disableFavicon() {
        // Do nothing
    }
}
