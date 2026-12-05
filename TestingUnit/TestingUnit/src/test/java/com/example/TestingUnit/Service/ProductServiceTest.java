package com.example.TestingUnit.Service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProductServiceTest {
	
	ProductService ps=new ProductService();

	@Test
	public void productTest() {
		int price=900;
		int discount=10;
		int k=ps.calculateDiscount(price, discount);
		
		assertEquals(810, k);
		
	}
}
