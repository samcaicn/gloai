package com.yunke.module_auxiliary.http;
public final class CallScriptSseClient {
    private final String TAG;
    private final kotlin.Lazy client$delegate;

    public CallScriptSseClient()
    {
        this.TAG = "CallScriptSseClient";
        this.client$delegate = kotlin.LazyKt.lazy(new x.a(9));
        return;
    }

    public static synthetic okhttp3.OkHttpClient a()
    {
        return com.yunke.module_auxiliary.http.CallScriptSseClient.client_delegate$lambda$0();
    }

    public static final synthetic void access$processResponse(com.yunke.module_auxiliary.http.CallScriptSseClient p0, okhttp3.Response p1, com.yunke.module_auxiliary.http.CallScriptSseClient$Listener p2)
    {
        p0.processResponse(p1, p2);
        return;
    }

    private static final okhttp3.OkHttpClient client_delegate$lambda$0()
    {
        java.util.concurrent.TimeUnit v1 = java.util.concurrent.TimeUnit.SECONDS;
        return new okhttp3.OkHttpClient$Builder().connectTimeout(15, v1).writeTimeout(15, v1).readTimeout(20, v1).build();
    }

    private final okhttp3.OkHttpClient getClient()
    {
        return ((okhttp3.OkHttpClient) this.client$delegate.getValue());
    }

    private final void processResponse(okhttp3.Response p11, com.yunke.module_auxiliary.http.CallScriptSseClient$Listener p12)
    {
        try {
            String v4_0 = okhttp3.Response.header$default(p11, "Content-Type", 0, 2, 0);
            okio.BufferedSource v5_1 = "";
        } catch (okio.BufferedSource v11_6) {
            kotlin.Unit v0_5 = this.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "TAG");
            Throwable v1_4 = new StringBuilder("processResponse error e=");
            v1_4.append(v11_6);
            com.yunke.module_auxiliary.util.LogUtil.w(v0_5, v1_4.toString());
            p12.onError(v11_6);
            return;
        }
        if (v4_0 == null) {
            v4_0 = "";
        }
        if (kotlin.text.StringsKt.o(v4_0, "text/event-stream")) {
            okio.BufferedSource v11_1 = p11.body();
            if (v11_1 != null) {
                okio.BufferedSource v11_2 = v11_1.source();
                if (v11_2 == null) {
                    p12.onClose();
                    return;
                }
                while(true) {
                    String v3_0 = "";
                    String v4_1 = v11_2.readUtf8Line();
                    if (v4_1 == null) {
                        break;
                    }
                    int v7_3;
                    int v8 = 0;
                    if (v4_1.length() != 0) {
                        v7_3 = 0;
                    } else {
                        v7_3 = 1;
                    }
                    if (v7_3 == 0) {
                        if (!kotlin.text.StringsKt.O(v4_1, "event:")) {
                            if (kotlin.text.StringsKt.O(v4_1, "data:")) {
                                String v4_5 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.R(v4_1, "data:")).toString();
                                if (v4_5.length() > 0) {
                                    v8 = 1;
                                }
                                if (v8 != 0) {
                                    p12.onEvent(v3_0, v4_5);
                                    try {
                                        while(true) {
                                        }
                                    } catch (kotlin.Unit v0_1) {
                                        try {
                                            throw v0_1;
                                        } catch (Throwable v1_1) {
                                            kotlin.io.CloseableKt.closeFinally(v11_2, v0_1);
                                            throw v1_1;
                                        }
                                    }
                                }
                            }
                        } else {
                            v3_0 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.R(v4_1, "event:")).toString();
                        }
                    }
                }
                kotlin.io.CloseableKt.closeFinally(v11_2, 0);
            }
        } else {
            okio.BufferedSource v11_3 = p11.body();
            if (v11_3 != null) {
                okio.BufferedSource v11_4 = v11_3.string();
                if (v11_4 != null) {
                    v5_1 = v11_4;
                } else {
                }
            }
            okio.BufferedSource v11_5 = this.TAG;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_5, "TAG");
            kotlin.Unit v0_3 = new StringBuilder("non-sse response contentType=");
            v0_3.append(v4_0);
            v0_3.append(" body=");
            v0_3.append(v5_1);
            com.yunke.module_auxiliary.util.LogUtil.w(v11_5, v0_3.toString());
            p12.onNonSse(v5_1);
            return;
        }
    }

    public final okhttp3.Call createRequest(String p4, java.util.Map p5, Object p6, com.yunke.module_auxiliary.http.CallScriptSseClient$Listener p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "url");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "headers");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "params");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "listener");
        String v6_1 = new com.google.gson.Gson().toJson(p6);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "toJson(...)");
        okhttp3.Call v4_4 = new okhttp3.Request$Builder().url(p4).addHeader("Accept", "text/event-stream").addHeader("Cache-Control", "no-cache").post(okhttp3.RequestBody.Companion.create(v6_1, okhttp3.MediaType.Companion.parse("application/json;charset=utf-8")));
        com.yunke.module_auxiliary.http.CallScriptSseClient$createRequest$2 v5_2 = p5.entrySet().iterator();
        while (v5_2.hasNext()) {
            String v6_5 = ((java.util.Map$Entry) v5_2.next());
            v4_4.addHeader(((String) v6_5.getKey()), ((String) v6_5.getValue()));
        }
        okhttp3.Call v4_6 = this.getClient().newCall(v4_4.build());
        v4_6.enqueue(new com.yunke.module_auxiliary.http.CallScriptSseClient$createRequest$2(p7, this));
        return v4_6;
    }
}
