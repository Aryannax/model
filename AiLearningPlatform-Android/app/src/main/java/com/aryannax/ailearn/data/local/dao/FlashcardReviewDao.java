package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.aryannax.ailearn.data.local.entity.FlashcardReview;

import java.util.List;

@Dao
public interface FlashcardReviewDao {

    /** Reviews are immutable events — insert only, never update/delete individually. */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FlashcardReview review);

    @Query("SELECT * FROM flashcard_reviews WHERE id = :reviewId")
    LiveData<FlashcardReview> getById(long reviewId);

    @Query("SELECT * FROM flashcard_reviews WHERE cardId = :cardId ORDER BY reviewedAt DESC")
    LiveData<List<FlashcardReview>> getByCardId(long cardId);

    @Query("SELECT * FROM flashcard_reviews WHERE userId = :userId ORDER BY reviewedAt DESC")
    LiveData<List<FlashcardReview>> getByUserId(String userId);

    @Query("DELETE FROM flashcard_reviews")
    void deleteAll();
}
