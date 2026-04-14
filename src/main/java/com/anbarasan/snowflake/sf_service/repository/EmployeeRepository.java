package com.anbarasan.snowflake.sf_service.repository;

import com.anbarasan.snowflake.sf_service.entity.Employee;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    // fully qualified schema + table + sequence names
    private static final String SCHEMA        = "SF_SCHEMA_ANB";
    private static final String TABLE         = SCHEMA + ".EMPLOYEES";
    private static final String SEQUENCE_NEXT = "SELECT " + SCHEMA + ".EMPLOYEES_SEQ.NEXTVAL";

    private final RowMapper<Employee> rowMapper = (rs, rowNum) -> {
        Employee emp = new Employee();
        emp.setId(rs.getLong("ID"));
        emp.setName(rs.getString("NAME"));
        emp.setDepartment(rs.getString("DEPARTMENT"));
        emp.setSalary(rs.getDouble("SALARY"));
        return emp;
    };

    // READ ALL
    public List<Employee> findAll() {
        String sql = "SELECT ID, NAME, DEPARTMENT, SALARY FROM " + TABLE;
        return jdbcTemplate.query(sql, rowMapper);
    }

    // READ BY ID
    public Optional<Employee> findById(Long id) {
        String sql = "SELECT ID, NAME, DEPARTMENT, SALARY FROM " + TABLE + " WHERE ID = ?";
        List<Employee> result = jdbcTemplate.query(sql, rowMapper, id);
        return result.stream().findFirst();
    }

    // READ BY DEPARTMENT
    public List<Employee> findByDepartment(String department) {
        String sql = "SELECT ID, NAME, DEPARTMENT, SALARY FROM " + TABLE + " WHERE DEPARTMENT = ?";
        return jdbcTemplate.query(sql, rowMapper, department);
    }

    // CREATE
    public Employee save(Employee employee) {
        // get next ID from sequence — fully qualified
        Long nextId = jdbcTemplate.queryForObject(SEQUENCE_NEXT, Long.class);

        String sql = "INSERT INTO " + TABLE + " (ID, NAME, DEPARTMENT, SALARY) VALUES (?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                nextId,
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary()
        );

        employee.setId(nextId);
        return employee;
    }

    // UPDATE
    public Employee update(Long id, Employee employee) {
        String sql = "UPDATE " + TABLE + " SET NAME = ?, DEPARTMENT = ?, SALARY = ? WHERE ID = ?";
        jdbcTemplate.update(sql,
                employee.getName(),
                employee.getDepartment(),
                employee.getSalary(),
                id
        );
        employee.setId(id);
        return employee;
    }

    // DELETE
    public void deleteById(Long id) {
        String sql = "DELETE FROM " + TABLE + " WHERE ID = ?";
        jdbcTemplate.update(sql, id);
    }
}