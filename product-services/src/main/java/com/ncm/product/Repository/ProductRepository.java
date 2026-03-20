package com.ncm.product.Repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.ncm.product.Entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {

}
