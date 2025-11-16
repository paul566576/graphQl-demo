package com.demo.graphql.controller;

import com.demo.graphql.model.Product;
import com.demo.graphql.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;


@Controller
@RequiredArgsConstructor
public class ProductController {
	private final ProductRepository productRepository;


	@QueryMapping
	public Iterable<Product> products(){
		return this.productRepository.findAll();
	}

	@QueryMapping
	public Product productById(@Argument String id){
		return this.productRepository.findById(id).orElseThrow();
	}
}
