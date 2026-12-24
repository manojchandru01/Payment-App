/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.ui.history;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;

import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.adapter.TransactionAdapter;
import com.manojkumar.paypulse.data.PaymentRepository;
import com.manojkumar.paypulse.model.Transaction;
import com.manojkumar.paypulse.ui.dialogs.PaymentSuccessDialog;

import java.util.ArrayList;
import java.util.List;

public class HistoryFragment extends Fragment {

    private EditText etSearch;
    private TextView filterAll, filterSent, filterReceived;
    private RecyclerView rvHistoryList;

    private PaymentRepository repository;
    private TransactionAdapter adapter;
    private List<Transaction> allTransactions;
    private String currentFilterMode = "ALL";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_history, container, false);

        repository = PaymentRepository.getInstance(requireContext());
        allTransactions = repository.getTransactions();

        etSearch = view.findViewById(R.id.etSearchHistory);
        filterAll = view.findViewById(R.id.filterAll);
        filterSent = view.findViewById(R.id.filterSent);
        filterReceived = view.findViewById(R.id.filterReceived);
        rvHistoryList = view.findViewById(R.id.rvHistoryList);

        adapter = new TransactionAdapter(new ArrayList<>(allTransactions), transaction -> {
            PaymentSuccessDialog dialog = new PaymentSuccessDialog(requireContext(), transaction, null);
            dialog.show();
        });
        rvHistoryList.setAdapter(adapter);

        filterAll.setOnClickListener(v -> setFilter("ALL"));
        filterSent.setOnClickListener(v -> setFilter("SENT"));
        filterReceived.setOnClickListener(v -> setFilter("RECEIVED"));

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { filterData(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        allTransactions = repository.getTransactions();
        filterData();
    }

    private void setFilter(String mode) {
        this.currentFilterMode = mode;
        filterAll.setBackgroundResource(mode.equals("ALL") ? R.drawable.bg_chip_selected : R.drawable.bg_chip_normal);
        filterSent.setBackgroundResource(mode.equals("SENT") ? R.drawable.bg_chip_selected : R.drawable.bg_chip_normal);
        filterReceived.setBackgroundResource(mode.equals("RECEIVED") ? R.drawable.bg_chip_selected : R.drawable.bg_chip_normal);
        filterData();
    }

    private void filterData() {
        String query = etSearch.getText().toString().trim().toLowerCase();
        List<Transaction> filtered = new ArrayList<>();

        for (Transaction txn : allTransactions) {
            boolean matchesType = currentFilterMode.equals("ALL") ||
                    (currentFilterMode.equals("SENT") && txn.getType() == Transaction.Type.SENT) ||
                    (currentFilterMode.equals("RECEIVED") && txn.getType() == Transaction.Type.RECEIVED);

            boolean matchesQuery = query.isEmpty() ||
                    txn.getTitle().toLowerCase().contains(query) ||
                    txn.getRecipientHandle().toLowerCase().contains(query) ||
                    txn.getCategory().toLowerCase().contains(query);

            if (matchesType && matchesQuery) {
                filtered.add(txn);
            }
        }

        adapter.updateData(filtered);
    }
}
