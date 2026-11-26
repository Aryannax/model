package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.QuizQuestion;

import java.util.List;

@Dao
public interface QuizQuestionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(QuizQuestion question);

    @Update
    void update(QuizQuestion question);

    @Delete
    void delete(QuizQuestion question);

    @Query("SELECT * FROM quiz_questions WHERE id = :questionId")
    LiveData<QuizQuestion> getById(long questionId);

    @Query("SELECT * FROM quiz_questions WHERE topicId = :topicId ORDER BY sortOrder ASC")
    LiveData<List<QuizQuestion>> getByTopicId(long topicId);

    @Query("SELECT * FROM quiz_questions WHERE topicId = :topicId ORDER BY sortOrder ASC")
    List<QuizQuestion> getByTopicIdSync(long topicId);

    @Query("DELETE FROM quiz_questions")
    void deleteAll();
}
