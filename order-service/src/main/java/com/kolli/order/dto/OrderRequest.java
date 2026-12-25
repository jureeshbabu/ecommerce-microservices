package com.kolli.order.dto;
import javax.validation.constraints.*;
public class OrderRequest{
 @NotNull private Long customerId; @NotBlank private String productName;
 @NotNull @Min(1) private Integer quantity; @NotNull @Positive private Double totalAmount;
 public Long getCustomerId(){return customerId;} public void setCustomerId(Long c){customerId=c;}
 public String getProductName(){return productName;} public void setProductName(String p){productName=p;}
 public Integer getQuantity(){return quantity;} public void setQuantity(Integer q){quantity=q;}
 public Double getTotalAmount(){return totalAmount;} public void setTotalAmount(Double t){totalAmount=t;} }
