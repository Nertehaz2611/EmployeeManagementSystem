package com.example.employeemanagement.controller;

import com.example.employeemanagement.model.Employee;
import com.example.employeemanagement.service.UtilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final List<Employee> employees = new ArrayList<>();

    @Autowired
    private UtilityService utilityService;

    @GetMapping
    public List<Employee> getAll() {
        return employees;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(@PathVariable int id) {
        Optional<Employee> emp = employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst();
        return emp.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Employee> addEmployee(@RequestBody Employee employee) {
        String code = utilityService.generateEmployeeCode(employee.getId());
        employee.setName(utilityService.formatName(employee.getName()) + " (" + code + ")");
        employees.add(employee);
        return ResponseEntity.ok(employee);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable int id,
                                                   @RequestBody Employee updated) {
        Optional<Employee> emp = employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst();
        if (emp.isPresent()) {
            Employee e = emp.get();
            e.setName(utilityService.formatName(updated.getName()));
            e.setEmail(updated.getEmail());
            return ResponseEntity.ok(e);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable int id) {
        boolean removed = employees.removeIf(e -> e.getId() == id);
        return removed ? ResponseEntity.ok().build() : ResponseEntity.notFound().build();
    }
}
