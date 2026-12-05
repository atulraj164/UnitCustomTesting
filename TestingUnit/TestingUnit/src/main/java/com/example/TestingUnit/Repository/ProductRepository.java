package com.example.TestingUnit.Repository;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.TestingUnit.Entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer>{
  public Optional<Product> findByName(String name);
}
