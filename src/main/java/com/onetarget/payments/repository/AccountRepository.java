package com.onetarget.payments.repository;

import com.onetarget.payments.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AccountRepository extends JpaRepository<Account, Long> {
    List<Account> getAllAccounts();

    Account getAccountById(UUID id);

    Account getAccountByOwnerId(UUID ownerId);

    void deleteById(UUID id);
}
