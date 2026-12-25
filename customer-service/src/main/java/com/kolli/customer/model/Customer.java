package com.kolli.customer.model;
import javax.persistence.*;
@Entity @Table(name="customers")
public class Customer{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false,unique=true) private String email; private String city;
 public Customer(){} public Customer(String n,String e,String c){name=n;email=e;city=c;}
 public Long getId(){return id;} public void setId(Long i){id=i;}
 public String getName(){return name;} public void setName(String n){name=n;}
 public String getEmail(){return email;} public void setEmail(String e){email=e;}
 public String getCity(){return city;} public void setCity(String c){city=c;} }
