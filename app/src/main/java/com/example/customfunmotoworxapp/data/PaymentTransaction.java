package com.example.customfunmotoworxapp.data;

public class PaymentTransaction {
    private long id;
    private long profileId;
    private long projectId;
    private long invoiceId;
    private double amount;
    private String paymentMethod; // Credit Card, Google Pay, Bank Account
    private String transactionDate;
    private String status; // SUCCESS, PENDING
    private String referenceNumber;

    public PaymentTransaction() {
        this.status = "SUCCESS";
    }

    public PaymentTransaction(long id, long profileId, long projectId, long invoiceId,
                              double amount, String paymentMethod, String transactionDate,
                              String status, String referenceNumber) {
        this.id = id;
        this.profileId = profileId;
        this.projectId = projectId;
        this.invoiceId = invoiceId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.transactionDate = transactionDate;
        this.status = status;
        this.referenceNumber = referenceNumber;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getProfileId() { return profileId; }
    public void setProfileId(long profileId) { this.profileId = profileId; }

    public long getProjectId() { return projectId; }
    public void setProjectId(long projectId) { this.projectId = projectId; }

    public long getInvoiceId() { return invoiceId; }
    public void setInvoiceId(long invoiceId) { this.invoiceId = invoiceId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getTransactionDate() { return transactionDate; }
    public void setTransactionDate(String transactionDate) { this.transactionDate = transactionDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReferenceNumber() { return referenceNumber; }
    public void setReferenceNumber(String referenceNumber) { this.referenceNumber = referenceNumber; }
}