package com.jsp.ems.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;


@Data
@JsonPropertyOrder({"id", "name", "sal", "email", "gender", "status"})
public class ResponseDto {
    private long id;
    private String name;
    private double sal;
    private String email;
    private String gender;
    private String status;
}
