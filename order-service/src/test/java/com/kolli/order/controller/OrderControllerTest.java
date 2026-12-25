package com.kolli.order.controller;
import com.kolli.order.client.CustomerClient; import com.kolli.order.dto.CustomerDto;
import com.kolli.order.event.OrderEventProducer;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType; import org.springframework.test.web.servlet.MockMvc;
import static org.mockito.Mockito.*; import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc
class OrderControllerTest{
 @Autowired MockMvc mvc; @MockBean CustomerClient customers; @MockBean OrderEventProducer producer;
 @Test void placeOrder() throws Exception{
  CustomerDto c=new CustomerDto(); c.setId(1L); c.setName("Asha");
  when(customers.getCustomer(1L)).thenReturn(c);
  mvc.perform(post("/api/orders").contentType(MediaType.APPLICATION_JSON)
    .content("{\"customerId\":1,\"productName\":\"Phone\",\"quantity\":1,\"totalAmount\":999.0}"))
    .andExpect(status().isCreated()).andExpect(jsonPath("$.customerName").value("Asha"))
    .andExpect(jsonPath("$.order.status").value("CREATED"));
  verify(producer).publishOrderCreated(any()); }
 @Test void invalidOrder400() throws Exception{
  mvc.perform(post("/api/orders").contentType(MediaType.APPLICATION_JSON)
    .content("{\"customerId\":1,\"productName\":\"\",\"quantity\":0,\"totalAmount\":-5}"))
    .andExpect(status().isBadRequest()); }
}
