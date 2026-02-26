package com.example.atm_machine.exception;

import com.example.atm_machine.dto.ApiResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
    public class GlobalExceptionHandler {


        @ExceptionHandler(RuntimeException.class)
        public ResponseEntity<ApiResponseDto> handle(RuntimeException ex) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponseDto(ex.getMessage(), null));
        }
    }

