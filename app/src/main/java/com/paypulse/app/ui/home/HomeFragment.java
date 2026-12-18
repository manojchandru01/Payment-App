package com.paypulse.app.ui.home;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.paypulse.app.MainActivity;
import com.paypulse.app.R;
import com.paypulse.app.adapter.ContactAdapter;
import com.paypulse.app.adapter.TransactionAdapter;
import com.paypulse.app.data.PaymentRepository;
import com.paypulse.app.model.Contact;
import com.paypulse.app.model.Transaction;
import com.paypulse.app.ui.dialogs.PaymentSuccessDialog;
import com.paypulse.app.ui.scan.ScanQrActivity;
import com.paypulse.app.ui.send.SendMoneyActivity;

import java.util.List;
import java.util.Locale;

public class HomeFragment extends Fragment {

    private TextView tvBalance;
    private ImageView btnToggleBalance;
    private RecyclerView rvContacts, rvRecentTransactions;

    private PaymentRepository repository;
    private TransactionAdapter transactionAdapter;
    private ContactAdapter contactAdapter;

    private boolean isBalanceVisible = true;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        repository = PaymentRepository.getInstance(requireContext());

        tvBalance = view.findViewById(R.id.tvBalance);
        btnToggleBalance = view.findViewById(R.id.btnToggleBalance);
        rvContacts = view.findViewById(R.id.rvContacts);
        rvRecentTransactions = view.findViewById(R.id.rvRecentTransactions);

        updateBalanceDisplay();

        btnToggleBalance.setOnClickListener(v -> {
            isBalanceVisible = !isBalanceVisible;
            updateBalanceDisplay();
        });

        // Quick Actions
        view.findViewById(R.id.btnQuickSend).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), SendMoneyActivity.class));
        });

        view.findViewById(R.id.btnQuickReceive).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToReceive();
            }
        });

        view.findViewById(R.id.btnQuickScan).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), ScanQrActivity.class));
        });

        view.findViewById(R.id.btnQuickAddFunds).setOnClickListener(v -> showAddFundsDialog());

        view.findViewById(R.id.tvViewAll).setOnClickListener(v -> {
            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).navigateToHistory();
            }
        });

        // Contacts Adapter
        contactAdapter = new ContactAdapter(repository.getContacts(), contact -> {
            Intent intent = new Intent(requireContext(), SendMoneyActivity.class);
            intent.putExtra("recipient_name", contact.getName());
            intent.putExtra("recipient_handle", contact.getHandle());
            startActivity(intent);
        });
        rvContacts.setAdapter(contactAdapter);

        // Transactions Adapter
        List<Transaction> recentTxns = repository.getTransactions();
        transactionAdapter = new TransactionAdapter(recentTxns, transaction -> {
            PaymentSuccessDialog dialog = new PaymentSuccessDialog(requireContext(), transaction, null);
            dialog.show();
        });
        rvRecentTransactions.setAdapter(transactionAdapter);

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        updateBalanceDisplay();
        if (transactionAdapter != null && repository != null) {
            transactionAdapter.updateData(repository.getTransactions());
        }
    }

    private void updateBalanceDisplay() {
        if (isBalanceVisible) {
            tvBalance.setText(String.format(Locale.US, "$%.2f", repository.getWalletBalance()));
            btnToggleBalance.setImageResource(R.drawable.ic_eye);
        } else {
            tvBalance.setText("••••••••");
            btnToggleBalance.setImageResource(R.drawable.ic_eye_off);
        }
    }

    private void showAddFundsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Add Funds to Wallet");
        
        final EditText input = new EditText(requireContext());
        input.setHint("Enter amount e.g. 500");
        input.setInputType(android.text.InputType.TYPE_CLASS_NUMBER | android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL);
        input.setPadding(40, 30, 40, 30);
        builder.setView(input);

        builder.setPositiveButton("Deposit", (dialog, which) -> {
            String val = input.getText().toString().trim();
            if (!val.isEmpty()) {
                try {
                    double amt = Double.parseDouble(val);
                    if (amt > 0) {
                        repository.addFunds(amt);
                        updateBalanceDisplay();
                        transactionAdapter.updateData(repository.getTransactions());
                        Toast.makeText(requireContext(), "Successfully added $" + amt + " to wallet!", Toast.LENGTH_SHORT).show();
                    }
                } catch (NumberFormatException ignored) {}
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
