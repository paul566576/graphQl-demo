package com.demo.graphql.repository;

import com.demo.graphql.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;


public interface CustomerRepository extends JpaRepository<Customer, Long>
{
	 Customer findCustomerByEmail(String email);
}
