package com.yunke.auxiliary.http;
public final class SSEClient {
    public static final com.yunke.auxiliary.http.SSEClient$Companion Companion;
    private static final com.google.gson.Gson gson;
    private static final kotlin.Lazy sseClient$delegate;

    public static synthetic okhttp3.OkHttpClient $r8$lambda$yGNvS1xCM-AqJoES0U67tVC6O0Y()
    {
        return com.yunke.auxiliary.http.SSEClient.sseClient_delegate$lambda$1();
    }

    static SSEClient()
    {
        com.yunke.auxiliary.http.SSEClient.Companion = new com.yunke.auxiliary.http.SSEClient$Companion(0);
        com.yunke.auxiliary.http.SSEClient.gson = new com.google.gson.Gson();
        com.yunke.auxiliary.http.SSEClient.sseClient$delegate = kotlin.LazyKt.lazy(new com.yunke.auxiliary.http.SSEClient$$ExternalSyntheticLambda0());
        return;
    }

    public SSEClient()
    {
        return;
    }

    public static final synthetic kotlin.Lazy access$getSseClient$delegate$cp()
    {
        return com.yunke.auxiliary.http.SSEClient.sseClient$delegate;
    }

    public static final synthetic void access$processSSEResponse(com.yunke.auxiliary.http.SSEClient p0, okhttp3.Response p1, com.yunke.auxiliary.http.SSEClient$SSEListener p2)
    {
        p0.processSSEResponse(p1, p2);
        return;
    }

    private final okhttp3.RequestBody getResponseBody(java.util.Map p5)
    {
        String v0_0 = com.yunke.auxiliary.http.SSEClient.gson;
        com.yunke.auxiliary.util.LogUtil.w("CallingViewModel", String.valueOf(v0_0.toJson(p5)));
        if (p5 != null) {
            okhttp3.MediaType v1_0 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
            okhttp3.RequestBody v5_1 = v0_0.toJson(p5);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "toJson(...)");
            return okhttp3.RequestBody.Companion.create(v1_0, v5_1);
        } else {
            return okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("application/json;charset=utf-8"), "");
        }
    }

    private final void processSSEResponse(okhttp3.Response p8, com.yunke.auxiliary.http.SSEClient$SSEListener p9)
    {
        java.io.Closeable v8_1 = p8.body();
        if (v8_1 != null) {
            java.io.Closeable v8_2 = v8_1.source();
            if (v8_2 != null) {
                java.io.Closeable v8_3 = ((java.io.Closeable) v8_2);
                try {
                    Throwable v0_2 = ((okio.BufferedSource) v8_3);
                } catch (Throwable v9_1) {
                    try {
                        throw v9_1;
                    } catch (Throwable v0_0) {
                        kotlin.io.CloseableKt.closeFinally(v8_3, v9_1);
                        throw v0_0;
                    }
                }
                while(true) {
                    String v1_0 = v0_2.readUtf8Line();
                    if (v1_0 == null) {
                        break;
                    }
                    if (!kotlin.text.StringsKt.startsWith$default(v1_0, "data: ", 0, 2, 0)) {
                        if (!kotlin.text.StringsKt.startsWith$default(v1_0, "event: ", 0, 2, 0)) {
                            if (kotlin.text.StringsKt.startsWith$default(v1_0, "id: ", 0, 2, 0)) {
                                String v1_1 = v1_0.substring(4);
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "substring(...)");
                                p9.onId(v1_1);
                            }
                        } else {
                            String v1_2 = v1_0.substring(7);
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "substring(...)");
                            p9.onEvent(v1_2);
                        }
                    } else {
                        String v1_3 = v1_0.substring(6);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "substring(...)");
                        p9.onMessage(v1_3);
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v8_3, 0);
            }
        }
        p9.onClose();
        return;
    }

    private static final okhttp3.OkHttpClient sseClient_delegate$lambda$1()
    {
        return new okhttp3.OkHttpClient$Builder().connectTimeout(15, java.util.concurrent.TimeUnit.SECONDS).readTimeout(0, java.util.concurrent.TimeUnit.MILLISECONDS).writeTimeout(30, java.util.concurrent.TimeUnit.SECONDS).retryOnConnectionFailure(1).pingInterval(30, java.util.concurrent.TimeUnit.SECONDS).build();
    }

    public final okhttp3.Call createSSERequest(String p3, String p4, java.util.Map p5, com.yunke.auxiliary.http.SSEClient$SSEListener p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "listener");
        okhttp3.Call v3_6 = com.yunke.auxiliary.http.SSEClient$Companion.access$getSseClient(com.yunke.auxiliary.http.SSEClient.Companion).newCall(new okhttp3.Request$Builder().url(p3).addHeader("Accept", "application/json").addHeader("Cache-Control", "no-cache").addHeader("Authorization", new StringBuilder("Bearer ").append(p4).toString()).post(this.getResponseBody(p5)).build());
        v3_6.enqueue(((okhttp3.Callback) new com.yunke.auxiliary.http.SSEClient$createSSERequest$1(p6, this)));
        return v3_6;
    }
}
