package com.diellabs.cuanin.ui.main;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.databinding.ActivityMainBinding;
import com.diellabs.cuanin.ui.onboarding.LoginPinFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Show LoginPinFragment as auth gate; Phase 3 will replace this with Navigation Component
        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.nav_host_fragment, new LoginPinFragment())
                    .commit();
        }
    }
}
