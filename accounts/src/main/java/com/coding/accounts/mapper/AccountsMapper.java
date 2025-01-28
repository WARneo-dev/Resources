package com.coding.accounts.mapper;

import com.coding.accounts.dto.AccountsDto;
import com.coding.accounts.entity.Accounts;

public class AccountsMapper {

    /**
     * Maps an {@link Accounts} object to an {@link AccountsDto} object.
     *
     * @param accounts   the {@link Accounts} object to be mapped
     * @param accountsDto the {@link AccountsDto} object to be populated
     * @return the populated {@link AccountsDto} object
     */
    public static AccountsDto mapToAccountsDto(Accounts accounts, AccountsDto accountsDto) {

        // Set the account number
        accountsDto.setAccountNo(accounts.getAccountNo());

        // Set the account type
        accountsDto.setAccountType(accounts.getAccountType());

        // Set the branch address
        accountsDto.setBranchAddress(accounts.getBranchAddress());

        // Return the populated AccountsDto object
        return accountsDto;
    }

    /**
     * Maps an {@link AccountsDto} object to an {@link Accounts} object.
     *
     * @param accountsDto the {@link AccountsDto} object to be mapped
     * @param accounts    the {@link Accounts} object to be populated
     * @return the populated {@link Accounts} object
     */
    public static Accounts mapToAccounts(AccountsDto accountsDto, Accounts accounts) {

        // Set the account number
        accounts.setAccountNo(accountsDto.getAccountNo());

        // Set the account type
        accounts.setAccountType(accountsDto.getAccountType());

        // Set the branch address
        accounts.setBranchAddress(accountsDto.getBranchAddress());

        // Return the populated Accounts object
        return accounts;
    }

}
