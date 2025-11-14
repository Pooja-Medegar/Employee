package com.spring.SpringFirstProj.controller;

import com.spring.SpringFirstProj.entity.Employee;
import com.spring.SpringFirstProj.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Request;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController
{
 @Autowired
private final EmployeeService employeeService;

@GetMapping
public ResponseEntity<List<Employee>> getAllEmployees()
{
    return ResponseEntity.ok(employeeService.getAllEmployees());
}

@GetMapping("/{id}")
public ResponseEntity<Optional<Employee>> getEmployeeDetail(@PathVariable Long id)
{
    Optional<Employee> emp = employeeService.getEmployeeById(id);
    return ResponseEntity.ok(emp);
}
//@PostMapping
//    public ResponseEntity<Employee> createEmployee(RequestBody Employee employee){
//        return ResponseEntity.status(HttpStatus.CREATED).
//                body(employeeService.saveEmployee(employee));
//}
}
