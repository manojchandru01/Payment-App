/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.ui.send;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.data.PaymentRepository;
import com.manojkumar.paypulse.model.Transaction;
import com.manojkumar.paypulse.ui.dialogs.PaymentSuccessDialog;
import com.manojkumar.paypulse.ui.dialogs.PinPadDialog;

import java.util.Locale;

public class SendMoneyActivity extends AppCompatActivity {

    private EditText etRecipient, etAmount, etNote;
    private RadioGroup rgPaymentMethod;
    private RadioButton rbWallet, rbCard;
    private MaterialButton btnProceed;
    private ImageView btnBack;
    private PaymentRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_money);

        repository = PaymentRepository.getInstance(this);

        btnBack = findViewById(R.id.btnBack);
        etRecipient = findViewById(R.id.etRecipient);
        etAmount = findViewById(R.id.etAmount);
        etNote = findViewById(R.id.etNote);
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod);
        rbWallet = findViewById(R.id.rbWallet);
        rbCard = findViewById(R.id.rbCard);
        btnProceed = findViewById(R.id.btnProceed);

        // Pre-fill recipient if passed via Intent extra
        String targetName = getIntent().getStringExtra("recipient_name");
        String targetHandle = getIntent().getStringExtra("recipient_handle");
        if (!TextUtils.isEmpty(targetName)) {
            etRecipient.setText(String.format("%s (%s)", targetName, targetHandle));
        }

        rbWallet.setText(String.format(Locale.US, "Wallet Balance (Available: $%.2f)", repository.getWalletBalance()));

        btnBack.setOnClickListener(v -> finish());

        // Quick Amount Chips
        findViewById(R.id.chip10).setOnClickListener(v -> addQuickAmount(10));
        findViewById(R.id.chip25).setOnClickListener(v -> addQuickAmount(25));
        findViewById(R.id.chip50).setOnClickListener(v -> addQuickAmount(50));
        findViewById(R.id.chip100).setOnClickListener(v -> addQuickAmount(100));

        btnProceed.setOnClickListener(v -> validateAndPromptPin());
    }

    private void addQuickAmount(double value) {
        String currentStr = etAmount.getText().toString().trim();
        double current = 0.0;
        try {
            if (!currentStr.isEmpty()) current = Double.parseDouble(currentStr);
        } catch (NumberFormatException ignored) {}
        etAmount.setText(String.format(Locale.US, "%.2f", current + value));
    }

    private void validateAndPromptPin() {
        String recipient = etRecipient.getText().toString().trim();
        String amountStr = etAmount.getText().toString().trim();

        if (TextUtils.isEmpty(recipient)) {
            etRecipient.setError("Please enter a recipient");
            return;
        }

        if (TextUtils.isEmpty(amountStr)) {
            etAmount.setError("Please enter an amount");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amountStr);
        } catch (NumberFormatException e) {
            etAmount.setError("Invalid amount format");
            return;
        }

        if (amount <= 0) {
            etAmount.setError("Amount must be greater than $0");
            return;
        }

        String paymentMethod = rbWallet.isChecked() ? "Wallet Balance" : "PayPulse Card";

        if (rbWallet.isChecked() && amount > repository.getWalletBalance()) {
            Toast.makeText(this, "Insufficient wallet balance!", Toast.LENGTH_SHORT).show();
            return;
        }

        // Show Security PIN Dialog
        PinPadDialog pinDialog = new PinPadDialog(this, amount, () -> {
            // Execute Transfer
            String handle = recipient.contains("@") ? recipient : "@" + recipient.toLowerCase().replaceAll("\\s+", "");
            Transaction txn = repository.processPayment(recipient, handle, amount, paymentMethod, "Transfer");

            // Show Success Receipt Dialog
            PaymentSuccessDialog successDialog = new PaymentSuccessDialog(SendMoneyActivity.this, txn, this::finish);
            successDialog.show();
        });
        pinDialog.show();
    }
}
