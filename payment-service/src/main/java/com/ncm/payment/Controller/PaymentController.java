package com.ncm.payment.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ncm.payment.Entity.Payment;
import com.ncm.payment.Service.PaymentService;


@RestController
@RequestMapping("/api/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentser;
	
	@PostMapping("/create-order")
	public ResponseEntity<String> createOrder(@RequestBody Payment orders){
		try {
			String response=paymentser.createOrder(orders);
			return ResponseEntity.ok(response);
		}
		catch(Exception e){
		    e.printStackTrace(); // VERY IMPORTANT
		    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		           .body("Error create order: " + e.getMessage());
		}
	}
	
	
	@PostMapping("/update-order")
	public ResponseEntity<String> updateOrderStatus(@RequestParam String paymentId, @RequestParam String orderId, @RequestParam String status){
		paymentser.updateOrderStatus(paymentId,orderId,status);
		System.out.println("Order place sucessfully");
		return ResponseEntity.ok("order updated sucessfully");
	}
	

}
