package com.onetarget.payments.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.sql.Date;

public class MerchantDto {

    @NotBlank(message = "name is required")
    @Size(max = 100)
    private String name;

    @NotBlank(message = "webhookUrl is required")
    @Size(max = 1024)
    private String webhookUrl;

    @Column(nullable = false, length = 255)
    private String apiKeyHash;
}
