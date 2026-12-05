package com.example.TestingUnit.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.TestingUnit.Entity.Product;
import com.example.TestingUnit.Repository.ProductRepository;

import lombok.NoArgsConstructor;

@Service
@NoArgsConstructor
public class ProductService {
	
	ProductRepository pr;
     
	public ProductService(ProductRepository pr) {
		this.pr=pr;
	}
	
	public Product saveProduct(Product product) {
	 if(product == null) {
		 throw new IllegalArgumentException();
	 }
	 
	 return pr.save(product);
	}
	
	public Product findProduct(String product) {
		 if(product == null) {
			 throw new IllegalArgumentException();
		 }
		  return pr.findByName(product)
				 .orElseThrow(()->new RuntimeException());
		
}
	
	public List<Product> saveAllProduct(List<Product> product) {
	 if(product == null) {
		 throw new IllegalArgumentException();
	 }
	 
	 return pr.saveAll(product);
	}
	
	public int calculateDiscount(int price,int discount) {
		return price-(price/100)*10;
	}
}
