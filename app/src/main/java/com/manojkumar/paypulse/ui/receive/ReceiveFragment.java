/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.ui.receive;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.manojkumar.paypulse.R;

public class ReceiveFragment extends Fragment {

    private TextView tvUserHandle;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_receive, container, false);

        tvUserHandle = view.findViewById(R.id.tvUserHandle);

        view.findViewById(R.id.btnCopyHandle).setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("PayPulse Handle", tvUserHandle.getText().toString());
            if (clipboard != null) {
                clipboard.setPrimaryClip(clip);
                Toast.makeText(requireContext(), "Copied handle to clipboard!", Toast.LENGTH_SHORT).show();
            }
        });

        view.findViewById(R.id.btnShareLink).setOnClickListener(v -> {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_SUBJECT, "PayPulse Payment Link");
            shareIntent.putExtra(Intent.EXTRA_TEXT, "Pay Manoj Kumar using PayPulse ID: " + tvUserHandle.getText().toString() + "\nhttps://paypulse.me/manoj");
            startActivity(Intent.createChooser(shareIntent, "Share Payment Link"));
        });

        return view;
    }
}
