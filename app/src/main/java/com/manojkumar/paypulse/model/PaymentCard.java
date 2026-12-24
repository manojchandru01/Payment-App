/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.model;

import java.io.Serializable;

public class PaymentCard implements Serializable {
    private String id;
    private String cardHolder;
    private String maskedNumber;
    private String expiryDate;
    private String cardType; // Visa, Mastercard, Amex
    private int gradientResId;
    private boolean isDefault;

    public PaymentCard(String id, String cardHolder, String maskedNumber, String expiryDate, String cardType, int gradientResId, boolean isDefault) {
        this.id = id;
        this.cardHolder = cardHolder;
        this.maskedNumber = maskedNumber;
        this.expiryDate = expiryDate;
        this.cardType = cardType;
        this.gradientResId = gradientResId;
        this.isDefault = isDefault;
    }

    public String getId() { return id; }
    public String getCardHolder() { return cardHolder; }
    public String getMaskedNumber() { return maskedNumber; }
    public String getExpiryDate() { return expiryDate; }
    public String getCardType() { return cardType; }
    public int getGradientResId() { return gradientResId; }
    public boolean isDefault() { return isDefault; }
}
