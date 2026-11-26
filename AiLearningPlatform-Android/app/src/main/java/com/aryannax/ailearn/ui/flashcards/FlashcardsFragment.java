package com.aryannax.ailearn.ui.flashcards;

import androidx.annotation.StringRes;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.ui.base.PlaceholderFragment;

/** Flashcards tab — Phase 1 placeholder (SRS decks arrive in Phase 5). */
public class FlashcardsFragment extends PlaceholderFragment {
    @Override protected int getTitleRes() { return R.string.flashcards_title; }
    @Override protected int getDescriptionRes() { return R.string.flashcards_description; }
    @Override protected int getPhaseLabelRes() { return R.string.phase_5_label; }
}
