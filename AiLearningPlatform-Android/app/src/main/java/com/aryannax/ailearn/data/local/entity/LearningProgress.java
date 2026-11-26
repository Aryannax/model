package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** Per-user progress on one learning content item (0–100 %). */
@Entity(
        tableName = "learning_progress",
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
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(
                        entity = LearningContent.class,
                        parentColumns = "id",
                        childColumns = "contentId",
                        onDelete = ForeignKey.CASCADE)},
        indices = {@Index("userId"), @Index("topicId"), @Index("contentId")})
public class LearningProgress {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String userId;
    public long topicId;
    public long contentId;

    /** 0 – 100. */
    public int progressPercent;

    public boolean isCompleted;
    public long secondsSpent;
    public long lastAccessedAt;
    public long updatedAt;
}
