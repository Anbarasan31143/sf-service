package com.anbarasan.snowflake.sf_service.service;

import com.anbarasan.snowflake.sf_service.entity.Employee;
import com.anbarasan.snowflake.sf_service.exception.ResourceNotFoundException;
import com.anbarasan.snowflake.sf_service.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository repository;

    public List<Employee> getAll() {
        return repository.findAll();
    }

    public Employee getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));
    }

    public Employee create(Employee employee) {
        return repository.save(employee);
    }

    public Employee update(Long id, Employee updated) {
        Employee existing = getById(id);
        existing.setName(updated.getName());
        existing.setDepartment(updated.getDepartment());
        existing.setSalary(updated.getSalary());
        return repository.save(existing);
    }

    public void delete(Long id) {
        Employee existing = getById(id);
        repository.deleteById(existing.getId());
    }

    public List<Employee> getByDepartment(String department) {
        return repository.findByDepartment(department);
    }
}