package com.aryannax.ailearn.data.local;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import com.aryannax.ailearn.data.local.dao.ChapterDao;
import com.aryannax.ailearn.data.local.dao.FlashcardDao;
import com.aryannax.ailearn.data.local.dao.FlashcardReviewDao;
import com.aryannax.ailearn.data.local.dao.FlashcardScheduleDao;
import com.aryannax.ailearn.data.local.dao.LearningContentDao;
import com.aryannax.ailearn.data.local.dao.LearningProgressDao;
import com.aryannax.ailearn.data.local.dao.LearningResourceDao;
import com.aryannax.ailearn.data.local.dao.LearningRoadmapDao;
import com.aryannax.ailearn.data.local.dao.QuizAttemptDao;
import com.aryannax.ailearn.data.local.dao.QuizQuestionDao;
import com.aryannax.ailearn.data.local.dao.StudyActivityDao;
import com.aryannax.ailearn.data.local.dao.SubjectDao;
import com.aryannax.ailearn.data.local.dao.TopicDao;
import com.aryannax.ailearn.data.local.dao.TopicMasteryDao;
import com.aryannax.ailearn.data.local.dao.TutorConversationDao;
import com.aryannax.ailearn.data.local.dao.TutorMessageDao;
import com.aryannax.ailearn.data.local.dao.UserDao;
import com.aryannax.ailearn.data.local.entity.Chapter;
import com.aryannax.ailearn.data.local.entity.Flashcard;
import com.aryannax.ailearn.data.local.entity.FlashcardReview;
import com.aryannax.ailearn.data.local.entity.FlashcardSchedule;
import com.aryannax.ailearn.data.local.entity.LearningContent;
import com.aryannax.ailearn.data.local.entity.LearningProgress;
import com.aryannax.ailearn.data.local.entity.LearningResource;
import com.aryannax.ailearn.data.local.entity.LearningRoadmap;
import com.aryannax.ailearn.data.local.entity.QuizAttempt;
import com.aryannax.ailearn.data.local.entity.QuizQuestion;
import com.aryannax.ailearn.data.local.entity.StudyActivity;
import com.aryannax.ailearn.data.local.entity.Subject;
import com.aryannax.ailearn.data.local.entity.Topic;
import com.aryannax.ailearn.data.local.entity.TopicMastery;
import com.aryannax.ailearn.data.local.entity.TutorConversation;
import com.aryannax.ailearn.data.local.entity.TutorMessage;
import com.aryannax.ailearn.data.local.entity.User;

/**
 * Room database — schema version 1.
 *
 * <p>All 17 planned entities are registered here. Schema export is enabled
 * ({@code exportSchema = true}) and written to {@code app/schemas/} by the
 * annotation processor so future migrations can be validated against v1.
 */
@Database(
        entities = {
                User.class,
                Subject.class,
                Chapter.class,
                Topic.class,
                LearningRoadmap.class,
                LearningResource.class,
                LearningContent.class,
                QuizQuestion.class,
                QuizAttempt.class,
                Flashcard.class,
                FlashcardReview.class,
                FlashcardSchedule.class,
                TopicMastery.class,
                LearningProgress.class,
                TutorConversation.class,
                TutorMessage.class,
                StudyActivity.class
        },
        version = 1,
        exportSchema = true)
@TypeConverters(Converters.class)
public abstract class AppDatabase extends RoomDatabase {

    private static final String DATABASE_NAME = "ai_learning.db";

    private static volatile AppDatabase instance;

    public static AppDatabase getInstance(@NonNull Context context) {
        if (instance == null) {
            synchronized (AppDatabase.class) {
                if (instance == null) {
                    instance = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    DATABASE_NAME)
                            .build();
                }
            }
        }
        return instance;
    }

    // --- DAOs ---
    public abstract UserDao userDao();
    public abstract SubjectDao subjectDao();
    public abstract ChapterDao chapterDao();
    public abstract TopicDao topicDao();
    public abstract LearningRoadmapDao learningRoadmapDao();
    public abstract LearningResourceDao learningResourceDao();
    public abstract LearningContentDao learningContentDao();
    public abstract QuizQuestionDao quizQuestionDao();
    public abstract QuizAttemptDao quizAttemptDao();
    public abstract FlashcardDao flashcardDao();
    public abstract FlashcardReviewDao flashcardReviewDao();
    public abstract FlashcardScheduleDao flashcardScheduleDao();
    public abstract TopicMasteryDao topicMasteryDao();
    public abstract LearningProgressDao learningProgressDao();
    public abstract TutorConversationDao tutorConversationDao();
    public abstract TutorMessageDao tutorMessageDao();
    public abstract StudyActivityDao studyActivityDao();
}
