package com.aryannax.ailearn.ui.profile;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.databinding.FragmentProfileBinding;
import com.aryannax.ailearn.ui.base.BaseFragment;

/**
 * Profile tab — Phase 1 placeholder plus the navigation entry point to the
 * admin screens (admin functionality itself is a later-phase placeholder).
 */
public class ProfileFragment extends BaseFragment<FragmentProfileBinding> {

    @NonNull
    @Override
    protected FragmentProfileBinding inflateBinding(@NonNull LayoutInflater inflater,
                                                     @Nullable ViewGroup container) {
        return FragmentProfileBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getBinding().placeholderTitle.setText(R.string.profile_title);
        getBinding().placeholderDescription.setText(R.string.profile_description);
        getBinding().placeholderPhaseBadge.setText(
                getString(R.string.phase_coming_soon, getString(R.string.phase_2_label)));
        getBinding().buttonOpenAdmin.setOnClickListener(v ->
                getNavController().navigate(R.id.action_profile_to_admin_dashboard));
    }
}
