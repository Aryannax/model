package com.aryannax.ailearn;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.navigation.ui.NavigationUI;

import com.aryannax.ailearn.databinding.ActivityMainBinding;

/**
 * Single-activity host for the whole application (Single Activity architecture).
 *
 * <p>Wires the Navigation Component to the bottom navigation bar and the toolbar:
 * <ul>
 *   <li>Tab destinations (Dashboard / Learn / Flashcards / Tutor / Profile) show
 *       the bottom bar and never show the Up arrow.</li>
 *   <li>Auth (register, forgot password) and admin detail screens show the Up
 *       arrow and hide the bottom bar.</li>
 *   <li>The splash screen hides both chrome elements.</li>
 * </ul>
 */
public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private NavController navController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        NavHostFragment navHostFragment = (NavHostFragment) getSupportFragmentManager()
                .findFragmentById(R.id.nav_host_fragment);
        if (navHostFragment == null) {
            throw new IllegalStateException("NavHostFragment missing from activity_main.xml");
        }
        navController = navHostFragment.getNavController();

        // Tab <-> destination binding (menu item IDs match destination IDs).
        NavigationUI.setupWithNavController(binding.bottomNav, navController);

        binding.toolbar.setNavigationOnClickListener(v -> navController.navigateUp());

        navController.addOnDestinationChangedListener(
                (controller, destination, arguments) -> {
                    boolean isSplash = destination.getId() == R.id.splashFragment;
                    boolean isBottomTab = isBottomTab(destination.getId());

                    binding.toolbar.setVisibility(isSplash ? View.GONE : View.VISIBLE);
                    // Bottom bar appears only on the five main tab destinations;
                    // splash, auth flow and admin detail screens hide it.
                    binding.bottomNav.setVisibility(
                            isBottomTab ? View.VISIBLE : View.GONE);

                    if (isSplash) {
                        binding.toolbar.setTitle(R.string.app_name);
                    } else {
                        binding.toolbar.setTitle(destination.getLabel());
                    }

                    boolean showUp = controller.getPreviousBackStackEntry() != null
                            && !isBottomTab
                            && destination.getId() != R.id.loginFragment;
                    if (showUp) {
                        binding.toolbar.setNavigationIcon(R.drawable.ic_arrow_back);
                    } else {
                        binding.toolbar.setNavigationIcon(null);
                    }
                });
    }

    private boolean isBottomTab(int destinationId) {
        return destinationId == R.id.dashboardFragment
                || destinationId == R.id.learnFragment
                || destinationId == R.id.flashcardsFragment
                || destinationId == R.id.tutorFragment
                || destinationId == R.id.profileFragment;
    }
}
