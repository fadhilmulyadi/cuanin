package com.diellabs.cuanin.ui.onboarding;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import java.util.Arrays;
import java.util.List;

public class OnboardingAdapter extends FragmentStateAdapter {

    private final List<OnboardingSlideFragment> slides;

    public OnboardingAdapter(@NonNull FragmentActivity activity) {
        super(activity);
        slides = Arrays.asList(
            OnboardingSlideFragment.newInstance(
                "Catat Keuanganmu",
                "Lacak setiap pemasukan dan pengeluaran dengan mudah dan akurat.",
                "💰"),
            OnboardingSlideFragment.newInstance(
                "Kelola Anggaran",
                "Set budget per kategori dan hindari pengeluaran berlebih setiap bulan.",
                "📊"),
            OnboardingSlideFragment.newInstance(
                "Pantau Investasi",
                "Monitor portofolio saham, kripto, dan emas dalam satu tempat.",
                "📈")
        );
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        return slides.get(position);
    }

    @Override
    public int getItemCount() {
        return slides.size();
    }
}
