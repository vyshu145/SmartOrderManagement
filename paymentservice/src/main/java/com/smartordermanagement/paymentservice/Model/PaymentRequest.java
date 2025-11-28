package com.smartordermanagement.paymentservice.Model;

public class PaymentRequest {
    private Long orderId;
    private String paymentMode;

    // constructors
    public PaymentRequest() {}
    public PaymentRequest(Long orderId, String paymentMode) {
        this.orderId = orderId;
        this.paymentMode = paymentMode;
    }

    // getters & setters
    public Long getOrderId() { return orderId; }
    public void setOrderId(Long orderId) { this.orderId = orderId; }

    public String getPaymentMode() { return paymentMode; }
    public void setPaymentMode(String paymentMode) { this.paymentMode = paymentMode; }
}
