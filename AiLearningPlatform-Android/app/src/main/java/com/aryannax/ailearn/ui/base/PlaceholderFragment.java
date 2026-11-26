package com.aryannax.ailearn.ui.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.databinding.FragmentPlaceholderBinding;

/**
 * Shared implementation for every Phase-1 placeholder screen.
 *
 * <p>Renders a title, a description, a phase badge ("Placeholder — implemented
 * in Phase N") and the reusable empty-state layout. Subclasses only supply the
 * three string resources, which guarantees a consistent look across the
 * skeleton and makes it obvious that no fake functionality is present.
 */
public abstract class PlaceholderFragment extends BaseFragment<FragmentPlaceholderBinding> {

    @NonNull
    @Override
    protected FragmentPlaceholderBinding inflateBinding(@NonNull LayoutInflater inflater,
                                                        @Nullable ViewGroup container) {
        return FragmentPlaceholderBinding.inflate(inflater, container, false);
    }

    /** Screen title (also shown as the toolbar title via nav labels). */
    @StringRes
    protected abstract int getTitleRes();

    /** One or two sentences describing what the screen will do. */
    @StringRes
    protected abstract int getDescriptionRes();

    /** Provisional phase string, e.g. {@code R.string.phase_3_label}. */
    @StringRes
    protected abstract int getPhaseLabelRes();

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getBinding().placeholderTitle.setText(getTitleRes());
        getBinding().placeholderDescription.setText(getDescriptionRes());
        getBinding().placeholderPhaseBadge.setText(
                getString(R.string.phase_coming_soon, getString(getPhaseLabelRes())));
    }
}
