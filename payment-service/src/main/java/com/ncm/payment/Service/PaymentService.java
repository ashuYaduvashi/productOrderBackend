//package com.ncm.payment.Service;
//
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//import org.json.JSONObject;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//import com.ncm.payment.Entity.Payment;
//import com.ncm.payment.Repository.PaymentRepository;
//import com.razorpay.Order;
//import com.razorpay.RazorpayClient;
//import com.razorpay.RazorpayException;
//
//@Service
//public class PaymentService {
//	
//	@Value("${razorpay.key_id}")
//	private String keyId;
//	@Value("${razorpay.key_secret}")
//	private String keySecret;
// 
//	@Autowired
//	private PaymentRepository paymentRepo;
//    @Autowired
//    private JavaMailSender javaMailSender;
//	
//	public String createOrder(Payment orders) throws RazorpayException {
//		RazorpayClient client=new RazorpayClient(keyId,keySecret);
//		
//		JSONObject orderRequest=new JSONObject();
//		orderRequest.put("amount",orders.getAmount());
//		orderRequest.put("currency", "INR");
//		orderRequest.put("receipt","txn_" + UUID.randomUUID());
//		
//		Order razorpayOrder=client.orders.create(orderRequest);
//		System.out.println(razorpayOrder.toString());
//		orders.setOrderId(razorpayOrder.get("id"));
//		orders.setStatus("CREATED");
//		orders.setCreatedAt(LocalDateTime.now());
//		
//		paymentRepo.save(orders);
//		return razorpayOrder.toString();
//	}
//	
//	
//
//	public void sendEmail(String toEmail, String name, double amount) {
//
//	    SimpleMailMessage mailMessage = new SimpleMailMessage();
//
//	    mailMessage.setTo(toEmail);
//	    mailMessage.setSubject("Payment Successful");
//
//	    mailMessage.setText(
//	            "Hi " + name + ",\n\n" +
//	            "Your payment has been successfully processed.\n\n" +
//	            "Amount Paid: ₹" + amount + "\n\n" +
//	            "Thank you for your order. Your order is now being processed.\n\n" +
//	            "Best Regards,\n" +
//	            "Your Company Team"
//	    );
//
//	    javaMailSender.send(mailMessage);
//	}
//	
//	
//	public void updateOrderStatus(String paymentId, String orderId, String status) {
//		Payment order = paymentRepo.findByOrderId(orderId);
//		order.setPaymentId(paymentId);
//		order.setStatus(status);
//		paymentRepo.save(order);
//		
//		if("SUCCESS".equalsIgnoreCase(order.getStatus())){
//			sendEmail(order.getEmail(),order.getCustomerName(),order.getAmount());
//		}
//	}
//}


//
//
//package com.ncm.payment.Service;
//
//import java.time.LocalDateTime;
//import java.util.UUID;
//
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.mail.SimpleMailMessage;
//import org.springframework.mail.javamail.JavaMailSender;
//import org.springframework.stereotype.Service;
//
//import com.ncm.payment.Entity.Payment;
//import com.ncm.payment.Repository.PaymentRepository;
//import com.razorpay.RazorpayException;
//
//@Service
//public class PaymentService {
//	@Autowired
//	private PaymentRepository paymentRepo;
//
//    @Autowired
//    private JavaMailSender javaMailSender;
//	
//	public String createOrder(Payment orders) throws RazorpayException {
//
//		String fakeOrderId = "order_" + UUID.randomUUID();
//
//		System.out.println("Mock Order Created: " + fakeOrderId);
//
//		orders.setOrderId(fakeOrderId);
//
//		
//		orders.setStatus("CREATED");
//
//		orders.setCreatedAt(LocalDateTime.now());
//		
//		paymentRepo.save(orders);
//
//		
//		return "Mock Order Created: " + fakeOrderId;
//
//		
//	}
//	
//	
//
//	public void sendEmail(String toEmail, String name, double amount) {
//
//	    SimpleMailMessage mailMessage = new SimpleMailMessage();
//
//	    mailMessage.setTo(toEmail);
//	    mailMessage.setSubject("Payment Successful");
//
//	    mailMessage.setText(
//	            "Hi " + name + ",\n\n" +
//	            "Your payment has been successfully processed.\n\n" +
//	            "Amount Paid: ₹" + amount + "\n\n" +
//	            "Thank you for your order. Your order is now being processed.\n\n" +
//	            "Best Regards,\n" +
//	            "Your Company Team"
//	    );
//
//	    javaMailSender.send(mailMessage);
//	}
//	
//	
//	public void updateOrderStatus(String paymentId, String orderId, String status) {
//
//		Payment order = paymentRepo.findByOrderId(orderId);
//
//		if(order == null){
//			throw new RuntimeException("Order not found");
//		}
//
//		order.setPaymentId(paymentId);
//
//		order.setStatus(status);
//
//		paymentRepo.save(order);
//		
//		if("SUCCESS".equalsIgnoreCase(order.getStatus())){
//			sendEmail(order.getEmail(),order.getCustomerName(),order.getAmount());
//		}
//	}
//}







package com.ncm.payment.Service;

import java.time.LocalDateTime;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.ncm.payment.Entity.Payment;
import com.ncm.payment.Repository.PaymentRepository;
import com.ncm.payment.feign.OrderClient;
import com.razorpay.RazorpayException;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private JavaMailSender javaMailSender;

    @Autowired
    private OrderClient orderClient;   

    public String createOrder(Payment payment) throws RazorpayException {

//        String fakeOrderId = "order_" + UUID.randomUUID();
    	
    	
        payment.setCreatedAt(LocalDateTime.now());

        if (payment.getPaymentId() == null) {
            payment.setPaymentId("PAY_" + System.currentTimeMillis());
        }

    	if (payment.getOrderId() == null) {
            throw new RuntimeException("OrderId is required");
        }
        payment.setStatus("CREATED");
        payment.setCreatedAt(LocalDateTime.now());

        paymentRepo.save(payment);

        return payment.getOrderId();
    }

    public void sendEmail(String toEmail, String name, double amount) {

        SimpleMailMessage mailMessage = new SimpleMailMessage();

        mailMessage.setTo(toEmail);
        mailMessage.setSubject("Payment Successful");

        mailMessage.setText(
                "Hi " + name + ",\n\n" +
                "Your payment has been successfully processed.\n\n" +
                "Amount Paid: ₹" + amount + "\n\n" +
                "Your order is now being processed.\n\n" +
                "Best Regards,\nAshuElectronics Team"
        );

        javaMailSender.send(mailMessage);
    }

    public void updateOrderStatus(String paymentId, String orderId, String status) {

        Payment payment = paymentRepo.findByOrderId(orderId);

        if (payment == null) {
            throw new RuntimeException("Payment not found for orderId: " + orderId);
        }

        payment.setPaymentId(paymentId);
        payment.setStatus(status);

        paymentRepo.save(payment);

        
        try {
            Long orderIdLong = Long.parseLong(orderId);  
            orderClient.updateOrderStatus(orderIdLong, status);
        } catch (Exception e) {
            System.out.println("Order update failed: " + e.getMessage());
        }

        
        if ("SUCCESS".equalsIgnoreCase(status)) {
            sendEmail(
                    payment.getEmail(),
                    payment.getCustomerName(),
                    payment.getAmount()
            );
        }
    }
}