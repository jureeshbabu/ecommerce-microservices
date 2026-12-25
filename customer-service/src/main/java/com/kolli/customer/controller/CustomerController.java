package com.kolli.customer.controller;
import com.kolli.customer.dto.CustomerRequest; import com.kolli.customer.model.Customer;
import com.kolli.customer.repository.CustomerRepository;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import javax.validation.Valid; import java.util.*;
@RestController @RequestMapping("/api/customers")
public class CustomerController{
 private final CustomerRepository repo;
 public CustomerController(CustomerRepository r){repo=r;}
 @PostMapping public ResponseEntity<Customer> create(@Valid @RequestBody CustomerRequest r){
  return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(new Customer(r.getName(),r.getEmail(),r.getCity()))); }
 @GetMapping("/{id}") public Customer get(@PathVariable Long id){
  return repo.findById(id).orElseThrow(()->new NoSuchElementException("Customer not found: "+id)); }
 @GetMapping public List<Customer> list(){ return repo.findAll(); }
}
