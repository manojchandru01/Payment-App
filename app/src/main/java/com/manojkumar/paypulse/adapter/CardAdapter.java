/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.model.PaymentCard;

import java.util.List;

public class CardAdapter extends RecyclerView.Adapter<CardAdapter.ViewHolder> {

    private List<PaymentCard> cards;

    public CardAdapter(List<PaymentCard> cards) {
        this.cards = cards;
    }

    public void updateData(List<PaymentCard> newCards) {
        this.cards = newCards;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_card, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PaymentCard card = cards.get(position);

        holder.tvCardType.setText(card.getCardType());
        holder.tvCardNumber.setText(card.getMaskedNumber());
        holder.tvCardHolder.setText(card.getCardHolder());
        holder.tvCardExpiry.setText(card.getExpiryDate());

        holder.cardBackground.setBackgroundResource(card.getGradientResId());
        holder.tvDefaultBadge.setVisibility(card.isDefault() ? View.VISIBLE : View.GONE);
    }

    @Override
    public int getItemCount() {
        return cards.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        RelativeLayout cardBackground;
        TextView tvCardType, tvDefaultBadge, tvCardNumber, tvCardHolder, tvCardExpiry;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardBackground = itemView.findViewById(R.id.cardBackground);
            tvCardType = itemView.findViewById(R.id.tvCardType);
            tvDefaultBadge = itemView.findViewById(R.id.tvDefaultBadge);
            tvCardNumber = itemView.findViewById(R.id.tvCardNumber);
            tvCardHolder = itemView.findViewById(R.id.tvCardHolder);
            tvCardExpiry = itemView.findViewById(R.id.tvCardExpiry);
        }
    }
}
