/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.ui.cards;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.adapter.CardAdapter;
import com.manojkumar.paypulse.data.PaymentRepository;
import com.manojkumar.paypulse.model.PaymentCard;

public class CardsFragment extends Fragment {

    private RecyclerView rvCardsList;
    private ImageView btnAddCard;
    private CardAdapter cardAdapter;
    private PaymentRepository repository;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_cards, container, false);

        repository = PaymentRepository.getInstance(requireContext());
        rvCardsList = view.findViewById(R.id.rvCardsList);
        btnAddCard = view.findViewById(R.id.btnAddCard);

        cardAdapter = new CardAdapter(repository.getCards());
        rvCardsList.setAdapter(cardAdapter);

        btnAddCard.setOnClickListener(v -> showAddCardDialog());

        return view;
    }

    private void showAddCardDialog() {
        Dialog dialog = new Dialog(requireContext());
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);
        dialog.setContentView(R.layout.dialog_add_card);

        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }

        EditText etName = dialog.findViewById(R.id.etCardHolderName);
        EditText etNum = dialog.findViewById(R.id.etCardNum);
        EditText etExpiry = dialog.findViewById(R.id.etExpiry);
        Button btnSubmit = dialog.findViewById(R.id.btnAddCardSubmit);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String num = etNum.getText().toString().trim();
            String exp = etExpiry.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(num) || TextUtils.isEmpty(exp)) {
                Toast.makeText(requireContext(), "Please fill in all card details", Toast.LENGTH_SHORT).show();
                return;
            }

            String masked = "•••• •••• •••• " + (num.length() >= 4 ? num.substring(num.length() - 4) : "0000");
            PaymentCard newCard = new PaymentCard(
                    String.valueOf(System.currentTimeMillis()),
                    name.toUpperCase(),
                    masked,
                    exp,
                    "Visa Gold",
                    R.drawable.bg_gradient_card_2,
                    false
            );

            repository.addCard(newCard);
            cardAdapter.updateData(repository.getCards());
            dialog.dismiss();
            Toast.makeText(requireContext(), "Card linked successfully!", Toast.LENGTH_SHORT).show();
        });

        dialog.show();
    }
}
