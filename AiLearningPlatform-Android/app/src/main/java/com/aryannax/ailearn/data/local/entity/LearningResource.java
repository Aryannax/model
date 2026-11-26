package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** External resource attached to a topic (YouTube video, article, PDF …). */
@Entity(
        tableName = "learning_resources",
        foreignKeys = @ForeignKey(
                entity = Topic.class,
                parentColumns = "id",
                childColumns = "topicId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("topicId")})
public class LearningResource {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long topicId;

    /** {@code VIDEO}, {@code ARTICLE}, {@code PDF}, {@code LINK}. */
    public String type;

    public String title;
    public String url;

    /** Source provider, e.g. {@code youtube}. */
    public String source;

    /** Provider-specific id, e.g. the YouTube video id. */
    public String sourceId;

    public String description;
    public long durationSeconds;
    public int sortOrder;
    public long createdAt;
}
