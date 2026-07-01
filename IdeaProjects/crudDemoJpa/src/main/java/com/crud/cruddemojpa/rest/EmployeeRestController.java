package com.crud.cruddemojpa.rest;

import com.crud.cruddemojpa.dao.EmployeeRepository;
import com.crud.cruddemojpa.entity.Employee;
import com.crud.cruddemojpa.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    private JsonMapper jsonMapper;
    private EmployeeRepository employeeRepository;
    private EmployeeService employeeService;

    public EmployeeRestController(EmployeeService theEmployeeService , JsonMapper theJsonMapper) {
        employeeService = theEmployeeService;
        jsonMapper = theJsonMapper;
    }
    @GetMapping("/employees")
    public List<Employee> findAll(){
        return employeeService.findAll();
    }
    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee (@PathVariable int employeeId){
        Employee theEmployee = employeeService.findById(employeeId);
        if(theEmployee == null){
            throw new RuntimeException("Employee id not found - " + employeeId);
        }
        return theEmployee;
    }
    @PostMapping("/employees")
    public Employee updateEmployee( @RequestBody Employee theEmployee){
       theEmployee.setId(0);
        Employee dbEmployee = employeeService.save(theEmployee);
        return dbEmployee;
    }
    @PutMapping("/employees")
    public Employee updateEmployeePut(@RequestBody Employee theEmployee){
        Employee dbEmployee = employeeService.save(theEmployee);
        return dbEmployee;
    }
    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId){
        employeeService.deleteById(employeeId);
        return "Deleted employee id - " + employeeId;
    }
    @PatchMapping("/employees/{employeeId}")
    public Employee updateEmployeePatch(@PathVariable int employeeId, @RequestBody Map<String, Object> patchPayload){
        Employee tempEmployee = employeeService.findById(employeeId);
        if (tempEmployee == null){
            throw new RuntimeException("Employee id not found - " + employeeId);
        }
        if (patchPayload.containsKey("id")){
            throw new RuntimeException("Cannot update id" + employeeId);
        }
        Employee patchedEmployee = jsonMapper.updateValue(tempEmployee, patchPayload);
        Employee dbEmployee = employeeService.save(patchedEmployee);
        return dbEmployee;

    }
}

