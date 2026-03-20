package com.ncm.payment.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.ncm.payment.dto.Order;

@FeignClient(name = "order-service")
public interface OrderClient {

    @GetMapping("/orders/{id}")
    Order getOrderById(@PathVariable Long id);

    @PutMapping("/orders/update-status/{id}")
    void updateOrderStatus(@PathVariable Long id,
                           @RequestParam String status);
}
