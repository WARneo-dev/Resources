package com.coding.accounts.service;

import com.coding.accounts.dto.CustomerDto;

public interface IAccountsService {

    /**
     * Create a new account in the system.
     *
     * @param customerDto a new {@link CustomerDto} object which contains the customer's details
     */
    void createAccount(CustomerDto customerDto);

    /**
     * Gets the account details of a customer from the system.
     *
     * @param mobileNumber the mobile number of the customer to find
     * @return a {@link CustomerDto} object containing the customer's details
     */
    CustomerDto getAccountsDetails(String mobileNumber);

    boolean updateAccount(CustomerDto customerDto);

    boolean deleteAccount(String mobileNumber);
}
