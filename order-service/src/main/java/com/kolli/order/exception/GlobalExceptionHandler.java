package com.kolli.order.exception;
import feign.FeignException; import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*; import java.util.*;
@RestControllerAdvice public class GlobalExceptionHandler{
 @ExceptionHandler(NoSuchElementException.class)
 public ResponseEntity<Map<String,Object>> notFound(NoSuchElementException ex){ return body(404,ex.getMessage()); }
 @ExceptionHandler(FeignException.NotFound.class)
 public ResponseEntity<Map<String,Object>> customerNotFound(FeignException.NotFound ex){ return body(404,"Customer not found"); }
 @ExceptionHandler(MethodArgumentNotValidException.class)
 public ResponseEntity<Map<String,Object>> invalid(MethodArgumentNotValidException ex){
  List<String> e=new ArrayList<String>(); ex.getBindingResult().getFieldErrors().forEach(f->e.add(f.getField()+": "+f.getDefaultMessage()));
  Map<String,Object> m=new LinkedHashMap<String,Object>(); m.put("status",400); m.put("errors",e); return ResponseEntity.badRequest().body(m); }
 private ResponseEntity<Map<String,Object>> body(int s,String msg){ Map<String,Object> m=new LinkedHashMap<String,Object>(); m.put("status",s); m.put("message",msg); return ResponseEntity.status(s).body(m); }
}
