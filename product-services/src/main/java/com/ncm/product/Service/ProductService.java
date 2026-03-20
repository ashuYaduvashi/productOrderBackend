package com.ncm.product.Service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ncm.product.Entity.Product;
import com.ncm.product.Repository.ProductRepository;



@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public Product saveProduct(Product product){
        return repository.save(product);
    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public Product getProductById(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deleteProduct(Long id){
        repository.deleteById(id);
    }
}
