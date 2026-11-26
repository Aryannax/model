package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.Flashcard;

import java.util.List;

@Dao
public interface FlashcardDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Flashcard card);

    @Update
    void update(Flashcard card);

    @Delete
    void delete(Flashcard card);

    @Query("SELECT * FROM flashcards WHERE id = :cardId")
    LiveData<Flashcard> getById(long cardId);

    @Query("SELECT * FROM flashcards WHERE userId = :userId AND isActive = 1 ORDER BY updatedAt DESC")
    LiveData<List<Flashcard>> getActiveByUserId(String userId);

    @Query("SELECT * FROM flashcards WHERE userId = :userId AND topicId = :topicId AND isActive = 1")
    List<Flashcard> getActiveByUserAndTopicSync(String userId, long topicId);

    @Query("DELETE FROM flashcards")
    void deleteAll();
}
