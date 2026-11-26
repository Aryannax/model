package com.aryannax.ailearn;

import android.app.Application;
import android.util.Log;

import androidx.annotation.Nullable;

import com.aryannax.ailearn.di.ServiceLocator;
import com.google.firebase.FirebaseApp;

/**
 * Application entry point.
 *
 * <p>Phase 1 responsibilities:
 * <ul>
 *   <li>Initialise {@link ServiceLocator} (database, executor, networking).</li>
 *   <li>Best-effort Firebase initialisation. The default {@code FirebaseInitProvider}
 *       is removed in the manifest so the app never crashes when
 *       {@code google-services.json} is absent; initialisation is attempted manually
 *       and failures are logged instead of thrown.</li>
 * </ul>
 *
 * <p>Authentication flows are NOT implemented in Phase 1 (they arrive in Phase 2).
 */
public class AiLearnApp extends Application {

    private static final String TAG = "AiLearnApp";

    @Override
    public void onCreate() {
        super.onCreate();
        ServiceLocator.init(this);
        initFirebaseIfConfigured();
    }

    private void initFirebaseIfConfigured() {
        try {
            if (FirebaseApp.getApps(this).isEmpty()) {
                FirebaseApp.initializeApp(this);
            }
            Log.i(TAG, "Firebase initialised");
        } catch (IllegalStateException e) {
            // Thrown when google-services.json (or its generated resources) is missing.
            Log.w(TAG, "Firebase not configured yet — place google-services.json in "
                    + "app/ as documented in project-docs/PHASE_01_FOUNDATION.md. "
                    + "All non-Firebase features keep working.");
        } catch (Exception e) {
            Log.w(TAG, "Unexpected Firebase initialisation problem: " + e.getMessage());
        }
    }

    /** Exposed for diagnostics; returns the already-initialised Firebase apps. */
    public boolean isFirebaseReady() {
        return !FirebaseApp.getApps(this).isEmpty();
    }

    /** No-op placeholder so the class keeps a stable public API for Phase 2. */
    @Nullable
    public String diagnosticTag() {
        return TAG;
    }
}
