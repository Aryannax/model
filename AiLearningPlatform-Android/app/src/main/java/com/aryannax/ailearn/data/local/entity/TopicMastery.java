package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;

/**
 * Aggregate mastery score for one (user, topic) pair.
 * Composite primary key — no surrogate id.
 */
@Entity(
        tableName = "topic_mastery",
        primaryKeys = {"userId", "topicId"},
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
        indices = {@Index("topicId")})
public class TopicMastery {

    public String userId;
    public long topicId;

    /** 0.0 – 100.0. */
    public double masteryLevel;

    public int correctAnswers;
    public int totalAnswers;

    public long lastAssessedAt;
    public long updatedAt;
}
