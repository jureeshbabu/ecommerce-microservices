package com.kolli.order.event;
import com.kolli.order.model.Order; import org.slf4j.*;
import org.springframework.kafka.core.KafkaTemplate; import org.springframework.stereotype.Component;
@Component public class OrderEventProducer{
 private static final Logger log=LoggerFactory.getLogger(OrderEventProducer.class);
 public static final String TOPIC="order-created";
 private final KafkaTemplate<String,String> kafka;
 public OrderEventProducer(KafkaTemplate<String,String> k){kafka=k;}
 public void publishOrderCreated(Order o){
  String payload="{\"orderId\":"+o.getId()+",\"customerId\":"+o.getCustomerId()
    +",\"productName\":\""+o.getProductName()+"\",\"totalAmount\":"+o.getTotalAmount()+"}";
  kafka.send(TOPIC,String.valueOf(o.getId()),payload);
  log.info("Published order-created event for order {}",o.getId()); }
}
