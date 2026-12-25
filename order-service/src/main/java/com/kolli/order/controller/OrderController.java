package com.kolli.order.controller;
import com.kolli.order.dto.*; import com.kolli.order.model.Order; import com.kolli.order.service.OrderService;
import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
import javax.validation.Valid; import java.util.List;
@RestController @RequestMapping("/api/orders")
public class OrderController{
 private final OrderService service;
 public OrderController(OrderService s){service=s;}
 @PostMapping public ResponseEntity<OrderResponse> place(@Valid @RequestBody OrderRequest r){
  return ResponseEntity.status(HttpStatus.CREATED).body(service.placeOrder(r)); }
 @GetMapping("/{id}") public Order get(@PathVariable Long id){ return service.getOrder(id); }
 @GetMapping("/customer/{customerId}") public List<Order> byCustomer(@PathVariable Long customerId){
  return service.ordersForCustomer(customerId); }
}
