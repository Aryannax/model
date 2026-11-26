package com.aryannax.ailearn.ui.tutor;

import androidx.annotation.StringRes;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.ui.base.PlaceholderFragment;

/** AI Tutor tab — Phase 1 placeholder (proxy-backed chat arrives in Phase 6). */
public class TutorFragment extends PlaceholderFragment {
    @Override protected int getTitleRes() { return R.string.tutor_title; }
    @Override protected int getDescriptionRes() { return R.string.tutor_description; }
    @Override protected int getPhaseLabelRes() { return R.string.phase_6_label; }
}
