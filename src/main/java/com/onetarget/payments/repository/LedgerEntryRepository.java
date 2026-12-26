package com.onetarget.payments.repository;

import com.onetarget.payments.model.LedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LedgerEntryRepository extends JpaRepository<LedgerEntry, Long> {
    List<LedgerEntry> getAllLedgerEntries();

    Optional<LedgerEntry> getLedgerEntriesByPaymentId(UUID paymentId);

    Optional<LedgerEntry> getLedgerEntriesByAccountId(UUID accountId);

    BigDecimal getBalanceByAccountId(UUID accountId);
}
