package com.aryannax.ailearn.data.local;

import androidx.room.TypeConverter;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.List;

/**
 * Room type converters for columns that persist structured values as JSON
 * (Room has no native list column type).
 */
public final class Converters {

    private static final Gson GSON = new Gson();
    private static final Type STRING_LIST = new TypeToken<List<String>>() {}.getType();

    private Converters() {
    }

    @TypeConverter
    public static List<String> fromStringList(String json) {
        if (json == null || json.isEmpty()) {
            return null;
        }
        return GSON.fromJson(json, STRING_LIST);
    }

    @TypeConverter
    public static String fromListToString(List<String> list) {
        if (list == null) {
            return null;
        }
        return GSON.toJson(list);
    }
}
