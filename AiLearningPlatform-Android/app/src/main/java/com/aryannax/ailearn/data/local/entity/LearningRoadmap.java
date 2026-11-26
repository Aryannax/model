package com.aryannax.ailearn.data.local.entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * AI-generated step plan for one user + topic.
 * One roadmap per (user, topic) — enforced by a unique index.
 */
@Entity(
        tableName = "learning_roadmaps",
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
        indices = {
                @Index("userId"),
                @Index("topicId"),
                @Index(value = {"userId", "topicId"}, unique = true)})
public class LearningRoadmap {

    @PrimaryKey(autoGenerate = true)
    public long id;

    @NonNull
    public String userId;

    public long topicId;

    /** {@code NOT_STARTED}, {@code IN_PROGRESS}, {@code COMPLETED}. */
    public String status;

    public int currentStep;
    public int totalSteps;

    public long generatedAt;

    /** Nullable: set when the roadmap is completed. */
    @ColumnInfo(name = "completedAt")
    public Long completedAt;

    public long createdAt;
    public long updatedAt;
}
