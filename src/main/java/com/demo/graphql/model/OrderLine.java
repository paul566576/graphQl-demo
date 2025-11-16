package com.demo.graphql.model;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Table(name = "ORDER_LINES")
@Data
public class OrderLine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ORDER_LINE_ID")
	private Long id;

	@ManyToOne
	@JoinColumn(name = "ORDER_ID", nullable = false, updatable = false)
	private Order order;

	@ManyToOne
	@JoinColumn(name = "PRODUCT_ID", nullable = false, updatable = false)
	private Product product;

	@Column(name = "QUANTITY")
	private Integer quantity;
}

