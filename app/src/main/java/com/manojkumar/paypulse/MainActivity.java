/*
 * Author: Manoj Kumar C
 * Copyright (c) 2026 Manoj Kumar C. All rights reserved.
 */

package com.manojkumar.paypulse;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.manojkumar.paypulse.ui.cards.CardsFragment;
import com.manojkumar.paypulse.ui.history.HistoryFragment;
import com.manojkumar.paypulse.ui.home.HomeFragment;
import com.manojkumar.paypulse.ui.receive.ReceiveFragment;
import com.manojkumar.paypulse.ui.scan.ScanQrActivity;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNavigation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNavigation = findViewById(R.id.bottomNavigation);

        // Set default fragment
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }

        bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                loadFragment(new HomeFragment());
                return true;
            } else if (itemId == R.id.nav_history) {
                loadFragment(new HistoryFragment());
                return true;
            } else if (itemId == R.id.nav_scan) {
                startActivity(new Intent(MainActivity.this, ScanQrActivity.class));
                return false;
            } else if (itemId == R.id.nav_cards) {
                loadFragment(new CardsFragment());
                return true;
            } else if (itemId == R.id.nav_receive) {
                loadFragment(new ReceiveFragment());
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    public void navigateToHistory() {
        bottomNavigation.setSelectedItemId(R.id.nav_history);
    }

    public void navigateToReceive() {
        bottomNavigation.setSelectedItemId(R.id.nav_receive);
    }
}
