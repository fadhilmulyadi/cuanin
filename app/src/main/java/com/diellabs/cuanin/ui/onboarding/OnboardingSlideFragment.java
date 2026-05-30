package com.diellabs.cuanin.ui.onboarding;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.diellabs.cuanin.R;

public class OnboardingSlideFragment extends Fragment {

    private static final String ARG_TITLE = "title";
    private static final String ARG_DESC = "desc";
    private static final String ARG_EMOJI = "emoji";

    public static OnboardingSlideFragment newInstance(String title, String desc, String emoji) {
        OnboardingSlideFragment f = new OnboardingSlideFragment();
        Bundle args = new Bundle();
        args.putString(ARG_TITLE, title);
        args.putString(ARG_DESC, desc);
        args.putString(ARG_EMOJI, emoji);
        f.setArguments(args);
        return f;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_onboarding_slide, container, false);
        if (getArguments() != null) {
            ((TextView) view.findViewById(R.id.tv_slide_title)).setText(getArguments().getString(ARG_TITLE));
            ((TextView) view.findViewById(R.id.tv_slide_desc)).setText(getArguments().getString(ARG_DESC));
            ((TextView) view.findViewById(R.id.tv_slide_emoji)).setText(getArguments().getString(ARG_EMOJI));
        }
        return view;
    }
}
