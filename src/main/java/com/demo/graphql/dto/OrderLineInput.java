package com.demo.graphql.dto;

import lombok.Data;


@Data
public class OrderLineInput {
	private String productId;
	private Integer quantity;
}
