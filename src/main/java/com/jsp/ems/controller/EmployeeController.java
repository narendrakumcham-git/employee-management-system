package com.jsp.ems.controller;

import com.jsp.ems.dto.ResponseDto;
import com.jsp.ems.dto.RequestDto;
import com.jsp.ems.service.imp.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDto> fetchEmployee(@PathVariable long id) {
        return employeeService.fetchEmployee(id);
    }

    @PostMapping("/signup")
    public ResponseEntity<ResponseDto> createEmployee(@Valid @RequestBody RequestDto emp) {
        return employeeService.createEmployee(emp);
    }

    @PutMapping("{id}/update")
    public ResponseEntity<ResponseDto> updateEmployee(@PathVariable long id, @Valid @RequestBody RequestDto emp) {
        return employeeService.updateEmployee(id, emp);
    }

    @GetMapping("/signin")
    public ResponseEntity<ResponseDto> signIn(@RequestHeader String email, @RequestHeader String password) {
        return employeeService.signIn(email, password);
    }

    @PatchMapping("/{id}/updateemail")
    public ResponseEntity<ResponseDto> updateEmail(@PathVariable long id,@RequestHeader String oldEmail, @Valid @RequestHeader String newMail) {
        return employeeService.updateEmail(id, oldEmail, newMail);
    }

    @PatchMapping("/updatepassword")
    public ResponseEntity<ResponseDto> updatePassword(@RequestHeader String email, @RequestHeader String oldPassword, @Valid @RequestHeader String newPassword) {
        return employeeService.updatePassword(email, oldPassword, newPassword);
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<String> deleteEmployee(@PathVariable long id) {
        return employeeService.deleteEmployee(id);
    }

    @GetMapping
    public List<ResponseDto> fetchAllEmployee() {
        return employeeService.fetchAllEmployee();
    }


}
