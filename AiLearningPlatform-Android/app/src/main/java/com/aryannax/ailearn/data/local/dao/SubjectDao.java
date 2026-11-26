package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.Subject;

import java.util.List;

@Dao
public interface SubjectDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(Subject subject);

    @Update
    void update(Subject subject);

    @Delete
    void delete(Subject subject);

    @Query("SELECT * FROM subjects WHERE id = :subjectId")
    LiveData<Subject> getById(long subjectId);

    @Query("SELECT * FROM subjects ORDER BY sortOrder ASC, name ASC")
    LiveData<List<Subject>> getAll();

    @Query("SELECT * FROM subjects ORDER BY sortOrder ASC, name ASC")
    List<Subject> getAllSync();

    @Query("DELETE FROM subjects")
    void deleteAll();
}
