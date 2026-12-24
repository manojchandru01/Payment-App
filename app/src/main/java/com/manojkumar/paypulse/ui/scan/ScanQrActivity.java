/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.ui.scan;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.ui.send.SendMoneyActivity;

public class ScanQrActivity extends AppCompatActivity {

    private View laserScanLine;
    private ImageView btnFlash, btnScanBack;
    private MaterialButton btnSimulateScan;
    private boolean isFlashOn = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scan_qr);

        laserScanLine = findViewById(R.id.laserScanLine);
        btnFlash = findViewById(R.id.btnFlash);
        btnScanBack = findViewById(R.id.btnScanBack);
        btnSimulateScan = findViewById(R.id.btnSimulateScan);

        btnScanBack.setOnClickListener(v -> finish());

        btnFlash.setOnClickListener(v -> {
            isFlashOn = !isFlashOn;
            btnFlash.setColorFilter(isFlashOn ? 0xFFF59E0B : 0xFFFFFFFF);
            Toast.makeText(this, isFlashOn ? "Flashlight Turned ON" : "Flashlight Turned OFF", Toast.LENGTH_SHORT).show();
        });

        // Start laser scan animation
        TranslateAnimation animation = new TranslateAnimation(
                Animation.ABSOLUTE, 0f,
                Animation.ABSOLUTE, 0f,
                Animation.RELATIVE_TO_PARENT, 0.0f,
                Animation.RELATIVE_TO_PARENT, 0.95f
        );
        animation.setDuration(1800);
        animation.setRepeatCount(Animation.INFINITE);
        animation.setRepeatMode(Animation.REVERSE);
        laserScanLine.startAnimation(animation);

        btnSimulateScan.setOnClickListener(v -> {
            Intent intent = new Intent(ScanQrActivity.this, SendMoneyActivity.class);
            intent.putExtra("recipient_name", "Starbucks Coffee");
            intent.putExtra("recipient_handle", "@starbucks_official");
            startActivity(intent);
            finish();
        });
    }
}
