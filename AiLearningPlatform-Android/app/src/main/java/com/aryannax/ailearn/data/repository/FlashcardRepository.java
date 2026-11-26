package com.aryannax.ailearn.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import com.aryannax.ailearn.data.local.dao.FlashcardDao;
import com.aryannax.ailearn.data.local.dao.FlashcardReviewDao;
import com.aryannax.ailearn.data.local.dao.FlashcardScheduleDao;
import com.aryannax.ailearn.data.local.entity.Flashcard;
import com.aryannax.ailearn.data.local.entity.FlashcardReview;
import com.aryannax.ailearn.data.local.entity.FlashcardSchedule;

import java.util.List;
import java.util.concurrent.ExecutorService;

/**
 * Placeholder repository for flashcards (Phase 1).
 *
 * <p>Reading decks is wired to Room; the SM-2 review scheduler and Firestore
 * sync are implemented in Phase 5.
 */
public class FlashcardRepository {

    private final FlashcardDao flashcardDao;
    private final FlashcardReviewDao reviewDao;
    private final FlashcardScheduleDao scheduleDao;
    private final ExecutorService executor;

    public FlashcardRepository(@NonNull FlashcardDao flashcardDao,
                               @NonNull FlashcardReviewDao reviewDao,
                               @NonNull FlashcardScheduleDao scheduleDao,
                               @NonNull ExecutorService executor) {
        this.flashcardDao = flashcardDao;
        this.reviewDao = reviewDao;
        this.scheduleDao = scheduleDao;
        this.executor = executor;
    }

    public LiveData<List<Flashcard>> getActiveCards(String userId) {
        return flashcardDao.getActiveByUserId(userId);
    }

    public LiveData<List<FlashcardReview>> getReviews(long cardId) {
        return reviewDao.getByCardId(cardId);
    }

    public LiveData<FlashcardSchedule> getSchedule(long cardId, String userId) {
        return scheduleDao.getByCardAndUser(cardId, userId);
    }

    /** Phase 5: record a review and advance the SM-2 schedule. */
    public void recordReview(@NonNull FlashcardReview review,
                             @NonNull FlashcardSchedule updatedSchedule) {
        executor.execute(() -> {
            reviewDao.insert(review);
            scheduleDao.update(updatedSchedule);
        });
    }
}
