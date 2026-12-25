package com.kolli.order.event;
import org.slf4j.*; import org.springframework.kafka.annotation.KafkaListener; import org.springframework.stereotype.Component;
@Component public class OrderEventConsumer{
 private static final Logger log=LoggerFactory.getLogger(OrderEventConsumer.class);
 @KafkaListener(topics=OrderEventProducer.TOPIC,groupId="${spring.kafka.consumer.group-id:order-notification-group}")
 public void onOrderCreated(String payload){
  // In production this would send an email/SMS notification; here it is logged.
  log.info("Notification: order created event received: {}",payload); }
}
