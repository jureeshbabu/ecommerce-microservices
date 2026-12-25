package com.kolli.order.service;
import com.kolli.order.client.CustomerClient; import com.kolli.order.dto.*;
import com.kolli.order.event.OrderEventProducer; import com.kolli.order.model.Order;
import com.kolli.order.repository.OrderRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.util.*;
@Service public class OrderService{
 private final OrderRepository repo; private final CustomerClient customers; private final OrderEventProducer producer;
 public OrderService(OrderRepository r,CustomerClient c,OrderEventProducer p){repo=r;customers=c;producer=p;}
 @Transactional public OrderResponse placeOrder(OrderRequest r){
  CustomerDto customer=customers.getCustomer(r.getCustomerId()); // synchronous validation via OpenFeign
  Order saved=repo.save(new Order(r.getCustomerId(),r.getProductName(),r.getQuantity(),r.getTotalAmount()));
  producer.publishOrderCreated(saved); // asynchronous event via Kafka
  return new OrderResponse(saved,customer.getName()); }
 public Order getOrder(Long id){ return repo.findById(id).orElseThrow(()->new NoSuchElementException("Order not found: "+id)); }
 public List<Order> ordersForCustomer(Long customerId){ return repo.findByCustomerId(customerId); }
}
