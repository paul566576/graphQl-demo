package com.demo.graphql.repository;

import com.demo.graphql.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;


public interface OrderRepository extends JpaRepository<Order, String>
{
}
