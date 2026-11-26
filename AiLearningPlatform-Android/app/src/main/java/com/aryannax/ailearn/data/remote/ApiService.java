package com.aryannax.ailearn.data.remote;

/**
 * Retrofit service for the Node.js/Express AI proxy backend (Option B).
 *
 * <p><b>Phase 1 status: placeholder interface.</b> No endpoints are defined yet —
 * AI endpoints (chat, roadmap generation, YouTube search) are added in Phase 6.
 * The Android app NEVER talks to Gemini/YouTube directly and must never contain
 * those API keys; it only calls this authenticated proxy.
 *
 * <p>Base URL comes from {@code BuildConfig.AI_PROXY_BASE_URL}, which is read
 * from {@code local.properties} (key {@code ai.proxy.base.url}).
 */
public interface ApiService {
    // Phase 6 will add e.g.:
    //   @POST("ai/tutor/chat") Call<TutorChatResponse> chat(@Body TutorChatRequest request);
    //   @POST("ai/roadmap")    Call<RoadmapResponse> generateRoadmap(@Body RoadmapRequest request);
}
