package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** Generated learning content (lesson text, summary …) for a topic. */
@Entity(
        tableName = "learning_contents",
        foreignKeys = @ForeignKey(
                entity = Topic.class,
                parentColumns = "id",
                childColumns = "topicId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("topicId")})
public class LearningContent {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long topicId;

    /** {@code LESSON}, {@code SUMMARY}, {@code TRANSCRIPT}. */
    public String type;

    public String title;
    public String body;

    /** Optional media attachment (image/audio URL). */
    public String mediaUrl;

    public int sortOrder;

    /** Bumped whenever the generated body is replaced. */
    public int version;

    public long createdAt;
    public long updatedAt;
}
