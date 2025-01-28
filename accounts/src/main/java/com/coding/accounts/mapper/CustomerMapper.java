package com.coding.accounts.mapper;

import com.coding.accounts.dto.CustomerDto;
import com.coding.accounts.entity.Customer;

public class CustomerMapper {

    /**
     * Maps a {@link Customer} object to a {@link CustomerDto} object.
     *
     * @param customer the {@link Customer} object to be mapped
     * @param customerDto the {@link CustomerDto} object to be populated
     * @return the populated {@link CustomerDto} object
     */
    public static CustomerDto mapToCustomerDto(Customer customer, CustomerDto customerDto) {
        // Set the name
        customerDto.setName(customer.getName());

        // Set the email
        customerDto.setEmail(customer.getEmail());

        // Set the mobile number
        customerDto.setMobileNumber(customer.getMobileNumber());

        // Return the populated CustomerDto object
        return customerDto;
    }

    /**
     * Maps a {@link CustomerDto} object to a {@link Customer} object.
     *
     * @param customerDto the {@link CustomerDto} object to be mapped
     * @param customer    the {@link Customer} object to be populated
     * @return the populated {@link Customer} object
     */
    public static Customer mapToCustomer(CustomerDto customerDto, Customer customer) {
        // Set the name from CustomerDto to Customer
        customer.setName(customerDto.getName());

        // Set the email from CustomerDto to Customer
        customer.setEmail(customerDto.getEmail());

        // Set the mobile number from CustomerDto to Customer
        customer.setMobileNumber(customerDto.getMobileNumber());

        // Return the populated Customer object
        return customer;
    }

}
