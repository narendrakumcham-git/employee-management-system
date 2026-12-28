package com.jsp.ems.service;

import com.jsp.ems.dto.ResponseDto;
import com.jsp.ems.dto.RequestDto;
import com.jsp.ems.exception.EmployeeNotFoundException;
import com.jsp.ems.exception.InvalidCredentialsException;
import com.jsp.ems.model.Employee;
import com.jsp.ems.repository.EmployeeRespository;
import com.jsp.ems.service.imp.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImp implements EmployeeService {

    private final EmployeeRespository employeeRespository;
    private final ObjectMapper objectMapper;

    public Employee fetch(long id) {
        Employee emp = employeeRespository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("employee with given id: " + id + " is not present"));
        return emp;
    }

    public ResponseEntity<ResponseDto> fetchEmployee(long id) {
        Employee emp = fetch(id);
        return ResponseEntity.ok(objectMapper.convertValue(emp, ResponseDto.class));
    }

    public ResponseEntity<ResponseDto> createEmployee(RequestDto emp) {
        if (employeeRespository.existsByEmail(emp.getEmail()))
            throw new InvalidCredentialsException("Email already exists");
        Employee dbEmp = objectMapper.convertValue(emp, Employee.class);
        return ResponseEntity.ok(objectMapper.convertValue(employeeRespository.save(dbEmp), ResponseDto.class));
    }

    public ResponseEntity<ResponseDto> updateEmployee(long id, RequestDto emp) {
        if(!employeeRespository.existsById(id))
            throw new EmployeeNotFoundException("Employee is not exist by given id: "+id);
        Employee requestEmployee = objectMapper.convertValue(emp, Employee.class);
        requestEmployee.setId(id);
        return ResponseEntity.ok(objectMapper.convertValue(employeeRespository.save(requestEmployee), ResponseDto.class));
    }

    public ResponseEntity<ResponseDto> signIn(String email, String password) {
        if (!employeeRespository.existsByEmail(email))
            throw new InvalidCredentialsException("Email not Found");
        Employee emp = employeeRespository.findByEmailAndPassword(email, password)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid Password"));
        return ResponseEntity.ok(objectMapper.convertValue(emp, ResponseDto.class));
    }

    public ResponseEntity<ResponseDto> updateEmail(long id, String oldEmail, String newEmail) {
        if (!employeeRespository.existsByIdAndEmail(id,oldEmail))
            throw new InvalidCredentialsException("Email with provided id: "+id+" is not Found");
        Employee emp = fetch(id);
        emp.setEmail(newEmail);
        return ResponseEntity.ok(objectMapper.convertValue(employeeRespository.save(emp), ResponseDto.class));
    }

    public ResponseEntity<ResponseDto> updatePassword(String email, String oldPassword, String newPassword) {
        if (!employeeRespository.existsByEmail(email))
            throw new InvalidCredentialsException("Email not Found");
        Employee emp = employeeRespository.findByEmailAndPassword(email, oldPassword)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid Password"));
        emp.setPassword(newPassword);
        return ResponseEntity.ok(objectMapper.convertValue(employeeRespository.save(emp), ResponseDto.class));
    }

    public ResponseEntity<String> deleteEmployee(long id) {
        if(!employeeRespository.existsById(id))
            throw new EmployeeNotFoundException("Employee is not exist by given id: "+id);
        employeeRespository.deleteById(id);
        return ResponseEntity.ok("Employee with given id: " + id + " deleted sucessfully");
    }

    public List<ResponseDto> fetchAllEmployee() {
        List<ResponseDto> empList = employeeRespository.findAll()
                .stream().map(u -> objectMapper.convertValue(u, ResponseDto.class))
                .toList();
        return empList;
    }
}
