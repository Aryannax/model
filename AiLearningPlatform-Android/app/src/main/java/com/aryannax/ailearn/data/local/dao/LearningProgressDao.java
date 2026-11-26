package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.LearningProgress;

import java.util.List;

@Dao
public interface LearningProgressDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LearningProgress progress);

    @Update
    void update(LearningProgress progress);

    @Delete
    void delete(LearningProgress progress);

    @Query("SELECT * FROM learning_progress WHERE id = :progressId")
    LiveData<LearningProgress> getById(long progressId);

    @Query("SELECT * FROM learning_progress WHERE userId = :userId AND contentId = :contentId LIMIT 1")
    LearningProgress getByUserAndContentSync(String userId, long contentId);

    @Query("SELECT * FROM learning_progress WHERE userId = :userId ORDER BY lastAccessedAt DESC")
    LiveData<List<LearningProgress>> getByUserId(String userId);

    @Query("DELETE FROM learning_progress")
    void deleteAll();
}
