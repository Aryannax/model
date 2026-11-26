package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** A single message inside a {@link TutorConversation}. */
@Entity(
        tableName = "tutor_messages",
        foreignKeys = @ForeignKey(
                entity = TutorConversation.class,
                parentColumns = "id",
                childColumns = "conversationId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("conversationId")})
public class TutorMessage {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long conversationId;

    /** {@code USER} or {@code ASSISTANT}. */
    public String role;

    public String content;

    /** Optional: token count reported by the backend proxy. */
    public Integer tokenCount;

    public boolean isRead;
    public long createdAt;
}
