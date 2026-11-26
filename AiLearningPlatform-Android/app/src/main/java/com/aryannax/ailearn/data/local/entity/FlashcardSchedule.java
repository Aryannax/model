package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/**
 * Current spaced-repetition state for one (card, user) pair.
 * Composite primary key: a schedule row exists only once per pair.
 */
@Entity(
        tableName = "flashcard_schedules",
        primaryKeys = {"cardId", "userId"},
        foreignKeys = {
                @ForeignKey(
                        entity = Flashcard.class,
                        parentColumns = "id",
                        childColumns = "cardId",
                        onDelete = ForeignKey.CASCADE),
                @ForeignKey(
                        entity = User.class,
                        parentColumns = "id",
                        childColumns = "userId",
                        onDelete = ForeignKey.CASCADE)},
        indices = {@Index("userId"), @Index("dueAt")})
public class FlashcardSchedule {

    public long cardId;
    public String userId;

    /** Epoch millis when the card is next due. */
    public long dueAt;

    public int intervalDays;
    public double easeFactor;
    public int repetitions;
    public int lapses;

    /** Nullable: null until the first review. */
    public Long lastReviewedAt;

    public boolean isSuspended;
}
