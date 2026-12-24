/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.ui.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.model.Transaction;

import java.util.Locale;

public class PaymentSuccessDialog extends Dialog {

    public interface OnDoneListener {
        void onDone();
    }

    private Transaction transaction;
    private OnDoneListener listener;

    public PaymentSuccessDialog(@NonNull Context context, Transaction transaction, OnDoneListener listener) {
        super(context);
        this.transaction = transaction;
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_payment_success);
        setCancelable(false);

        if (getWindow() != null) {
            getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        TextView tvAmount = findViewById(R.id.tvSuccessAmount);
        TextView tvSubtitle = findViewById(R.id.tvSuccessSubtitle);
        TextView tvTxnId = findViewById(R.id.tvReceiptTxnId);
        TextView tvMethod = findViewById(R.id.tvReceiptMethod);
        TextView tvTime = findViewById(R.id.tvReceiptTime);
        Button btnDone = findViewById(R.id.btnDone);

        tvAmount.setText(String.format(Locale.US, "$%.2f", transaction.getAmount()));
        tvSubtitle.setText(String.format("Sent to %s (%s)", transaction.getTitle(), transaction.getRecipientHandle()));
        tvTxnId.setText(transaction.getId());
        tvMethod.setText(transaction.getPaymentMethod());
        tvTime.setText(transaction.getTimestamp());

        btnDone.setOnClickListener(v -> {
            dismiss();
            if (listener != null) {
                listener.onDone();
            }
        });
    }
}
