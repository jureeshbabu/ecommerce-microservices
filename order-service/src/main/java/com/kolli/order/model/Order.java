package com.kolli.order.model;
import javax.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="orders")
public class Order{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long customerId; private String productName; private Integer quantity; private Double totalAmount;
 private String status; private LocalDateTime createdAt;
 public Order(){} public Order(Long c,String p,Integer q,Double t){customerId=c;productName=p;quantity=q;totalAmount=t;status="CREATED";createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public void setId(Long i){id=i;}
 public Long getCustomerId(){return customerId;} public void setCustomerId(Long c){customerId=c;}
 public String getProductName(){return productName;} public void setProductName(String p){productName=p;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer q){quantity=q;}
 public Double getTotalAmount(){return totalAmount;} public void setTotalAmount(Double t){totalAmount=t;}
 public String getStatus(){return status;} public void setStatus(String s){status=s;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime c){createdAt=c;} }
