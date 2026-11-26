package com.aryannax.ailearn.data.local.entity;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

/**
 * Local mirror of the app user. Primary key is the Firebase Auth UID (String),
 * so the Room row stays aligned with the Firestore {@code users} document.
 */
@Entity(tableName = "users")
public class User {

    /** Firebase Auth UID. */
    @PrimaryKey
    @NonNull
    public String id;

    public String email;
    public String displayName;
    public String photoUrl;

    /** {@code STUDENT} or {@code ADMIN}. */
    public String role;

    public boolean onboardingCompleted;
    public long createdAt;
    public long updatedAt;
}
