package com.fullstack.repository;

import com.fullstack.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.swing.*;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {

    //custom methods


}
