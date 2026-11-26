package com.aryannax.ailearn.data.remote;

import androidx.annotation.NonNull;

import com.aryannax.ailearn.BuildConfig;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Builds the single Retrofit/OkHttp stack used by {@code ServiceLocator}.
 *
 * <p>Logging is verbose in debug builds only. Timeouts are generous because
 * AI proxy calls (Phase 6) can take several seconds.
 */
public final class NetworkClient {

    private static final long CONNECT_TIMEOUT_SEC = 15;
    private static final long READ_TIMEOUT_SEC = 60;
    private static final long WRITE_TIMEOUT_SEC = 60;

    private static volatile Retrofit retrofit;
    private static volatile ApiService apiService;

    private NetworkClient() {
    }

    @NonNull
    public static ApiService createApiService() {
        ApiService local = apiService;
        if (local == null) {
            synchronized (NetworkClient.class) {
                local = apiService;
                if (local == null) {
                    local = getRetrofit().create(ApiService.class);
                    apiService = local;
                }
            }
        }
        return local;
    }

    @NonNull
    private static Retrofit getRetrofit() {
        Retrofit local = retrofit;
        if (local == null) {
            synchronized (NetworkClient.class) {
                local = retrofit;
                if (local == null) {
                    local = new Retrofit.Builder()
                            .baseUrl(BuildConfig.AI_PROXY_BASE_URL)
                            .client(buildClient())
                            .addConverterFactory(GsonConverterFactory.create())
                            .build();
                    retrofit = local;
                }
            }
        }
        return local;
    }

    @NonNull
    private static OkHttpClient buildClient() {
        HttpLoggingInterceptor logging = new HttpLoggingInterceptor();
        logging.setLevel(BuildConfig.DEBUG
                ? HttpLoggingInterceptor.Level.BODY
                : HttpLoggingInterceptor.Level.NONE);

        return new OkHttpClient.Builder()
                .connectTimeout(CONNECT_TIMEOUT_SEC, TimeUnit.SECONDS)
                .readTimeout(READ_TIMEOUT_SEC, TimeUnit.SECONDS)
                .writeTimeout(WRITE_TIMEOUT_SEC, TimeUnit.SECONDS)
                .addInterceptor(logging)
                .build();
    }
}
