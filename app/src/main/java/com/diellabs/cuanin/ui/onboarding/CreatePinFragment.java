package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.diellabs.cuanin.R;

public class CreatePinFragment extends PinBaseFragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_pin, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        ((TextView) view.findViewById(R.id.tv_pin_title)).setText(getString(R.string.label_buat_pin));
    }

    @Override
    protected void onPinComplete(String pin) {
        Bundle args = new Bundle();
        args.putString("pin", pin);
        ConfirmPinFragment confirm = new ConfirmPinFragment();
        confirm.setArguments(args);
        requireActivity().getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container_setup, confirm)
                .addToBackStack(null)
                .commit();
    }
}
