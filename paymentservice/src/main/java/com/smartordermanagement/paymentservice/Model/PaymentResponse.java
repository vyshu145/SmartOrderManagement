package com.smartordermanagement.paymentservice.Model;

public class PaymentResponse {
    private Long id;
    private Long orderId;
    private String paymentMode;
    private double amount;
    private String status;


    public PaymentResponse() {}

    public PaymentResponse(Long id, Long orderId, String paymentMode, double amount, String status) {
        this.id = id;
        this.orderId = orderId;
        this.paymentMode = paymentMode;
        this.amount = amount;
        this.status = status;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }



}
