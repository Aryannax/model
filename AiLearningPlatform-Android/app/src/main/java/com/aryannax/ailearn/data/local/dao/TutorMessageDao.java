package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.aryannax.ailearn.data.local.entity.TutorMessage;

import java.util.List;

@Dao
public interface TutorMessageDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(TutorMessage message);

    @Query("SELECT * FROM tutor_messages WHERE id = :messageId")
    LiveData<TutorMessage> getById(long messageId);

    @Query("SELECT * FROM tutor_messages WHERE conversationId = :conversationId ORDER BY createdAt ASC")
    LiveData<List<TutorMessage>> getByConversationId(long conversationId);

    @Query("SELECT * FROM tutor_messages WHERE conversationId = :conversationId ORDER BY createdAt ASC")
    List<TutorMessage> getByConversationIdSync(long conversationId);

    @Query("DELETE FROM tutor_messages")
    void deleteAll();
}
