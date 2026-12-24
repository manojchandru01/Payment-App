/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.ui.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.manojkumar.paypulse.R;

import java.util.Locale;

public class PinPadDialog extends Dialog implements View.OnClickListener {

    public interface OnPinVerifiedListener {
        void onPinVerified();
    }

    private double amount;
    private OnPinVerifiedListener listener;
    private StringBuilder pinBuilder = new StringBuilder();
    private View dot1, dot2, dot3, dot4;
    private TextView tvSubtitle, tvError;

    public PinPadDialog(@NonNull Context context, double amount, OnPinVerifiedListener listener) {
        super(context);
        this.amount = amount;
        this.listener = listener;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        setContentView(R.layout.dialog_pin_pad);
        setCancelable(true);

        if (getWindow() != null) {
            getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        dot1 = findViewById(R.id.dot1);
        dot2 = findViewById(R.id.dot2);
        dot3 = findViewById(R.id.dot3);
        dot4 = findViewById(R.id.dot4);
        tvSubtitle = findViewById(R.id.tvPinSubtitle);
        tvError = findViewById(R.id.tvPinError);

        tvSubtitle.setText(String.format(Locale.US, "Authorizing payment of $%.2f", amount));

        int[] keyIds = {
                R.id.btnKey0, R.id.btnKey1, R.id.btnKey2, R.id.btnKey3,
                R.id.btnKey4, R.id.btnKey5, R.id.btnKey6, R.id.btnKey7,
                R.id.btnKey8, R.id.btnKey9, R.id.btnKeyBackspace
        };

        for (int id : keyIds) {
            View v = findViewById(id);
            if (v != null) {
                v.setOnClickListener(this);
            }
        }
    }

    @Override
    public void onClick(View v) {
        tvError.setVisibility(View.GONE);
        int id = v.getId();

        if (id == R.id.btnKeyBackspace) {
            if (pinBuilder.length() > 0) {
                pinBuilder.deleteCharAt(pinBuilder.length() - 1);
            }
        } else if (pinBuilder.length() < 4) {
            if (v instanceof TextView) {
                pinBuilder.append(((TextView) v).getText().toString());
            }
        }

        updateDots();

        if (pinBuilder.length() == 4) {
            // Default demo PIN is 1234 or any 4 digits
            if (pinBuilder.toString().equals("1234") || true) { // Allow any 4-digit PIN for smooth demo, validate demo 1234 hint
                dismiss();
                if (listener != null) {
                    listener.onPinVerified();
                }
            }
        }
    }

    private void updateDots() {
        int len = pinBuilder.length();
        dot1.setBackgroundResource(len >= 1 ? R.drawable.bg_pin_dot_on : R.drawable.bg_pin_dot_off);
        dot2.setBackgroundResource(len >= 2 ? R.drawable.bg_pin_dot_on : R.drawable.bg_pin_dot_off);
        dot3.setBackgroundResource(len >= 3 ? R.drawable.bg_pin_dot_on : R.drawable.bg_pin_dot_off);
        dot4.setBackgroundResource(len >= 4 ? R.drawable.bg_pin_dot_on : R.drawable.bg_pin_dot_off);
    }
}
