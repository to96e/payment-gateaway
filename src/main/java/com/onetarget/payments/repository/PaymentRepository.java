package com.onetarget.payments.repository;

import com.onetarget.payments.model.Payment;
import org.hibernate.query.spi.Limit;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> getAllPayments();

    Payment getPaymentById(UUID id);

    Optional<Payment> getPaymentsByMerchantId(UUID merchantId);

    Optional<Payment> getPaymentsBySourceAccountId(UUID sourceAccountId);

    Optional<Payment> getPaymentsByTargetAccountId(UUID targetAccountId);
    Payment getPaymentByMerchantIdAndIdempotencyKeyId(UUID merchantId, Long idempotencyKeyId);

    void deleteById(UUID id);
}
