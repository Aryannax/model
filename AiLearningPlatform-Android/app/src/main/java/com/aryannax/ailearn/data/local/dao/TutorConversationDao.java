package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.TutorConversation;

import java.util.List;

@Dao
public interface TutorConversationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(TutorConversation conversation);

    @Update
    void update(TutorConversation conversation);

    @Delete
    void delete(TutorConversation conversation);

    @Query("SELECT * FROM tutor_conversations WHERE id = :conversationId")
    LiveData<TutorConversation> getById(long conversationId);

    @Query("SELECT * FROM tutor_conversations WHERE userId = :userId ORDER BY updatedAt DESC")
    LiveData<List<TutorConversation>> getByUserId(String userId);

    @Query("DELETE FROM tutor_conversations")
    void deleteAll();
}
