package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.aryannax.ailearn.data.local.entity.StudyActivity;

import java.util.List;

@Dao
public interface StudyActivityDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(StudyActivity activity);

    @Query("SELECT * FROM study_activities WHERE id = :activityId")
    LiveData<StudyActivity> getById(long activityId);

    @Query("SELECT * FROM study_activities WHERE userId = :userId ORDER BY performedAt DESC")
    LiveData<List<StudyActivity>> getByUserId(String userId);

    @Query("SELECT * FROM study_activities WHERE userId = :userId AND performedAt >= :since ORDER BY performedAt DESC")
    List<StudyActivity> getByUserSinceSync(String userId, long since);

    @Query("DELETE FROM study_activities")
    void deleteAll();
}
