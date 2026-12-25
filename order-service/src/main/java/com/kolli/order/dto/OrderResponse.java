package com.kolli.order.dto;
import com.kolli.order.model.Order;
public class OrderResponse{ private Order order; private String customerName;
 public OrderResponse(Order o,String c){order=o;customerName=c;}
 public Order getOrder(){return order;} public String getCustomerName(){return customerName;} }
