package com.smart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.smart.entity.Employ;

public interface EmployeeRepository extends JpaRepository<Employ, Long> {
}