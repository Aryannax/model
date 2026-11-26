package com.aryannax.ailearn.ui.auth;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.aryannax.ailearn.R;
import com.aryannax.ailearn.databinding.FragmentSplashBinding;
import com.aryannax.ailearn.ui.base.BaseFragment;

/**
 * Splash screen (Phase 1: navigation only).
 *
 * <p>Shows the brand for a short moment then advances to the login screen.
 * In Phase 2 this will additionally check the Firebase session and route
 * signed-in users straight to the dashboard.
 */
public class SplashFragment extends BaseFragment<FragmentSplashBinding> {

    private static final long SPLASH_DELAY_MS = 1500L;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable navigateToLogin = () -> {
        if (getView() != null) {
            getNavController().navigate(R.id.action_splash_to_login);
        }
    };

    @NonNull
    @Override
    protected FragmentSplashBinding inflateBinding(@NonNull LayoutInflater inflater,
                                                    @Nullable ViewGroup container) {
        return FragmentSplashBinding.inflate(inflater, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        handler.postDelayed(navigateToLogin, SPLASH_DELAY_MS);
    }

    @Override
    public void onDestroyView() {
        handler.removeCallbacks(navigateToLogin);
        super.onDestroyView();
    }
}
