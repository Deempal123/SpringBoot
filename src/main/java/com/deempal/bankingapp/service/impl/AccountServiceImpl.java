package com.deempal.bankingapp.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import com.deempal.bankingapp.dto.AccountDto;
import com.deempal.bankingapp.entity.Account;
import com.deempal.bankingapp.mapper.AccountMapper;
import com.deempal.bankingapp.repository.AccountRepository;
import com.deempal.bankingapp.service.AccountService;

@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }



    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        // Implementation for creating an account
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }



    @Override
    public AccountDto getAccountById(Long id) {

        Account account = accountRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Account does not Exist"));
        return AccountMapper.mapToAccountDto(account);
    }



    @Override
    public AccountDto deposit(Long id, Double amount) {
        
        Account account = accountRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Account does not Exist"));
            
        account.setBalance(account.getBalance() + amount);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }



    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account = accountRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Account does not Exist"));

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds");
        }

        account.setBalance(account.getBalance() - amount);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }



    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();
        return accounts.stream().map(AccountMapper::mapToAccountDto).collect(java.util.stream.Collectors.toList());
    }



    @Override
    public void deleteAccount(Long id) {
        Account account = accountRepository
            .findById(id)
            .orElseThrow(() -> new RuntimeException("Account does not Exist"));
        accountRepository.deleteById(id);
    }
}
