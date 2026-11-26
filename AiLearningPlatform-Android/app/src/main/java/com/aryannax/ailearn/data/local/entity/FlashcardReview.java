package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** Immutable review event — one row per grade given to a flashcard. */
@Entity(
        tableName = "flashcard_reviews",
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
        indices = {@Index("cardId"), @Index("userId")})
public class FlashcardReview {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long cardId;
    public String userId;

    public long reviewedAt;

    /** SM-2 grade: 0 = blackout … 3 = easy. */
    public int rating;

    public int previousIntervalDays;
    public int newIntervalDays;
    public double easeFactor;
    public int repetitions;
}
