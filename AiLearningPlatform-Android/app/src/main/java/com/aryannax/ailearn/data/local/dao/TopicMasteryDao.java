package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.TopicMastery;

import java.util.List;

@Dao
public interface TopicMasteryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(TopicMastery mastery);

    @Update
    void update(TopicMastery mastery);

    @Query("SELECT * FROM topic_mastery WHERE userId = :userId AND topicId = :topicId")
    LiveData<TopicMastery> getByUserAndTopic(String userId, long topicId);

    @Query("SELECT * FROM topic_mastery WHERE userId = :userId AND topicId = :topicId")
    TopicMastery getByUserAndTopicSync(String userId, long topicId);

    @Query("SELECT * FROM topic_mastery WHERE userId = :userId ORDER BY updatedAt DESC")
    LiveData<List<TopicMastery>> getByUserId(String userId);

    @Query("DELETE FROM topic_mastery")
    void deleteAll();
}
