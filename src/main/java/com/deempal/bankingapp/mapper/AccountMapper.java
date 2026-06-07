package com.deempal.bankingapp.mapper;

import com.deempal.bankingapp.dto.AccountDto;
import com.deempal.bankingapp.entity.Account;

public class AccountMapper {

    public static Account mapToAccount(AccountDto accountDto) {
        // Implementation for mapping Account to AccountDto
        Account account = new Account(
                accountDto.getId(),
                accountDto.getAccountHolderName(),
                accountDto.getBalance()
        );
        return account;
    }
    public static AccountDto mapToAccountDto(Account account) {
        // Implementation for mapping AccountDto to Account
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }
}
