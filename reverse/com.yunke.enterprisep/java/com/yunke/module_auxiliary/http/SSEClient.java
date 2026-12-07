package com.yunke.module_auxiliary.http;
public final class SSEClient {
    private final kotlin.Lazy client$delegate;

    public SSEClient()
    {
        this.client$delegate = kotlin.LazyKt.lazy(new x.a(10));
        return;
    }

    public static synthetic okhttp3.OkHttpClient a()
    {
        return com.yunke.module_auxiliary.http.SSEClient.client_delegate$lambda$0();
    }

    public static final synthetic void access$processSSEResponse(com.yunke.module_auxiliary.http.SSEClient p0, okhttp3.Response p1, com.yunke.module_auxiliary.http.SSEClient$SSEListener p2)
    {
        p0.processSSEResponse(p1, p2);
        return;
    }

    private static final okhttp3.OkHttpClient client_delegate$lambda$0()
    {
        return new okhttp3.OkHttpClient$Builder().build();
    }

    private final okhttp3.OkHttpClient getClient()
    {
        return ((okhttp3.OkHttpClient) this.client$delegate.getValue());
    }

    private final okhttp3.RequestBody getResponseBody(java.util.Map p4)
    {
        okhttp3.RequestBody v4_2;
        com.yunke.module_auxiliary.util.LogUtil.w("CallingViewModel", String.valueOf(new com.google.gson.Gson().toJson(p4)));
        if (p4 != null) {
            okhttp3.MediaType v0_2 = okhttp3.MediaType.Companion.parse("application/json;charset=utf-8");
            okhttp3.RequestBody v4_1 = new com.google.gson.Gson().toJson(p4);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "toJson(...)");
            v4_2 = okhttp3.RequestBody.Companion.create(v0_2, v4_1);
        } else {
            v4_2 = okhttp3.RequestBody.Companion.create(okhttp3.MediaType.Companion.parse("application/json;charset=utf-8"), "");
        }
        return v4_2;
    }

    private final void processSSEResponse(okhttp3.Response p4, com.yunke.module_auxiliary.http.SSEClient$SSEListener p5)
    {
        okio.BufferedSource v4_1 = p4.body();
        if (v4_1 != null) {
            okio.BufferedSource v4_2 = v4_1.source();
            if (v4_2 == null) {
                p5.onClose();
                return;
            }
            try {
                while(true) {
                    String v0_5 = v4_2.readUtf8Line();
                    String v0_0 = v0_5.substring(4);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "substring(...)");
                    p5.onId(v0_0);
                }
                kotlin.io.CloseableKt.closeFinally(v4_2, 0);
            } catch (Throwable v5_1) {
                try {
                    throw v5_1;
                } catch (String v0_3) {
                    kotlin.io.CloseableKt.closeFinally(v4_2, v5_1);
                    throw v0_3;
                }
            }
            if (v0_5 != null) {
                if (!kotlin.text.StringsKt.O(v0_5, "data: ")) {
                    if (!kotlin.text.StringsKt.O(v0_5, "event: ")) {
                        if (kotlin.text.StringsKt.O(v0_5, "id: ")) {
                        }
                    } else {
                        String v0_1 = v0_5.substring(7);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "substring(...)");
                        p5.onEvent(v0_1);
                    }
                } else {
                    String v0_2 = v0_5.substring(6);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "substring(...)");
                    p5.onMessage(v0_2);
                }
            }
        }
        p5.onClose();
        return;
    }

    public final okhttp3.Call createSSERequest(String p3, String p4, java.util.Map p5, com.yunke.module_auxiliary.http.SSEClient$SSEListener p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "token");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "listener");
        okhttp3.Call v3_2 = new okhttp3.Request$Builder().url(p3).addHeader("Accept", "text/event-stream").addHeader("Cache-Control", "no-cache");
        String v0_5 = new StringBuilder("Bearer ");
        v0_5.append(p4);
        okhttp3.Call v3_6 = this.getClient().newCall(v3_2.addHeader("Authorization", v0_5.toString()).post(this.getResponseBody(p5)).build());
        v3_6.enqueue(new com.yunke.module_auxiliary.http.SSEClient$createSSERequest$1(p6, this));
        return v3_6;
    }
}
