package com.demo.graphql.model;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "PRODUCTS")
@Data
public class Product {

	@Id
	@Column(name = "PRODUCT_ID")
	private String id;

	@Column(name = "NAME")
	private String name;

	@Column(name = "SIZE")
	private Integer size;

	@Column(name = "VARIETY")
	private String variety;

	@Column(name = "PRICE")
	private BigDecimal price;

	@Column(name = "STATUS")
	private String status;

	@OneToMany(mappedBy = "product")
	private List<OrderLine> orderLines = new ArrayList<>();
}

