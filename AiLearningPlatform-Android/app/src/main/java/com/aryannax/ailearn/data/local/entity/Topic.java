package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** A study topic inside a {@link Chapter} — the unit of learning/quiz/flashcards. */
@Entity(
        tableName = "topics",
        foreignKeys = @ForeignKey(
                entity = Chapter.class,
                parentColumns = "id",
                childColumns = "chapterId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("chapterId")})
public class Topic {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long chapterId;

    public String title;
    public String description;
    public int sortOrder;

    /** 1 = beginner … 3 = advanced. */
    public int difficultyLevel;
    public int estimatedMinutes;

    public long createdAt;
    public long updatedAt;
}
