package com.aryannax.ailearn.data.local.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import com.aryannax.ailearn.data.local.entity.User;

import java.util.List;

@Dao
public interface UserDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(User user);

    @Update
    void update(User user);

    @Delete
    void delete(User user);

    @Query("SELECT * FROM users WHERE id = :userId")
    LiveData<User> getById(String userId);

    @Query("SELECT * FROM users WHERE id = :userId")
    User getByIdSync(String userId);

    @Query("SELECT * FROM users ORDER BY displayName ASC")
    LiveData<List<User>> getAll();

    @Query("DELETE FROM users")
    void deleteAll();
}
