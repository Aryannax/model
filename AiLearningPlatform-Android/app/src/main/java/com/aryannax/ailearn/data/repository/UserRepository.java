package com.aryannax.ailearn.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import com.aryannax.ailearn.data.local.dao.UserDao;
import com.aryannax.ailearn.data.local.entity.User;

import java.util.List;
import java.util.concurrent.ExecutorService;

/**
 * Placeholder repository for {@link User} data (Phase 1).
 *
 * <p>Reads are wired to Room; write-side sync with Firestore and profile
 * editing are implemented in Phase 2. All DB work runs on the shared
 * {@link ExecutorService} — never on the main thread.
 */
public class UserRepository {

    private final UserDao userDao;
    private final ExecutorService executor;

    public UserRepository(@NonNull UserDao userDao, @NonNull ExecutorService executor) {
        this.userDao = userDao;
        this.executor = executor;
    }

    public LiveData<User> getUser(String userId) {
        return userDao.getById(userId);
    }

    public LiveData<List<User>> getAllUsers() {
        return userDao.getAll();
    }

    /** Phase 2: create/update the local row from the Firebase profile. */
    public void saveUser(@NonNull User user) {
        executor.execute(() -> userDao.insert(user));
    }
}
