package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.databinding.ActivityOnboardingBinding;
import com.google.android.material.tabs.TabLayoutMediator;

public class OnboardingActivity extends AppCompatActivity {

    private ActivityOnboardingBinding binding;
    private OnboardingAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOnboardingBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        adapter = new OnboardingAdapter(this);
        binding.viewpagerOnboarding.setAdapter(adapter);

        new TabLayoutMediator(binding.tabIndicator, binding.viewpagerOnboarding,
                (tab, position) -> {
                }).attach();

        binding.btnNext.setOnClickListener(v -> {
            int current = binding.viewpagerOnboarding.getCurrentItem();
            if (current < adapter.getItemCount() - 1) {
                binding.viewpagerOnboarding.setCurrentItem(current + 1);
            } else {
                goToSetup();
            }
        });

        binding.btnSkip.setOnClickListener(v -> goToSetup());

        binding.viewpagerOnboarding.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                boolean isLast = position == adapter.getItemCount() - 1;
                binding.btnNext.setText(isLast ? "Mulai Setup" : getString(R.string.btn_next));
                binding.btnSkip.setVisibility(isLast ? View.GONE : View.VISIBLE);
            }
        });
    }

    private void goToSetup() {
        binding.viewpagerOnboarding.setVisibility(View.GONE);
        binding.llBottom.setVisibility(View.GONE);
        binding.fragmentContainerSetup.setVisibility(View.VISIBLE);
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container_setup, new SetupNameFragment())
                .commit();
    }
}
