package com.demo.graphql.dto;


import com.demo.graphql.model.Customer;
import lombok.Data;


@Data
public class CreateCustomer
{
	private String firstName;
	private String lastName;
	private String email;
	private String phoneNumber;
	private String address;
	private String city;
	private String state;
	private String zipCode;

	public Customer getCustomerEntity() {
		Customer customer = new Customer();
		customer.setFirstName(firstName);
		customer.setLastName(lastName);
		customer.setEmail(email);
		customer.setPhoneNumber(phoneNumber);
		customer.setAddress(address);
		customer.setCity(city);
		customer.setState(state);
		customer.setZipCode(zipCode);
		return customer;
	}
}
