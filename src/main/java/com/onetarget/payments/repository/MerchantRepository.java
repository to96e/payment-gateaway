package com.onetarget.payments.repository;

import com.onetarget.payments.model.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MerchantRepository extends JpaRepository<Merchant, Long> {
    List<Merchant> getAllMerchants();

    Merchant getMerchantById(UUID id);

    Merchant getMerchantByName(String name);

    void deleteById(UUID id);
}
