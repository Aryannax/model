package com.aryannax.ailearn.ui.dashboard;

import androidx.annotation.StringRes;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.ui.base.PlaceholderFragment;

/** Dashboard tab — Phase 1 placeholder (learning overview arrives in Phase 4). */
public class DashboardFragment extends PlaceholderFragment {
    @Override protected int getTitleRes() { return R.string.dashboard_title; }
    @Override protected int getDescriptionRes() { return R.string.dashboard_description; }
    @Override protected int getPhaseLabelRes() { return R.string.phase_4_label; }
}
