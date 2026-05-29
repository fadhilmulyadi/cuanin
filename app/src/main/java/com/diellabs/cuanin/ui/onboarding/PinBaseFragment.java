package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.view.View;
import android.widget.GridLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;

public abstract class PinBaseFragment extends Fragment {

    protected final StringBuilder pinInput = new StringBuilder();
    protected View[] dots;
    protected TextView tvError;

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        tvError = view.findViewById(R.id.tv_pin_error);
        dots = new View[]{
            view.findViewById(R.id.dot1), view.findViewById(R.id.dot2),
            view.findViewById(R.id.dot3), view.findViewById(R.id.dot4),
            view.findViewById(R.id.dot5), view.findViewById(R.id.dot6)
        };
        buildNumpad(view.findViewById(R.id.grid_numpad));
    }

    private void buildNumpad(GridLayout grid) {
        String[] keys = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "", "0", "⌫"};
        for (String key : keys) {
            android.widget.Button btn = new android.widget.Button(requireContext());
            btn.setText(key);
            btn.setTextSize(22f);
            btn.setTextColor(0xFFF0F0F5);
            btn.setBackground(null);
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = 0;
            lp.height = GridLayout.LayoutParams.WRAP_CONTENT;
            lp.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
            lp.setMargins(0, 8, 0, 8);
            btn.setLayoutParams(lp);
            if (!key.isEmpty()) {
                btn.setOnClickListener(v -> handleKey(key));
            }
            grid.addView(btn);
        }
    }

    private void handleKey(String key) {
        tvError.setVisibility(View.INVISIBLE);
        if ("⌫".equals(key)) {
            if (pinInput.length() > 0) pinInput.deleteCharAt(pinInput.length() - 1);
        } else if (pinInput.length() < 6) {
            pinInput.append(key);
        }
        updateDots();
        if (pinInput.length() == 6) onPinComplete(pinInput.toString());
    }

    protected void updateDots() {
        for (int i = 0; i < dots.length; i++) {
            dots[i].setBackgroundResource(
                i < pinInput.length() ? R.drawable.pin_dot_filled : R.drawable.pin_dot_empty);
        }
    }

    protected void resetPin() {
        pinInput.setLength(0);
        updateDots();
    }

    protected abstract void onPinComplete(String pin);
}
