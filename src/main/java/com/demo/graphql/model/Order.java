package com.demo.graphql.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "ORDERS")
@Data
public class Order {

	@Id
	@Column(name = "ORDER_ID")
	private String id;

	@ManyToOne
	@JoinColumn(name = "CUSTOMER_ID", nullable = false, updatable = false)
	private Customer customer;

	@ManyToOne
	@JoinColumn(name = "SALESPERSON_ID", nullable = false, updatable = false)
	private Salesperson salesPerson;

	@OneToMany(mappedBy = "order")
	private List<OrderLine> orderLines = new ArrayList<>();
}

