/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.model.Contact;
import com.manojkumar.paypulse.model.PaymentCard;
import com.manojkumar.paypulse.model.Transaction;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PaymentRepository {

    private static final String PREF_NAME = "paypulse_prefs";
    private static final String KEY_BALANCE = "wallet_balance";
    private static PaymentRepository instance;

    private Context context;
    private SharedPreferences prefs;
    private List<Transaction> transactions;
    private List<Contact> contacts;
    private List<PaymentCard> cards;

    private PaymentRepository(Context context) {
        this.context = context.getApplicationContext();
        this.prefs = this.context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        initMockData();
    }

    public static synchronized PaymentRepository getInstance(Context context) {
        if (instance == null) {
            instance = new PaymentRepository(context);
        }
        return instance;
    }

    private void initMockData() {
        if (!prefs.contains(KEY_BALANCE)) {
            prefs.edit().putFloat(KEY_BALANCE, 3428.50f).apply();
        }

        // Mock Contacts
        contacts = new ArrayList<>();
        contacts.add(new Contact("1", "Sophia Chen", "@sophia_c", "S", "#6366F1"));
        contacts.add(new Contact("2", "Alex Rivera", "@alex_r", "A", "#10B981"));
        contacts.add(new Contact("3", "Marcus Vance", "@marcus_v", "M", "#F59E0B"));
        contacts.add(new Contact("4", "Elena Rostova", "@elena_r", "E", "#EC4899"));
        contacts.add(new Contact("5", "David Kim", "@david_k", "D", "#8B5CF6"));

        // Mock Cards
        cards = new ArrayList<>();
        cards.add(new PaymentCard("1", "Manoj Kumar", "•••• •••• •••• 8842", "09/28", "PayPulse Premium", R.drawable.bg_gradient_card, true));
        cards.add(new PaymentCard("2", "Manoj Kumar", "•••• •••• •••• 4109", "11/26", "Visa Sapphire", R.drawable.bg_gradient_card_2, false));
        cards.add(new PaymentCard("3", "Manoj Kumar", "•••• •••• •••• 1290", "04/27", "Emerald Bank Card", R.drawable.bg_gradient_card_3, false));

        // Mock Transactions
        transactions = new ArrayList<>();
        transactions.add(new Transaction("TXN9021", "Apple Store", "Shopping", 149.99, Transaction.Type.SENT, "Today, 02:45 PM", "@apple_inc", "PayPulse Card", "Completed"));
        transactions.add(new Transaction("TXN9020", "Sophia Chen", "Transfer", 250.00, Transaction.Type.RECEIVED, "Today, 11:15 AM", "@sophia_c", "Wallet Balance", "Completed"));
        transactions.add(new Transaction("TXN9019", "Uber Eats", "Food & Dining", 34.50, Transaction.Type.SENT, "Yesterday, 08:30 PM", "@ubereats", "Wallet Balance", "Completed"));
        transactions.add(new Transaction("TXN9018", "Freelance Payment", "Income", 850.00, Transaction.Type.RECEIVED, "Aug 08, 2026", "@client_tech", "Bank Deposit", "Completed"));
        transactions.add(new Transaction("TXN9017", "Netflix Subscription", "Entertainment", 19.99, Transaction.Type.SENT, "Aug 05, 2026", "@netflix", "PayPulse Card", "Completed"));
    }

    public double getWalletBalance() {
        return prefs.getFloat(KEY_BALANCE, 3428.50f);
    }

    public synchronized Transaction processPayment(String recipientName, String handle, double amount, String paymentMethod, String category) {
        float currentBalance = prefs.getFloat(KEY_BALANCE, 3428.50f);
        float updatedBalance = currentBalance - (float) amount;
        prefs.edit().putFloat(KEY_BALANCE, updatedBalance).apply();

        String txnId = "TXN" + (int)(Math.random() * 90000 + 10000);
        String timestamp = new SimpleDateFormat("MMM dd, yyyy - hh:mm a", Locale.getDefault()).format(new Date());

        Transaction newTxn = new Transaction(
                txnId,
                recipientName,
                category != null ? category : "Transfer",
                amount,
                Transaction.Type.SENT,
                timestamp,
                handle,
                paymentMethod,
                "Completed"
        );

        transactions.add(0, newTxn);
        return newTxn;
    }

    public synchronized void addFunds(double amount) {
        float currentBalance = prefs.getFloat(KEY_BALANCE, 3428.50f);
        float updatedBalance = currentBalance + (float) amount;
        prefs.edit().putFloat(KEY_BALANCE, updatedBalance).apply();

        String txnId = "TXN" + (int)(Math.random() * 90000 + 10000);
        String timestamp = new SimpleDateFormat("MMM dd, yyyy - hh:mm a", Locale.getDefault()).format(new Date());

        Transaction newTxn = new Transaction(
                txnId,
                "Wallet Add Funds",
                "Deposit",
                amount,
                Transaction.Type.RECEIVED,
                timestamp,
                "@self",
                "Linked Bank Account",
                "Completed"
        );

        transactions.add(0, newTxn);
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public List<Contact> getContacts() {
        return new ArrayList<>(contacts);
    }

    public List<PaymentCard> getCards() {
        return new ArrayList<>(cards);
    }

    public void addCard(PaymentCard card) {
        cards.add(card);
    }
}
