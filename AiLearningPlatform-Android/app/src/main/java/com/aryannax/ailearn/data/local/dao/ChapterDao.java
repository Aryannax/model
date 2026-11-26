package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.Chapter;

import java.util.List;

@Dao
public interface ChapterDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Chapter chapter);

    @Update
    void update(Chapter chapter);

    @Delete
    void delete(Chapter chapter);

    @Query("SELECT * FROM chapters WHERE id = :chapterId")
    LiveData<Chapter> getById(long chapterId);

    @Query("SELECT * FROM chapters WHERE subjectId = :subjectId ORDER BY sortOrder ASC")
    LiveData<List<Chapter>> getBySubjectId(long subjectId);

    @Query("SELECT * FROM chapters WHERE subjectId = :subjectId ORDER BY sortOrder ASC")
    List<Chapter> getBySubjectIdSync(long subjectId);

    @Query("DELETE FROM chapters")
    void deleteAll();
}
