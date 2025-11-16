package com.demo.graphql.repository;

import com.demo.graphql.model.OrderLine;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderLineRepository extends JpaRepository<OrderLine, Long>
{
}
