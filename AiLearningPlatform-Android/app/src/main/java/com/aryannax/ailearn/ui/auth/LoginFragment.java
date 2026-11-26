package com.aryannax.ailearn.ui.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.databinding.FragmentLoginBinding;
import com.aryannax.ailearn.ui.base.BaseFragment;

/**
 * Login screen — Phase 1 skeleton.
 *
 * <p>The "Sign in" button is intentionally disabled: real authentication lands
 * in Phase 2 (Firebase Auth + Credential Manager). The "Dashboard" outlined
 * button exists only to make the Phase-1 navigation skeleton explorable and
 * will be removed once sign-in works.
 */
public class LoginFragment extends BaseFragment<FragmentLoginBinding> {

    @NonNull
    @Override
    protected FragmentLoginBinding inflateBinding(@NonNull LayoutInflater inflater,
                                                   @Nullable ViewGroup container) {
        return FragmentLoginBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        getBinding().linkRegister.setOnClickListener(v ->
                getNavController().navigate(R.id.action_login_to_register));

        getBinding().linkForgotPassword.setOnClickListener(v ->
                getNavController().navigate(R.id.action_login_to_forgot_password));

        // Phase 1 only: lets the reviewer explore the main skeleton without
        // credentials. Replaced by real sign-in in Phase 2.
        getBinding().buttonPreviewDashboard.setOnClickListener(v ->
                getNavController().navigate(R.id.action_login_to_dashboard));
    }
}
