package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.LearningContent;

import java.util.List;

@Dao
public interface LearningContentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LearningContent content);

    @Update
    void update(LearningContent content);

    @Delete
    void delete(LearningContent content);

    @Query("SELECT * FROM learning_contents WHERE id = :contentId")
    LiveData<LearningContent> getById(long contentId);

    @Query("SELECT * FROM learning_contents WHERE topicId = :topicId ORDER BY sortOrder ASC")
    LiveData<List<LearningContent>> getByTopicId(long topicId);

    @Query("DELETE FROM learning_contents")
    void deleteAll();
}
