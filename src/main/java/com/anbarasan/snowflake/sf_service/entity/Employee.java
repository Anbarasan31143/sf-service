package com.anbarasan.snowflake.sf_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "EMPLOYEES", schema = "SF_SCHEMA_ANB")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "emp_seq")
    @SequenceGenerator(
            name       = "emp_seq",
            sequenceName = "EMPLOYEES_SEQ",
            allocationSize = 1           // must match INCREMENT in Snowflake
    )
    @Column(name = "ID", updatable = false, nullable = false)
    private Long id;

    @Column(name = "NAME")
    private String name;

    @Column(name = "DEPARTMENT")
    private String department;

    @Column(name = "SALARY")
    private Double salary;
}