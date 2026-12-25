package com.kolli.order.repository;
import com.kolli.order.model.Order; import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface OrderRepository extends JpaRepository<Order,Long>{ List<Order> findByCustomerId(Long customerId); }
