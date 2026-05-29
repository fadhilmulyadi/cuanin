package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;
import com.diellabs.cuanin.databinding.FragmentSetupNameBinding;
import com.diellabs.cuanin.util.PrefManager;

public class SetupNameFragment extends Fragment {

    private FragmentSetupNameBinding binding;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = FragmentSetupNameBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        binding.btnLanjut.setOnClickListener(v -> {
            String name = binding.etName.getText() != null
                    ? binding.etName.getText().toString().trim() : "";
            if (TextUtils.isEmpty(name)) {
                Toast.makeText(requireContext(), "Nama tidak boleh kosong", Toast.LENGTH_SHORT).show();
                return;
            }
            new PrefManager(requireContext()).setUserName(name);
            requireActivity().getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container_setup, new CreatePinFragment())
                    .addToBackStack(null)
                    .commit();
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
