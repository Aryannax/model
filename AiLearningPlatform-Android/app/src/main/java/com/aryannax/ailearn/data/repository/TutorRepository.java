package com.aryannax.ailearn.data.repository;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;

import com.aryannax.ailearn.data.local.dao.TutorConversationDao;
import com.aryannax.ailearn.data.local.dao.TutorMessageDao;
import com.aryannax.ailearn.data.local.entity.TutorConversation;
import com.aryannax.ailearn.data.local.entity.TutorMessage;

import java.util.List;
import java.util.concurrent.ExecutorService;

/**
 * Placeholder repository for AI tutor chats (Phase 1).
 *
 * <p>Local conversation history reads are wired; message sending goes through
 * the backend proxy and lands in Phase 6.
 */
public class TutorRepository {

    private final TutorConversationDao conversationDao;
    private final TutorMessageDao messageDao;
    private final ExecutorService executor;

    public TutorRepository(@NonNull TutorConversationDao conversationDao,
                           @NonNull TutorMessageDao messageDao,
                           @NonNull ExecutorService executor) {
        this.conversationDao = conversationDao;
        this.messageDao = messageDao;
        this.executor = executor;
    }

    public LiveData<List<TutorConversation>> getConversations(String userId) {
        return conversationDao.getByUserId(userId);
    }

    public LiveData<List<TutorMessage>> getMessages(long conversationId) {
        return messageDao.getByConversationId(conversationId);
    }

    /** Phase 6: persist a locally-cached exchange. */
    public void saveMessage(@NonNull TutorMessage message) {
        executor.execute(() -> messageDao.insert(message));
    }
}
