package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.LearningRoadmap;

import java.util.List;

@Dao
public interface LearningRoadmapDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(LearningRoadmap roadmap);

    @Update
    void update(LearningRoadmap roadmap);

    @Delete
    void delete(LearningRoadmap roadmap);

    @Query("SELECT * FROM learning_roadmaps WHERE id = :roadmapId")
    LiveData<LearningRoadmap> getById(long roadmapId);

    @Query("SELECT * FROM learning_roadmaps WHERE userId = :userId ORDER BY updatedAt DESC")
    LiveData<List<LearningRoadmap>> getByUserId(String userId);

    @Query("SELECT * FROM learning_roadmaps WHERE userId = :userId AND topicId = :topicId LIMIT 1")
    LearningRoadmap getByUserAndTopicSync(String userId, long topicId);

    @Query("DELETE FROM learning_roadmaps")
    void deleteAll();
}
