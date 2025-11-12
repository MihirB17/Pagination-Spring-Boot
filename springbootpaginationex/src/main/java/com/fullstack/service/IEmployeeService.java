package com.fullstack.service;

import com.fullstack.entity.Employee;

import javax.swing.*;
import java.util.List;

public interface IEmployeeService {
    List<Employee> saveAll(List<Employee> employeeList);

    Object findAll(int page, int size, String sortBy);

}
