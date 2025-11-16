package com.demo.graphql.dto;

import lombok.Data;

import java.util.List;


@Data
public class CreateOrderInput {

	private String orderId;
	private Long customerId;
	private Long salespersonId;

	private List<OrderLineInput> orderLines;
}
