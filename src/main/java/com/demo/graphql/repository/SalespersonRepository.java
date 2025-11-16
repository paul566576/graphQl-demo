package com.demo.graphql.repository;

import com.demo.graphql.model.Salesperson;
import org.springframework.data.jpa.repository.JpaRepository;


public interface SalespersonRepository extends JpaRepository<Salesperson, Long>
{
	Salesperson findSalespersonByEmail(String email);

}
