package com.jsp.ems.model;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseStructure<T> {
    private LocalDateTime time;
    private int statusCode;
    private String msg;
    private T data;

    public ResponseStructure(LocalDateTime time) {
        this.time = LocalDateTime.now();
    }
}
