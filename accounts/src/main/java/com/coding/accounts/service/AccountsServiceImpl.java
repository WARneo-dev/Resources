package com.coding.accounts.service;

import com.coding.accounts.constants.AccountsConstants;
import com.coding.accounts.dto.AccountsDto;
import com.coding.accounts.dto.CustomerDto;
import com.coding.accounts.entity.Accounts;
import com.coding.accounts.entity.Customer;
import com.coding.accounts.exception.CustomerAlreadyExistsExceptions;
import com.coding.accounts.exception.ResourceNotFoundException;
import com.coding.accounts.mapper.AccountsMapper;
import com.coding.accounts.mapper.CustomerMapper;
import com.coding.accounts.repository.AccountsRepository;
import com.coding.accounts.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class AccountsServiceImpl implements IAccountsService {

    private final AccountsRepository accountsRepository;
    private final CustomerRepository customerRepository;


    /**
     * Create a new account in the system.
     *
     * @param customerDto a new {@link CustomerDto} object which contains the customer's details
     */
    @Override
    public void createAccount(CustomerDto customerDto) {
        // Map the customerDto to a customer object
        Customer customer = CustomerMapper.mapToCustomer(customerDto, new Customer());

        // Check if the customer already exists in the database
        Optional<Customer> optionalCustomer = customerRepository.findByMobileNumber(customer.getMobileNumber());

        // If the customer already exists, throw an exception
        if (optionalCustomer.isPresent()) {
            throw new CustomerAlreadyExistsExceptions("Customer already registered with given mobileNumber " + customer.getMobileNumber());
        }

        // Save the customer to the database
        Customer saveCustomer = customerRepository.save(customer);
        // Create a new account for the customer
        Accounts newAccount = createNewAccount(saveCustomer);
        // Save the new account to the database
        accountsRepository.save(newAccount);

    }

    /**
     * Create a new account and return the object.
     *
     * @param customer the customer who owns the new account
     * @return the new account object
     */
    private Accounts createNewAccount(Customer customer) {
        // Create the new account object
        Accounts newAccounts = new Accounts();

        // Set the customer Id
        newAccounts.setCustomerId(customer.getId());

        // Set the account type to savings
        newAccounts.setAccountType(AccountsConstants.SAVINGS);

        // Set the branch address to the default address
        newAccounts.setBranchAddress(AccountsConstants.ADDRESS);

        // Generate a random account number
        long randomAccNumber = 1000000000L + new Random().nextInt(900000000);

        // Set the account number
        newAccounts.setAccountNo(randomAccNumber);

        // Return the new account object
        return newAccounts;
    }

    /**
     * Retrieves the customer details based on the given mobile number and returns the populated customerDTO
     * object.
     *
     * @param mobileNumber the mobile number of the customer to find
     * @return a populated CustomerDto object which contains the account details
     */
    @Override
    public CustomerDto getAccountsDetails(String mobileNumber) {
        // Find the customer by mobile number
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber));

        // Find the account which belongs to the customer
        Accounts accounts = accountsRepository.findByCustomerId(customer.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Accounts", "customerId", customer.getId().toString()));

        // Map the customer and accounts to a customerDTO
        CustomerDto customerDto = CustomerMapper.mapToCustomerDto(customer, new CustomerDto());

        // Map the accounts to an accountsDTO
        AccountsDto accountsDto = AccountsMapper.mapToAccountsDto(accounts, new AccountsDto());

        // Set the accountsDTO to the customerDTO
        customerDto.setAccountsDto(accountsDto);

        // Return the populated customerDTO
        return customerDto;
    }

    @Override
    public boolean updateAccount(CustomerDto customerDto) {
        boolean isUpdated = false;
        AccountsDto accountsDto = customerDto.getAccountsDto();
        if (accountsDto != null) {
            Accounts accounts = accountsRepository.findById(accountsDto.getAccountNo())
                    .orElseThrow(() -> new ResourceNotFoundException("Accounts", "accountNo", accountsDto.getAccountNo().toString()));
            Accounts account = AccountsMapper.mapToAccounts(accountsDto, accounts);
            accountsRepository.save(account);

            Long customerId = account.getCustomerId(); // Get the customer ID from the account object

            Customer customer = customerRepository.findById(customerId)
                    .orElseThrow(() -> new ResourceNotFoundException("Customer", "id", customerId.toString()));

            Customer updatedCustomer = CustomerMapper.mapToCustomer(customerDto, customer);
            customerRepository.save(updatedCustomer);

            isUpdated = true;
        }
        return isUpdated;
    }

    /**
     * Deletes the account associated with the given mobile number.
     * <p>
     * This method first finds the customer associated with the given mobile number,
     * then deletes the account associated with that customer and finally deletes
     * the customer itself.
     * <p>
     * If the customer is not found, a ResourceNotFoundException is thrown.
     *
     * @param mobileNumber the mobile number of the customer to delete
     * @return true if the account was successfully deleted, false otherwise
     */
    @Override
    public boolean deleteAccount(String mobileNumber) {
        // Find the customer associated with the given mobile number
        Customer customer = customerRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Customer", "mobileNumber", mobileNumber));

        // Delete the account associated with the customer
        accountsRepository.deleteByCustomerId(customer.getId());

        // Delete the customer itself
        customerRepository.deleteById(customer.getId());

        return true;
    }
}
