package com.aryannax.ailearn.ui.auth;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.databinding.FragmentRegisterBinding;
import com.aryannax.ailearn.ui.base.BaseFragment;

/**
 * Registration screen — Phase 1 skeleton (functional sign-up in Phase 2).
 */
public class RegisterFragment extends BaseFragment<FragmentRegisterBinding> {

    @NonNull
    @Override
    protected FragmentRegisterBinding inflateBinding(@NonNull LayoutInflater inflater,
                                                      @Nullable ViewGroup container) {
        return FragmentRegisterBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getBinding().linkLogin.setOnClickListener(v ->
                getNavController().navigate(R.id.action_register_to_login));
    }
}
