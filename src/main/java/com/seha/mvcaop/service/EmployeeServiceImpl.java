package com.seha.mvcaop.service;

import com.seha.mvcaop.dao.EmployeeRepository;
import com.seha.mvcaop.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;

    //constructor injection
    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

/*
    @Override
    public List<Employee> findAll() {
        //delegate the call to the DAO
        return employeeRepository.findAll();
    }
*/
    @Override
    public List<Employee> findAll() {
        //delegate the call to the DAO
        return employeeRepository.findAllByOrderByLastNameAsc();
    }


    @Override
    public Employee findById(int id) {

        Optional<Employee> employeeOrNullRes = employeeRepository.findById(id);
        Employee employee;

        if (employeeOrNullRes.isPresent()) {
            employee = employeeOrNullRes.get(); //Employee obj is found in the wrapper
            return employee;
        } else {
            throw new RuntimeException("Employee with id " + id + " is not found!");
        }

    }

    @Override
    //@Transactional
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    //@Transactional
    public void deleteById(int id) {
        employeeRepository.deleteById(id);
    }
}