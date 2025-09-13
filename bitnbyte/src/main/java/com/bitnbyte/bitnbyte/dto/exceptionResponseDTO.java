package com.bitnbyte.bitnbyte.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class exceptionResponseDTO {

    private String apiPath;
    private HttpStatus statuscode;
    private String errorMessage;
    private LocalDateTime errorTime;
}
