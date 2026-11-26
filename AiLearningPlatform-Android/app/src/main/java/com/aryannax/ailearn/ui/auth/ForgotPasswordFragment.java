package com.aryannax.ailearn.ui.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.databinding.FragmentForgotPasswordBinding;
import com.aryannax.ailearn.ui.base.BaseFragment;

/**
 * Forgot-password screen — Phase 1 skeleton (email dispatch in Phase 2).
 */
public class ForgotPasswordFragment extends BaseFragment<FragmentForgotPasswordBinding> {

    @NonNull
    @Override
    protected FragmentForgotPasswordBinding inflateBinding(@NonNull LayoutInflater inflater,
                                                           @Nullable ViewGroup container) {
        return FragmentForgotPasswordBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getBinding().buttonBackToLogin.setOnClickListener(v -> {
            if (!getNavController().popBackStack()) {
                getNavController().navigate(R.id.loginFragment);
            }
        });
    }
}
