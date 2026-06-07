package com.deempal.bankingapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.deempal.bankingapp.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {


}
