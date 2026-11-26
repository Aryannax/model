package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.FlashcardSchedule;

import java.util.List;

@Dao
public interface FlashcardScheduleDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FlashcardSchedule schedule);

    @Update
    void update(FlashcardSchedule schedule);

    @Query("SELECT * FROM flashcard_schedules WHERE cardId = :cardId AND userId = :userId")
    LiveData<FlashcardSchedule> getByCardAndUser(long cardId, String userId);

    @Query("SELECT * FROM flashcard_schedules WHERE cardId = :cardId AND userId = :userId")
    FlashcardSchedule getByCardAndUserSync(long cardId, String userId);

    @Query("SELECT * FROM flashcard_schedules WHERE userId = :userId AND isSuspended = 0 AND dueAt <= :now ORDER BY dueAt ASC")
    List<FlashcardSchedule> getDueNowSync(String userId, long now);

    @Query("DELETE FROM flashcard_schedules")
    void deleteAll();
}
