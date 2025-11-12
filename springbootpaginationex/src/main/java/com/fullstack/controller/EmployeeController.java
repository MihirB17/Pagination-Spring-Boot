package com.fullstack.controller;

import com.fullstack.entity.Employee;
import com.fullstack.service.IEmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

    private final IEmployeeService employeeService;


    @PostMapping("/saveall")
    public ResponseEntity<List<Employee>> saveAll(@RequestBody List<Employee> employeeList){
        return new ResponseEntity<>(employeeService.saveAll(employeeList), HttpStatus.OK);


    }

    @GetMapping("/findall")
    public ResponseEntity<Object> findAll(@RequestParam(defaultValue = "0")int page,@RequestParam(defaultValue = "10")int size,@RequestParam(defaultValue = "empId")String sortBy){

        return new ResponseEntity<>(employeeService.findAll(page,size,sortBy),HttpStatus.OK);

    }
}
