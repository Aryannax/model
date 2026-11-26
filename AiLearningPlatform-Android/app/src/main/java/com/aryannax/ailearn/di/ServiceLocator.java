package com.aryannax.ailearn.di;

import android.content.Context;

import androidx.annotation.NonNull;

import com.aryannax.ailearn.data.auth.AuthRepository;
import com.aryannax.ailearn.data.local.AppDatabase;
import com.aryannax.ailearn.data.remote.ApiService;
import com.aryannax.ailearn.data.remote.NetworkClient;
import com.aryannax.ailearn.data.repository.FlashcardRepository;
import com.aryannax.ailearn.data.repository.LearningRepository;
import com.aryannax.ailearn.data.repository.TutorRepository;
import com.aryannax.ailearn.data.repository.UserRepository;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Hand-written service locator (explicitly no Hilt/Dagger in this project).
 *
 * <p>Owns every process-wide dependency: the Room database, the background
 * {@link ExecutorService}, the Retrofit {@link ApiService} and the placeholder
 * repositories. Everything is created lazily and cached.
 *
 * <p>Must be initialised once from {@code AiLearnApp.onCreate()}.
 */
public final class ServiceLocator {

    private static volatile ServiceLocator instance;

    private final AppDatabase database;
    private final ExecutorService executor;
    private final ApiService apiService;

    private final UserRepository userRepository;
    private final LearningRepository learningRepository;
    private final FlashcardRepository flashcardRepository;
    private final TutorRepository tutorRepository;
    private final AuthRepository authRepository;

    private ServiceLocator(Context appContext) {
        database = AppDatabase.getInstance(appContext);
        executor = Executors.newFixedThreadPool(4);
        apiService = NetworkClient.createApiService();

        userRepository = new UserRepository(database.userDao(), executor);
        learningRepository = new LearningRepository(
                database.subjectDao(),
                database.chapterDao(),
                database.topicDao(),
                database.learningRoadmapDao(),
                database.learningResourceDao(),
                database.learningContentDao(),
                database.quizQuestionDao(),
                database.quizAttemptDao(),
                executor);
        flashcardRepository = new FlashcardRepository(
                database.flashcardDao(),
                database.flashcardReviewDao(),
                database.flashcardScheduleDao(),
                executor);
        tutorRepository = new TutorRepository(
                database.tutorConversationDao(),
                database.tutorMessageDao(),
                executor);
        authRepository = new AuthRepository(executor);
    }

    /** Called once from {@code AiLearnApp.onCreate()}. */
    public static void init(@NonNull Context context) {
        if (instance == null) {
            synchronized (ServiceLocator.class) {
                if (instance == null) {
                    instance = new ServiceLocator(context.getApplicationContext());
                }
            }
        }
    }

    public static ServiceLocator get() {
        ServiceLocator local = instance;
        if (local == null) {
            throw new IllegalStateException("ServiceLocator.init(context) must be called first");
        }
        return local;
    }

    public AppDatabase getDatabase() {
        return database;
    }

    public ExecutorService getExecutor() {
        return executor;
    }

    public ApiService getApiService() {
        return apiService;
    }

    public UserRepository getUserRepository() {
        return userRepository;
    }

    public LearningRepository getLearningRepository() {
        return learningRepository;
    }

    public FlashcardRepository getFlashcardRepository() {
        return flashcardRepository;
    }

    public TutorRepository getTutorRepository() {
        return tutorRepository;
    }

    public AuthRepository getAuthRepository() {
        return authRepository;
    }
}
