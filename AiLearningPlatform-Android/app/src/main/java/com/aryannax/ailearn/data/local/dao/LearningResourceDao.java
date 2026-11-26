package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.LearningResource;

import java.util.List;

@Dao
public interface LearningResourceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LearningResource resource);

    @Update
    void update(LearningResource resource);

    @Delete
    void delete(LearningResource resource);

    @Query("SELECT * FROM learning_resources WHERE id = :resourceId")
    LiveData<LearningResource> getById(long resourceId);

    @Query("SELECT * FROM learning_resources WHERE topicId = :topicId ORDER BY sortOrder ASC")
    LiveData<List<LearningResource>> getByTopicId(long topicId);

    @Query("DELETE FROM learning_resources")
    void deleteAll();
}
