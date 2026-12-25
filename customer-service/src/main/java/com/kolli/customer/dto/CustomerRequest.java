package com.kolli.customer.dto;
import javax.validation.constraints.*;
public class CustomerRequest{
 @NotBlank private String name; @NotBlank @Email private String email; private String city;
 public String getName(){return name;} public void setName(String n){name=n;}
 public String getEmail(){return email;} public void setEmail(String e){email=e;}
 public String getCity(){return city;} public void setCity(String c){city=c;} }
