package com.ncm.order.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.ncm.order.Dto.Payment;

@FeignClient(name = "payment-service")
public interface PaymentClient {

    
    @PostMapping("/api/payment/create-order")
    String createOrder(@RequestBody Payment payment);


    @PostMapping("/api/payment/update-order")
    String updateOrderStatus(
            @RequestParam String paymentId,
            @RequestParam String orderId,
            @RequestParam String status
    );
}