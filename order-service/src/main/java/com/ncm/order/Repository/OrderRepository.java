package com.ncm.order.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ncm.order.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
