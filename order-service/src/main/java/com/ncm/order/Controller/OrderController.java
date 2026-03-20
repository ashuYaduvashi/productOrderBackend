package com.ncm.order.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ncm.order.Entity.Order;
import com.ncm.order.Service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

 @Autowired
 private OrderService service;

 @PostMapping
 public Order createOrder(@RequestBody Order order){
  return service.createOrder(order);
 }
 
 @GetMapping("/{id}")
 public Order getOrder(@PathVariable Long id){
     return service.getOrderById(id);
 }

 @PutMapping("/update-status/{id}")
 public void updateStatus(@PathVariable Long id,
                          @RequestParam String status){
     service.updateStatus(id, status);
 }
 
}