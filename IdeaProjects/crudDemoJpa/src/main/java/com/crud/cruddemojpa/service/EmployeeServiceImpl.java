package com.crud.cruddemojpa.service;

import com.crud.cruddemojpa.dao.EmployeeRepository;
import com.crud.cruddemojpa.entity.Employee;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private EmployeeRepository employeeDao;
    @Autowired
    public EmployeeServiceImpl(EmployeeRepository theEmployeeDao) {
        employeeDao = theEmployeeDao;
    }
    @Override
    public List<Employee> findAll() {
        return employeeDao.findAll();
    }

    @Override
    public Employee findById(int theId) {
        Optional<Employee> result = employeeDao.findById(theId);
        Employee theEmployee = null;
        if (result.isPresent()){
            theEmployee =result.get();
        }else
            throw new RuntimeException("Did not find employee id - " + theId);
        return theEmployee;
    }
    @Transactional
    @Override
    public Employee save(Employee theEmployee) {
        return employeeDao.save(theEmployee);
    }
    @Transactional
    @Override
    public void deleteById(int theId) {
        employeeDao.deleteById(theId);
    }
}
