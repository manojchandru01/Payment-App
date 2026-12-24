/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.model;

import java.io.Serializable;

public class Transaction implements Serializable {

    public enum Type {
        SENT, RECEIVED
    }

    private String id;
    private String title;
    private String category;
    private double amount;
    private Type type;
    private String timestamp;
    private String recipientHandle;
    private String paymentMethod;
    private String status;

    public Transaction(String id, String title, String category, double amount, Type type, String timestamp, String recipientHandle, String paymentMethod, String status) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.amount = amount;
        this.type = type;
        this.timestamp = timestamp;
        this.recipientHandle = recipientHandle;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public Type getType() { return type; }
    public String getTimestamp() { return timestamp; }
    public String getRecipientHandle() { return recipientHandle; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getStatus() { return status; }
}
