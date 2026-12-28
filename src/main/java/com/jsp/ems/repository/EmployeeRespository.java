package com.jsp.ems.repository;

import com.jsp.ems.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRespository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    Optional<Employee> findByEmailAndPassword(String email, String password);

    boolean existsByIdAndEmail(long id,String email);

}
