package com.demo.graphql.service;

import com.demo.graphql.dto.CreateOrderInput;
import com.demo.graphql.dto.OrderLineInput;
import com.demo.graphql.dto.UpdateOrderInput;
import com.demo.graphql.model.Order;
import com.demo.graphql.model.OrderLine;
import com.demo.graphql.model.Product;
import com.demo.graphql.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class OrderService {

	private final OrderRepository orderRepository;
	private final CustomerRepository customerRepository;
	private final SalespersonRepository salespersonRepository;
	private final ProductRepository productRepository;
	private final OrderLineRepository orderLineRepository;

	@Transactional
	public Order createOrder(CreateOrderInput input) {

		Order order = new Order();
		order.setId(input.getOrderId());

		order.setCustomer(customerRepository.findById(input.getCustomerId())
				.orElseThrow(() -> new RuntimeException("Customer not found")));

		order.setSalesPerson(salespersonRepository.findById(input.getSalespersonId())
				.orElseThrow(() -> new RuntimeException("Salesperson not found")));

		orderRepository.save(order);

		for (OrderLineInput li : input.getOrderLines()) {

			Product product = productRepository.findById(li.getProductId())
					.orElseThrow(() -> new RuntimeException("Product not found"));

			OrderLine line = new OrderLine();
			line.setOrder(order);
			line.setProduct(product);
			line.setQuantity(li.getQuantity());

			orderLineRepository.save(line);
			order.getOrderLines().add(line);
		}

		return order;
	}

	@Transactional
	public Order updateOrder(UpdateOrderInput input) {

		Order order = orderRepository.findById(input.getOrderId())
				.orElseThrow(() -> new RuntimeException("Order not found"));

		if (input.getCustomerId() != null)
			order.setCustomer(customerRepository.findById(input.getCustomerId()).orElseThrow());

		if (input.getSalespersonId() != null)
			order.setSalesPerson(salespersonRepository.findById(input.getSalespersonId()).orElseThrow());

		orderLineRepository.deleteAll(order.getOrderLines());
		order.getOrderLines().clear();

		for (OrderLineInput li : input.getOrderLines()) {

			Product product = productRepository.findById(li.getProductId())
					.orElseThrow(() -> new RuntimeException("Product not found"));

			OrderLine line = new OrderLine();
			line.setOrder(order);
			line.setProduct(product);
			line.setQuantity(li.getQuantity());

			orderLineRepository.save(line);
			order.getOrderLines().add(line);
		}

		return order;
	}

	@Transactional
	public boolean deleteOrder(String orderId) {

		Order order = orderRepository.findById(orderId)
				.orElseThrow(() -> new RuntimeException("Order not found"));

		orderLineRepository.deleteAll(order.getOrderLines());
		orderRepository.delete(order);

		return true;
	}
}

