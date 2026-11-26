package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** A chapter inside a {@link Subject}. */
@Entity(
        tableName = "chapters",
        foreignKeys = @ForeignKey(
                entity = Subject.class,
                parentColumns = "id",
                childColumns = "subjectId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("subjectId")})
public class Chapter {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long subjectId;

    public String title;
    public String description;
    public int sortOrder;
    public long createdAt;
    public long updatedAt;
}
