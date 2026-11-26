package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * Append-only log of study events (read, quiz, flashcard review, tutor chat …)
 * used by the dashboard statistics.
 */
@Entity(
        tableName = "study_activities",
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
                        onDelete = ForeignKey.SET_NULL),
                @ForeignKey(
                        entity = Subject.class,
                        parentColumns = "id",
                        childColumns = "subjectId",
                        onDelete = ForeignKey.SET_NULL)},
        indices = {@Index("userId"), @Index("topicId"), @Index("subjectId")})
public class StudyActivity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String userId;

    /** {@code READ}, {@code QUIZ}, {@code FLASHCARD}, {@code TUTOR}. */
    public String activityType;

    /** Nullable context — not every activity is topic/subject bound. */
    public Long topicId;
    public Long subjectId;

    public long durationSeconds;
    public long performedAt;
    public String summary;
}
