package com.onetarget.payments.model;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.OffsetDateTime;
import java.util.UUID;

    @Entity
    @Table(name = "account")
    public class Account {
        @Id
        @GeneratedValue(strategy = GenerationType.UUID)
        @Column(name = "id", nullable = false, updatable = false)
        private UUID id;

        @Column(name = "owner_id", nullable = false)
        private UUID ownerId;

        @Enumerated(EnumType.STRING)
        @Column(name = "owner_type", nullable = false, length = 20)
        private OwnerType ownerType;

        @Column(name = "currency", nullable = false, length = 3)
        private String currency;

        @CreationTimestamp
        @Column(name = "created_at", nullable = false, updatable = false)
        private OffsetDateTime createdAt;


    public Account(){}

    public Account(OffsetDateTime createdAt, String currency, OwnerType ownerType, UUID ownerId, UUID id) {
        this.createdAt = createdAt;
        this.currency = currency;
        this.ownerType = ownerType;
        this.ownerId = ownerId;
        this.id = id;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(UUID ownerId) {
        this.ownerId = ownerId;
    }

    public OwnerType getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(OwnerType ownerType) {
        this.ownerType = ownerType;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(OffsetDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", ownerId=" + ownerId +
                ", ownerType='" + ownerType + '\'' +
                ", currency='" + currency + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
