package com.aryannax.ailearn.ui.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.viewbinding.ViewBinding;

/**
 * Base class for all fragments: owns the {@link ViewBinding} lifecycle so no
 * subclass ever leaks a binding or touches a destroyed view.
 *
 * <p>Subclasses only implement {@link #inflateBinding} and use
 * {@link #getBinding()} between {@code onViewCreated} and {@code onDestroyView}.
 */
public abstract class BaseFragment<VB extends ViewBinding> extends Fragment {

    private VB binding;

    /** Create the binding for this fragment's layout. */
    @NonNull
    protected abstract VB inflateBinding(@NonNull LayoutInflater inflater,
                                         @Nullable ViewGroup container);

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        binding = inflateBinding(inflater, container);
        return binding.getRoot();
    }

    @Override
    public void onDestroyView() {
        binding = null; // prevents accidental use after the view is destroyed
        super.onDestroyView();
    }

    /** Returns the live binding. Valid from onViewCreated until onDestroyView. */
    @NonNull
    protected VB getBinding() {
        VB local = binding;
        if (local == null) {
            throw new IllegalStateException(
                    "Binding accessed outside the view lifecycle ("
                            + getClass().getSimpleName() + ")");
        }
        return local;
    }

    /** Navigation helper backed by the single-activity NavHost. */
    @NonNull
    protected NavController getNavController() {
        return NavHostFragment.findNavController(this);
    }
}
