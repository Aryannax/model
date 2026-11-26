package com.aryannax.ailearn.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import com.aryannax.ailearn.data.local.dao.ChapterDao;
import com.aryannax.ailearn.data.local.dao.LearningContentDao;
import com.aryannax.ailearn.data.local.dao.LearningResourceDao;
import com.aryannax.ailearn.data.local.dao.LearningRoadmapDao;
import com.aryannax.ailearn.data.local.dao.QuizAttemptDao;
import com.aryannax.ailearn.data.local.dao.QuizQuestionDao;
import com.aryannax.ailearn.data.local.dao.SubjectDao;
import com.aryannax.ailearn.data.local.dao.TopicDao;
import com.aryannax.ailearn.data.local.entity.Chapter;
import com.aryannax.ailearn.data.local.entity.LearningContent;
import com.aryannax.ailearn.data.local.entity.LearningResource;
import com.aryannax.ailearn.data.local.entity.LearningRoadmap;
import com.aryannax.ailearn.data.local.entity.QuizAttempt;
import com.aryannax.ailearn.data.local.entity.QuizQuestion;
import com.aryannax.ailearn.data.local.entity.Subject;
import com.aryannax.ailearn.data.local.entity.Topic;

import java.util.List;
import java.util.concurrent.ExecutorService;

/**
 * Placeholder repository over the learning content tables (Phase 1).
 *
 * <p>Exposes read paths for the navigation skeleton. Roadmap generation,
 * content caching from Firestore and quiz scoring arrive in Phases 3–4.
 */
public class LearningRepository {

    private final SubjectDao subjectDao;
    private final ChapterDao chapterDao;
    private final TopicDao topicDao;
    private final LearningRoadmapDao roadmapDao;
    private final LearningResourceDao resourceDao;
    private final LearningContentDao contentDao;
    private final QuizQuestionDao questionDao;
    private final QuizAttemptDao attemptDao;
    private final ExecutorService executor;

    public LearningRepository(@NonNull SubjectDao subjectDao,
                              @NonNull ChapterDao chapterDao,
                              @NonNull TopicDao topicDao,
                              @NonNull LearningRoadmapDao roadmapDao,
                              @NonNull LearningResourceDao resourceDao,
                              @NonNull LearningContentDao contentDao,
                              @NonNull QuizQuestionDao questionDao,
                              @NonNull QuizAttemptDao attemptDao,
                              @NonNull ExecutorService executor) {
        this.subjectDao = subjectDao;
        this.chapterDao = chapterDao;
        this.topicDao = topicDao;
        this.roadmapDao = roadmapDao;
        this.resourceDao = resourceDao;
        this.contentDao = contentDao;
        this.questionDao = questionDao;
        this.attemptDao = attemptDao;
        this.executor = executor;
    }

    public LiveData<List<Subject>> getSubjects() {
        return subjectDao.getAll();
    }

    public LiveData<List<Chapter>> getChapters(long subjectId) {
        return chapterDao.getBySubjectId(subjectId);
    }

    public LiveData<List<Topic>> getTopics(long chapterId) {
        return topicDao.getByChapterId(chapterId);
    }

    public LiveData<List<LearningRoadmap>> getRoadmaps(String userId) {
        return roadmapDao.getByUserId(userId);
    }

    public LiveData<List<LearningResource>> getResources(long topicId) {
        return resourceDao.getByTopicId(topicId);
    }

    public LiveData<List<LearningContent>> getContents(long topicId) {
        return contentDao.getByTopicId(topicId);
    }

    public LiveData<List<QuizQuestion>> getQuestions(long topicId) {
        return questionDao.getByTopicId(topicId);
    }

    public LiveData<List<QuizAttempt>> getAttempts(String userId) {
        return attemptDao.getByUserId(userId);
    }

    /** Phase 3: persist an AI-generated roadmap. */
    public void saveRoadmap(@NonNull LearningRoadmap roadmap) {
        executor.execute(() -> roadmapDao.insert(roadmap));
    }
}
