package com.jsp.ems.service.imp;

import com.jsp.ems.dto.RequestDto;
import com.jsp.ems.dto.ResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface EmployeeService {

    ResponseEntity<ResponseDto> fetchEmployee(long id);

    ResponseEntity<ResponseDto> createEmployee(RequestDto emp);

    ResponseEntity<ResponseDto> updateEmployee(long id ,RequestDto emp);

    ResponseEntity<ResponseDto> signIn(String email, String password);

    ResponseEntity<ResponseDto> updateEmail(long id, String email, String password);

    ResponseEntity<ResponseDto> updatePassword(String email, String oldPassword, String newPassword);

    ResponseEntity<String> deleteEmployee(long id);

    List<ResponseDto> fetchAllEmployee();
}
