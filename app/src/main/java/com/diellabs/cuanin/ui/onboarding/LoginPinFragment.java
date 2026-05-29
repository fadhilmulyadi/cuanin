package com.diellabs.cuanin.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.biometric.BiometricManager;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.ui.main.MainActivity;
import com.diellabs.cuanin.util.HashUtil;
import com.diellabs.cuanin.util.PrefManager;

public class LoginPinFragment extends PinBaseFragment {

    private PrefManager prefs;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_login_pin, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        prefs = new PrefManager(requireContext());
        ((TextView) view.findViewById(R.id.tv_pin_title)).setText(getString(R.string.label_masukkan_pin));

        Button btnBiometric = view.findViewById(R.id.btn_biometric);
        if (prefs.isBiometricEnabled() && isBiometricAvailable()) {
            btnBiometric.setVisibility(View.VISIBLE);
            btnBiometric.setOnClickListener(v -> showBiometricPrompt());
            showBiometricPrompt();
        }
    }

    private boolean isBiometricAvailable() {
        return BiometricManager.from(requireContext())
                .canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_STRONG)
                == BiometricManager.BIOMETRIC_SUCCESS;
    }

    private void showBiometricPrompt() {
        BiometricPrompt.PromptInfo info = new BiometricPrompt.PromptInfo.Builder()
                .setTitle("Masuk ke Cuanin")
                .setSubtitle("Gunakan sidik jari untuk masuk")
                .setNegativeButtonText("Gunakan PIN")
                .build();

        new BiometricPrompt(this,
                ContextCompat.getMainExecutor(requireContext()),
                new BiometricPrompt.AuthenticationCallback() {
                    @Override
                    public void onAuthenticationSucceeded(@NonNull BiometricPrompt.AuthenticationResult result) {
                        navigateToMain();
                    }

                    @Override
                    public void onAuthenticationError(int errorCode, @NonNull CharSequence errString) {
                        // User cancelled or error — fall back to PIN silently
                    }

                    @Override
                    public void onAuthenticationFailed() {
                        tvError.setText("Autentikasi biometrik gagal");
                        tvError.setVisibility(View.VISIBLE);
                    }
                }).authenticate(info);
    }

    @Override
    protected void onPinComplete(String pin) {
        if (HashUtil.verify(pin, prefs.getPinHash())) {
            navigateToMain();
        } else {
            tvError.setText(getString(R.string.label_pin_salah));
            tvError.setVisibility(View.VISIBLE);
            View dots = requireView().findViewById(R.id.ll_pin_dots);
            dots.startAnimation(AnimationUtils.loadAnimation(requireContext(), R.anim.shake));
            resetPin();
        }
    }

    private void navigateToMain() {
        startActivity(new Intent(requireActivity(), MainActivity.class));
        requireActivity().finishAffinity();
    }
}
