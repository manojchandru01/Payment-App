/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse.adapter;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.manojkumar.paypulse.R;
import com.manojkumar.paypulse.model.Contact;

import java.util.List;

public class ContactAdapter extends RecyclerView.Adapter<ContactAdapter.ViewHolder> {

    public interface OnContactClickListener {
        void onContactClick(Contact contact);
    }

    private List<Contact> contacts;
    private OnContactClickListener listener;

    public ContactAdapter(List<Contact> contacts, OnContactClickListener listener) {
        this.contacts = contacts;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_contact, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Contact contact = contacts.get(position);

        holder.tvName.setText(contact.getName().split(" ")[0]);
        holder.tvHandle.setText(contact.getHandle());
        holder.tvInitial.setText(contact.getInitial());

        GradientDrawable shape = new GradientDrawable();
        shape.setShape(GradientDrawable.OVAL);
        shape.setColor(Color.parseColor(contact.getAvatarColorHex()));
        holder.avatarBg.setBackground(shape);

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onContactClick(contact);
            }
        });
    }

    @Override
    public int getItemCount() {
        return contacts.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        FrameLayout avatarBg;
        TextView tvInitial, tvName, tvHandle;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            avatarBg = itemView.findViewById(R.id.contactAvatarBg);
            tvInitial = itemView.findViewById(R.id.tvContactInitial);
            tvName = itemView.findViewById(R.id.tvContactName);
            tvHandle = itemView.findViewById(R.id.tvContactHandle);
        }
    }
}
