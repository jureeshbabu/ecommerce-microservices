package com.kolli.customer.repository;
import com.kolli.customer.model.Customer; import org.springframework.data.jpa.repository.JpaRepository;
public interface CustomerRepository extends JpaRepository<Customer,Long>{}
