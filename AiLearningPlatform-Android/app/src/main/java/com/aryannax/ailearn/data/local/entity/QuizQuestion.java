package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.util.List;

/** A single multiple-choice question for a topic. */
@Entity(
        tableName = "quiz_questions",
        foreignKeys = @ForeignKey(
                entity = Topic.class,
                parentColumns = "id",
                childColumns = "topicId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("topicId")})
public class QuizQuestion {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long topicId;

    public String questionText;

    /** Answer options (stored as JSON via {@code Converters}). */
    public List<String> options;

    /** Index into {@link #options} (0-based). */
    public int correctAnswerIndex;

    public String explanation;
    public int difficultyLevel;
    public int sortOrder;
    public long createdAt;
}
