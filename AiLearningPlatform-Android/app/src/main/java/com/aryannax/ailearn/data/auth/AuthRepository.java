package com.aryannax.ailearn.data.auth;

import androidx.annotation.NonNull;

import java.util.concurrent.ExecutorService;

/**
 * Placeholder authentication repository (Phase 1).
 *
 * <p><b>No authentication logic exists yet.</b> Phase 2 implements:
 * <ul>
 *   <li>Firebase email/password sign-in and registration</li>
 *   <li>Google Sign-In via the Android Credential Manager</li>
 *   <li>Password reset emails</li>
 * </ul>
 * The class only exists so the dependency graph (ServiceLocator → auth) is
 * already in place when Phase 2 starts.
 */
public class AuthRepository {

    private final ExecutorService executor;

    public AuthRepository(@NonNull ExecutorService executor) {
        this.executor = executor;
    }

    /** Phase 2: returns whether a Firebase session currently exists. */
    public boolean isSignedIn() {
        return false; // always signed out until Phase 2
    }
}
