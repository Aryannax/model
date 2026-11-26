package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** One AI-tutor chat session for a user (optionally bound to a topic). */
@Entity(
        tableName = "tutor_conversations",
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
                        onDelete = ForeignKey.SET_NULL)},
        indices = {@Index("userId"), @Index("topicId")})
public class TutorConversation {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String userId;

    /** Nullable: general conversations are not topic-bound. */
    public Long topicId;

    public String title;
    public int messageCount;
    public long createdAt;
    public long updatedAt;
}
