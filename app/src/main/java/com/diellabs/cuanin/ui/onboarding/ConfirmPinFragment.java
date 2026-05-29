package com.diellabs.cuanin.ui.onboarding;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.ui.main.MainActivity;
import com.diellabs.cuanin.util.HashUtil;
import com.diellabs.cuanin.util.PrefManager;

public class ConfirmPinFragment extends PinBaseFragment {

    private String originalPin;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_pin, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        originalPin = getArguments() != null ? getArguments().getString("pin", "") : "";
        ((TextView) view.findViewById(R.id.tv_pin_title)).setText(getString(R.string.label_konfirmasi_pin));
    }

    @Override
    protected void onPinComplete(String pin) {
        if (pin.equals(originalPin)) {
            PrefManager prefs = new PrefManager(requireContext());
            prefs.setPinHash(HashUtil.sha256(pin));
            prefs.setFirstTime(false);
            startActivity(new Intent(requireActivity(), MainActivity.class));
            requireActivity().finishAffinity();
        } else {
            tvError.setText(getString(R.string.label_pin_tidak_cocok));
            tvError.setVisibility(View.VISIBLE);
            resetPin();
        }
    }
}
