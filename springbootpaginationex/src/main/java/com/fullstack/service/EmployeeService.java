package com.fullstack.service;

import com.fullstack.entity.Employee;
import com.fullstack.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService implements IEmployeeService  {

    private final EmployeeRepository employeeRepository;

    @Override
    public List<Employee> saveAll(List<Employee> employeeList) {
        return employeeRepository.saveAll(employeeList);
    }

    //Pagination Logic
    @Override
    public Object findAll(int page, int size, String sortBy) {

        Pageable pageable = PageRequest.of(page,size, Sort.by(sortBy));

        return employeeRepository.findAll(pageable);

    }
}
