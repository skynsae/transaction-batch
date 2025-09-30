package com.example.batch.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
public class Transaction {

    @Id
    private String id = UUID.randomUUID().toString();

    private String accountNumber;
    private BigDecimal trxAmount;
    private String description;
    private String trxDate;
    private String trxTime;
    private String customerId;

    @Version
    private Long version;

    public Transaction() {}

    // Getters and setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public BigDecimal getTrxAmount() { return trxAmount; }
    public void setTrxAmount(BigDecimal trxAmount) { this.trxAmount = trxAmount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTrxDate() { return trxDate; }
    public void setTrxDate(String trxDate) { this.trxDate = trxDate; }

    public String getTrxTime() { return trxTime; }
    public void setTrxTime(String trxTime) { this.trxTime = trxTime; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
