package com.ncm.order.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ncm.order.Dto.Product;
import com.ncm.order.Entity.Order;
import com.ncm.order.Dto.Payment;
import com.ncm.order.Feign.PaymentClient;
import com.ncm.order.Feign.ProductClient;
import com.ncm.order.Repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repository;

    @Autowired
    private ProductClient productClient;

    @Autowired
    private PaymentClient paymentClient;

    public Order createOrder(Order order){

     
        Product product = productClient.getProduct(order.getProductId());

        if(product == null){
            throw new RuntimeException("Product not found");
        }

      
        Double totalPrice = product.getPrice() * order.getQuantity();
        order.setTotalPrice(totalPrice);
        order.setStatus("CREATED");

      
        Order savedOrder = repository.save(order);

        Payment payment = new Payment();
        payment.setAmount(savedOrder.getTotalPrice());
        payment.setCustomerName(savedOrder.getCustomerName());
        payment.setEmail(savedOrder.getEmail());
        payment.setPhone("9999999999");
        payment.setOrderId(savedOrder.getId().toString());


        paymentClient.createOrder(payment);

        return savedOrder;
    }
    
    public Order getOrderById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));
    }

   
    public void updateStatus(Long id, String status) {

        Order order = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found with id: " + id));

        order.setStatus(status);  

        repository.save(order);    
    }
}