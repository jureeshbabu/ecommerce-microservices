package com.kolli.order.client;
import com.kolli.order.dto.CustomerDto;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*;
@FeignClient(name="customer-service",url="${customer-service.base-url:http://localhost:8081}")
public interface CustomerClient{ @GetMapping("/api/customers/{id}") CustomerDto getCustomer(@PathVariable("id") Long id); }
