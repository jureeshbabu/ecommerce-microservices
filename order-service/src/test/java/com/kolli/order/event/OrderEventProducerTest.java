package com.kolli.order.event;
import com.kolli.order.model.Order; import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor; import org.springframework.kafka.core.KafkaTemplate;
import static org.junit.jupiter.api.Assertions.*; import static org.mockito.Mockito.*;
class OrderEventProducerTest{
 @Test void publishesJsonPayloadToTopic(){
  KafkaTemplate<String,String> kafka=mock(KafkaTemplate.class);
  Order o=new Order(1L,"Phone",1,999.0); o.setId(10L);
  new OrderEventProducer(kafka).publishOrderCreated(o);
  ArgumentCaptor<String> payload=ArgumentCaptor.forClass(String.class);
  verify(kafka).send(eq("order-created"),eq("10"),payload.capture());
  assertTrue(payload.getValue().contains("\"orderId\":10")); }
 @Test void consumerHandlesPayload(){ new OrderEventConsumer().onOrderCreated("{\"orderId\":10}"); }
}
