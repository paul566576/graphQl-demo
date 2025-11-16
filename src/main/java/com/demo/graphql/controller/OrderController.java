package com.demo.graphql.controller;

import com.demo.graphql.dto.CreateOrderInput;
import com.demo.graphql.dto.UpdateOrderInput;
import com.demo.graphql.model.Order;
import com.demo.graphql.repository.OrderRepository;
import com.demo.graphql.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;


@Controller
@RequiredArgsConstructor
public class OrderController {

	private final OrderRepository orderRepository;
	private final OrderService orderService;

	@QueryMapping
	public Iterable<Order> orders() {
		return orderRepository.findAll();
	}

	@QueryMapping
	public Order orderById(@Argument String id) {
		return orderRepository.findById(id).orElseThrow();
	}

	@MutationMapping
	public Order createOrder(@Argument CreateOrderInput input) {
		return orderService.createOrder(input);
	}

	@MutationMapping
	public Order updateOrder(@Argument UpdateOrderInput input) {
		return orderService.updateOrder(input);
	}

	@MutationMapping
	public Boolean deleteOrder(@Argument String id) {
		return orderService.deleteOrder(id);
	}
}

