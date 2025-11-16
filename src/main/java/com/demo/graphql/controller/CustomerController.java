package com.demo.graphql.controller;

import com.demo.graphql.dto.CreateCustomer;
import com.demo.graphql.model.Customer;
import com.demo.graphql.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;


@Controller
@RequiredArgsConstructor
public class CustomerController
{
	private final CustomerRepository customerRepository;

	@QueryMapping
	public Iterable<Customer> customers()
	{
		return customerRepository.findAll();
	}

	@QueryMapping
	public Customer customerById(@Argument Long id)
	{
		return customerRepository.findById(id).orElseThrow();
	}

	@QueryMapping
	public Customer customerByEmail(@Argument String email)
	{
		return customerRepository.findCustomerByEmail(email);
	}

	@MutationMapping
	public Customer addCustomer(@Argument(name = "input") @NotNull CreateCustomer customer) {
		return customerRepository.save(customer.getCustomerEntity());
	}
}
