/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.adapter;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.model.Transaction;

import java.util.List;
import java.util.Locale;

public class TransactionAdapter extends RecyclerView.Adapter<TransactionAdapter.ViewHolder> {

    public interface OnTransactionClickListener {
        void onTransactionClick(Transaction transaction);
    }

    private List<Transaction> transactions;
    private OnTransactionClickListener listener;

    public TransactionAdapter(List<Transaction> transactions, OnTransactionClickListener listener) {
        this.transactions = transactions;
        this.listener = listener;
    }

    public void updateData(List<Transaction> newTransactions) {
        this.transactions = newTransactions;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_transaction, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Transaction txn = transactions.get(position);

        holder.tvTitle.setText(txn.getTitle());
        holder.tvDate.setText(txn.getTimestamp());
        holder.tvStatus.setText(txn.getStatus());

        if (txn.getType() == Transaction.Type.SENT) {
            holder.tvAmount.setText(String.format(Locale.US, "-$%.2f", txn.getAmount()));
            holder.tvAmount.setTextColor(Color.parseColor("#EF4444")); // Coral Red
            holder.imgCategoryIcon.setImageResource(R.drawable.ic_send);
            holder.imgCategoryIcon.setColorFilter(Color.parseColor("#6366F1"));
        } else {
            holder.tvAmount.setText(String.format(Locale.US, "+$%.2f", txn.getAmount()));
            holder.tvAmount.setTextColor(Color.parseColor("#10B981")); // Emerald Green
            holder.imgCategoryIcon.setImageResource(R.drawable.ic_receive);
            holder.imgCategoryIcon.setColorFilter(Color.parseColor("#10B981"));
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onTransactionClick(txn);
            }
        });
    }

    @Override
    public int getItemCount() {
        return transactions.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgCategoryIcon;
        TextView tvTitle, tvDate, tvAmount, tvStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgCategoryIcon = itemView.findViewById(R.id.imgCategoryIcon);
            tvTitle = itemView.findViewById(R.id.tvTxnTitle);
            tvDate = itemView.findViewById(R.id.tvTxnDate);
            tvAmount = itemView.findViewById(R.id.tvTxnAmount);
            tvStatus = itemView.findViewById(R.id.tvTxnStatus);
        }
    }
}
