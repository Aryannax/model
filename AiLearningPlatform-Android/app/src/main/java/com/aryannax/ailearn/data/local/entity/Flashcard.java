package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.util.List;

/** One spaced-repetition flashcard (front/back) owned by a user for a topic. */
@Entity(
        tableName = "flashcards",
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
public class Flashcard {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String userId;
    public long topicId;

    public String front;
    public String back;

    /** Optional hint shown after an incorrect recall. */
    public String hint;

    /** Free-form tags stored as JSON via {@code Converters}. */
    public List<String> tags;

    public int difficultyLevel;
    public boolean isActive;

    public long createdAt;
    public long updatedAt;
}
