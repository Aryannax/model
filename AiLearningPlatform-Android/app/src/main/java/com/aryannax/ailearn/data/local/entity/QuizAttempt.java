package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** One completed (or abandoned) quiz run by a user on a topic. */
@Entity(
        tableName = "quiz_attempts",
        foreignKeys = {
                @ForeignKey(
                        entity = User.class,
                        parentColumns = "id",
                        childColumns = "userId",
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(
                        entity = Topic.class,
                        parentColumns = "id",
                        childColumns = "topicId",
                        onDelete = ForeignKey.CASCADE)},
        indices = {@Index("userId"), @Index("topicId")})
public class QuizAttempt {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String userId;
    public long topicId;

    public int score;
    public int totalQuestions;
    public int correctAnswers;

    public long startedAt;
    public long completedAt;
    public long durationMs;

    /** JSON snapshot of the user's answers at attempt time. */
    public String answersJson;
}
