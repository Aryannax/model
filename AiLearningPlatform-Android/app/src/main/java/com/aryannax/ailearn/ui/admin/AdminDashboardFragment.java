package com.aryannax.ailearn.ui.admin;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.databinding.FragmentAdminDashboardBinding;
import com.aryannax.ailearn.ui.base.BaseFragment;

/**
 * Admin overview — Phase 1 placeholder with navigation to the user and
 * content management screens (all admin features arrive in Phase 7).
 */
public class AdminDashboardFragment extends BaseFragment<FragmentAdminDashboardBinding> {

    @NonNull
    @Override
    protected FragmentAdminDashboardBinding inflateBinding(@NonNull LayoutInflater inflater,
                                                           @Nullable ViewGroup container) {
        return FragmentAdminDashboardBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getBinding().placeholderTitle.setText(R.string.admin_dashboard_title);
        getBinding().placeholderDescription.setText(R.string.admin_dashboard_description);
        getBinding().placeholderPhaseBadge.setText(
                getString(R.string.phase_coming_soon, getString(R.string.phase_7_label)));
        getBinding().buttonOpenUsers.setOnClickListener(v ->
                getNavController().navigate(R.id.action_admin_dashboard_to_admin_users));
        getBinding().buttonOpenContent.setOnClickListener(v ->
                getNavController().navigate(R.id.action_admin_dashboard_to_admin_content));
    }
}
