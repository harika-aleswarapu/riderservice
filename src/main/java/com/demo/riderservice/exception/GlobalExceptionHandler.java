package com.demo.riderservice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.demo.riderservice.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {

 @ExceptionHandler(RiderNotFoundException.class)
 public ResponseStructure<String> customerNotFound() {

  ResponseStructure<String> rs = new ResponseStructure<>();

  rs.setStatuscode(HttpStatus.NOT_FOUND.value());
  rs.setMessage("Rider Not Found");
  rs.setData("No Data");

  return rs;
 }
}