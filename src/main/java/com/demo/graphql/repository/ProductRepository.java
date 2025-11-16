package com.demo.graphql.repository;

import com.demo.graphql.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ProductRepository extends JpaRepository<Product, String>
{
}
