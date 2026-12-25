package com.pluralsight.northwindtradersspringboot.repository;

import com.pluralsight.northwindtradersspringboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

}