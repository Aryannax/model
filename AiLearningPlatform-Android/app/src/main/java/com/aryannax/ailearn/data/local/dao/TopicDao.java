package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.Topic;

import java.util.List;

@Dao
public interface TopicDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Topic topic);

    @Update
    void update(Topic topic);

    @Delete
    void delete(Topic topic);

    @Query("SELECT * FROM topics WHERE id = :topicId")
    LiveData<Topic> getById(long topicId);

    @Query("SELECT * FROM topics WHERE chapterId = :chapterId ORDER BY sortOrder ASC")
    LiveData<List<Topic>> getByChapterId(long chapterId);

    @Query("SELECT * FROM topics WHERE chapterId = :chapterId ORDER BY sortOrder ASC")
    List<Topic> getByChapterIdSync(long chapterId);

    @Query("DELETE FROM topics")
    void deleteAll();
}
