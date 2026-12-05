package com.example.TestingUnit.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.TestingUnit.Entity.Product;
import com.example.TestingUnit.Service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {
	
	ProductService ps;
	
	public ProductController(ProductService ps) {
		this.ps=ps;
	}
	
	
	@GetMapping("/getProductByName")
	public Product getProductByName(String s) {
		return ps.findProduct(s);
	}
	
	@PostMapping("/saveProductByName")
	public Product saveProductByName( Product p) {
		return ps.saveProduct(p);
	}

}
