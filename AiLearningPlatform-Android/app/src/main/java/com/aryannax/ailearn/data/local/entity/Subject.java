package com.aryannax.ailearn.data.local.entity;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

/** Top-level learning subject (e.g. Mathematics, Physics). */
@Entity(tableName = "subjects", indices = {@Index("name")})
public class Subject {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public String name;
    public String description;

    /** Hex colour used by the UI, e.g. ``#6750A4``. */
    public String colorHex;
    public String icon;

    public int sortOrder;
    public boolean isBuiltIn;
    public long createdAt;
    public long updatedAt;
}
