package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.QuizAttempt;

import java.util.List;

@Dao
public interface QuizAttemptDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(QuizAttempt attempt);

    @Update
    void update(QuizAttempt attempt);

    @Delete
    void delete(QuizAttempt attempt);

    @Query("SELECT * FROM quiz_attempts WHERE id = :attemptId")
    LiveData<QuizAttempt> getById(long attemptId);

    @Query("SELECT * FROM quiz_attempts WHERE userId = :userId ORDER BY startedAt DESC")
    LiveData<List<QuizAttempt>> getByUserId(String userId);

    @Query("SELECT * FROM quiz_attempts WHERE userId = :userId AND topicId = :topicId ORDER BY startedAt DESC")
    List<QuizAttempt> getByUserAndTopicSync(String userId, long topicId);

    @Query("DELETE FROM quiz_attempts")
    void deleteAll();
}
