package com.kolli.order.service;
import com.kolli.order.client.CustomerClient; import com.kolli.order.dto.*;
import com.kolli.order.event.OrderEventProducer; import com.kolli.order.model.Order;
import com.kolli.order.repository.OrderRepository;
import org.junit.jupiter.api.Test; import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*; import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
class OrderServiceTest{
 @Mock OrderRepository repo; @Mock CustomerClient customers; @Mock OrderEventProducer producer;
 @InjectMocks OrderService service;
 @Test void placeOrderValidatesCustomerSavesAndPublishes(){
  CustomerDto c=new CustomerDto(); c.setId(1L); c.setName("Asha");
  when(customers.getCustomer(1L)).thenReturn(c);
  when(repo.save(any(Order.class))).thenAnswer(i->i.getArgument(0));
  OrderRequest r=new OrderRequest(); r.setCustomerId(1L); r.setProductName("Phone"); r.setQuantity(1); r.setTotalAmount(999.0);
  OrderResponse resp=service.placeOrder(r);
  assertEquals("Asha",resp.getCustomerName()); assertEquals("CREATED",resp.getOrder().getStatus());
  verify(producer).publishOrderCreated(any(Order.class)); }
}
