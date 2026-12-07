package com.yunke.lib_http.http;
public final class HttpLogInterceptor implements okhttp3.Interceptor {
    private static final int BORDER_WIDTH = 60;
    public static final com.yunke.lib_http.http.HttpLogInterceptor$Companion Companion = None;
    private static final long DUMP_LIMIT = 32768;
    private static final java.util.List LARGE_RESPONSE_PATHS = None;
    private static final String LARGE_RESPONSE_PLACEHOLDER = "【ignored:too large】";
    private static final kotlin.text.Regex PROMPT_FIELD = None;
    private static final java.util.List QUIET_SUCCESS_PATHS = None;
    private static final int REQ_BODY_LIMIT = 1024;
    private static final int RESP_BODY_LIMIT = 32768;
    private static final int SAMPLE_LOG_INTERVAL = 10;
    private static final java.util.List SECRET_RESPONSE_PATHS = None;
    private static final String SECRET_RESPONSE_PLACEHOLDER = "【ignored:contains key】";
    private static final java.util.concurrent.atomic.AtomicLong SEQ = None;
    private static final long SUCCESS_THROTTLE_MS = 10000;
    private static final String TAG = "HTTP";
    private static final java.util.List THROTTLED_SUCCESS_PATHS;
    private static final java.util.List VERBOSE_PATHS;
    private static final java.util.concurrent.ConcurrentHashMap lastSuccessLogAt;

    static HttpLogInterceptor()
    {
        com.yunke.lib_http.http.HttpLogInterceptor.Companion = new com.yunke.lib_http.http.HttpLogInterceptor$Companion(0);
        com.yunke.lib_http.http.HttpLogInterceptor.lastSuccessLogAt = new java.util.concurrent.ConcurrentHashMap();
        com.yunke.lib_http.http.HttpLogInterceptor.PROMPT_FIELD = new kotlin.text.Regex("\"(prompt|promptContent|promptText|instructions)\"\\s*:\\s*\"((?:\\\\.|[^\"\\\\])*)\"?", kotlin.text.RegexOption.IGNORE_CASE);
        com.yunke.lib_http.http.HttpLogInterceptor.SEQ = new java.util.concurrent.atomic.AtomicLong(0);
        com.yunke.lib_http.http.HttpLogInterceptor.VERBOSE_PATHS = kotlin.collections.CollectionsKt.emptyList();
        com.yunke.lib_http.http.HttpLogInterceptor.LARGE_RESPONSE_PATHS = kotlin.collections.CollectionsKt.listOf("keyword/all");
        com.yunke.lib_http.http.HttpLogInterceptor.SECRET_RESPONSE_PATHS = kotlin.collections.CollectionsKt.listOf(new String[] {"douBao/getRealTimeRecognitionConfig", "gptRealtime/getConfig", "omni/getConfig"}));
        com.yunke.lib_http.http.HttpLogInterceptor.QUIET_SUCCESS_PATHS = kotlin.collections.CollectionsKt.listOf(new String[] {"deviceOnline/updateCallState", "keyword/all", "control/getPhoneConf", "aiCallOut/taskDetailPage", "script/detail"}));
        String v3 = "aiCallOut/updateTaskSubStatus";
        String v5 = "index/checkBlackList";
        String v7 = "douBao/getRealTimeRecognitionConfig";
        com.yunke.lib_http.http.HttpLogInterceptor.THROTTLED_SUCCESS_PATHS = kotlin.collections.CollectionsKt.listOf(new String[] {"index/checkMaxCallNum", "omni/getConfig"}));
        return;
    }

    public HttpLogInterceptor()
    {
        return;
    }

    public static synthetic CharSequence a(kotlin.text.MatchResult p0)
    {
        return com.yunke.lib_http.http.HttpLogInterceptor.redactPromptFields$lambda$0(p0);
    }

    private final boolean admitSuccessLog(String p10)
    {
        String v9_1 = kotlin.text.StringsKt.h0(p10, 63);
        boolean v0_3 = new char[1];
        v0_3[0] = 47;
        String v9_2 = kotlin.text.StringsKt.trimEnd(v9_1, v0_3);
        long v2_0 = android.os.SystemClock.elapsedRealtime();
        do {
            boolean v0_0 = com.yunke.lib_http.http.HttpLogInterceptor.lastSuccessLogAt;
            Long v4_1 = ((Long) v0_0.get(v9_2));
            if ((v4_1 == null) || ((v2_0 - v4_1.longValue()) >= 10000)) {
                if (v4_1 != null) {
                } else {
                    if (v0_0.putIfAbsent(v9_2, Long.valueOf(v2_0)) == null) {
                        break;
                    }
                }
            } else {
                return 0;
            }
        } while(!v0_0.replace(v9_2, v4_1, Long.valueOf(v2_0)));
        return 1;
    }

    private final String dump(long p17, okhttp3.Request p19, okhttp3.Response p20, long p21, Exception p23)
    {
        StringBuilder v4_1 = new StringBuilder("\n");
        String v6_1 = kotlin.text.StringsKt.N(60, "═");
        int v5_4 = kotlin.text.StringsKt.N(60, "─");
        long v7_5 = new StringBuilder("╔");
        v7_5.append(v6_1);
        v4_1.append(v7_5.toString());
        v4_1.append(10);
        StringBuilder v8_3 = p19.method();
        long v9_1 = p19.url();
        StringBuilder v8_4 = s12.n(p17, "║ #", "  ", v8_3);
        v8_4.append("  ");
        v8_4.append(v9_1);
        v4_1.append(v8_4.toString());
        v4_1.append("\n║\n║ ► Request Headers\n");
        StringBuilder v8_7 = p19.headers();
        long v9_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v8_7));
        StringBuilder v8_8 = v8_7.iterator();
        while (v8_8.hasNext()) {
            v9_4.add(((String) ((kotlin.Pair) v8_8.next()).getFirst()));
        }
        StringBuilder v8_9 = this.headerPad(v9_4);
        long v9_6 = p19.headers().iterator();
        while (v9_6.hasNext()) {
            okhttp3.Request v10_2 = ((kotlin.Pair) v9_6.next());
            okhttp3.Request v10_4 = ((String) v10_2.component2());
            int v13_6 = kotlin.text.StringsKt.F(v8_9, ((String) v10_2.component1()));
            StringBuilder v14_4 = new StringBuilder("║     ");
            v14_4.append(v13_6);
            v14_4.append(" : ");
            v14_4.append(v10_4);
            v4_1.append(v14_4.toString());
            v4_1.append(10);
        }
        StringBuilder v8_10 = this.peekReqBody(p19);
        if (v8_10 != null) {
            if (v8_10.length() <= 0) {
                v8_10 = 0;
            }
            if (v8_10 != null) {
                v4_1.append("║\n");
                StringBuilder v14_6 = v8_10.length();
                String v15_1 = new StringBuilder("║ ► Request Body (");
                v15_1.append(v14_6);
                v15_1.append("B)");
                v4_1.append(v15_1.toString());
                v4_1.append(10);
                StringBuilder v8_12 = kotlin.text.StringsKt.D(v8_10).iterator();
                while (v8_12.hasNext()) {
                    int v13_2 = ((String) v8_12.next());
                    StringBuilder v14_2 = new StringBuilder("║     ");
                    v14_2.append(v13_2);
                    v4_1.append(v14_2.toString());
                    v4_1.append(10);
                }
            }
        }
        if (p23 == null) {
            if (p20 != null) {
                String v15_3;
                if (!p20.isSuccessful()) {
                    v15_3 = "✗";
                } else {
                    v15_3 = "✓";
                }
                long v7_2 = new StringBuilder("╠");
                v7_2.append(v5_4);
                v4_1.append(v7_2.toString());
                v4_1.append(10);
                int v5_3 = ec4.h("║ ", p20.code(), v15_3, " ", "  (");
                v5_3.append(p21);
                v5_3.append("ms)");
                v4_1.append(v5_3.toString());
                v4_1.append("\n║\n║ ► Response Headers\n");
                StringBuilder v2_2 = p20.headers();
                String v3_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v2_2));
                StringBuilder v2_3 = v2_2.iterator();
                while (v2_3.hasNext()) {
                    v3_1.add(((String) ((kotlin.Pair) v2_3.next()).getFirst()));
                }
                StringBuilder v2_4 = this.headerPad(v3_1);
                String v3_3 = p20.headers().iterator();
                while (v3_3.hasNext()) {
                    int v5_11 = ((kotlin.Pair) v3_3.next());
                    int v5_13 = ((String) v5_11.component2());
                    long v7_12 = kotlin.text.StringsKt.F(v2_4, ((String) v5_11.component1()));
                    StringBuilder v8_2 = new StringBuilder("║     ");
                    v8_2.append(v7_12);
                    v8_2.append(" : ");
                    v8_2.append(v5_13);
                    v4_1.append(v8_2.toString());
                    v4_1.append(10);
                }
                java.util.Iterator v0_1 = this.responseBodyForLog(p19.url().encodedPath(), p20);
                if (v0_1 != null) {
                    String v1_4;
                    v4_1.append("║\n");
                    String v1_1 = p20.body();
                    if (v1_1 == null) {
                        String v1_3 = v0_1.length();
                        String v3_6 = new StringBuilder();
                        v3_6.append(v1_3);
                        v3_6.append("B");
                        v1_4 = v3_6.toString();
                    } else {
                        int v13_0;
                        long v7_6 = v1_1.contentLength();
                        String v1_2 = Long.valueOf(v7_6);
                        if (v7_6 < 0) {
                            v13_0 = 0;
                        } else {
                            v13_0 = v1_2;
                        }
                        if (v13_0 == 0) {
                        } else {
                            long v7_7 = v13_0.longValue();
                            String v1_6 = new StringBuilder();
                            v1_6.append(v7_7);
                            v1_6.append("B");
                            v1_4 = v1_6.toString();
                        }
                    }
                    StringBuilder v2_9 = new StringBuilder("║ ► Response Body (");
                    v2_9.append(v1_4);
                    v2_9.append(")");
                    v4_1.append(v2_9.toString());
                    v4_1.append(10);
                    java.util.Iterator v0_3 = kotlin.text.StringsKt.D(v0_1).iterator();
                    while (v0_3.hasNext()) {
                        String v1_11 = ((String) v0_3.next());
                        StringBuilder v2_12 = new StringBuilder("║     ");
                        v2_12.append(v1_11);
                        v4_1.append(v2_12.toString());
                        v4_1.append(10);
                    }
                }
            }
        } else {
            java.util.Iterator v0_5 = new StringBuilder("╠");
            v0_5.append(v5_4);
            v4_1.append(v0_5.toString());
            v4_1.append(10);
            java.util.Iterator v0_9 = qq0.m("║ ✗ ", p23.getClass().getSimpleName(), ": ", p23.getMessage(), "  (");
            v0_9.append(p21);
            v0_9.append("ms)");
            v4_1.append(v0_9.toString());
            v4_1.append(10);
        }
        java.util.Iterator v0_12 = new StringBuilder("╚");
        v0_12.append(v6_1);
        v4_1.append(v0_12.toString());
        return v4_1.toString();
    }

    private final int headerPad(java.util.List p3)
    {
        int v2_0;
        int v2_1 = ((Iterable) p3).iterator();
        if (v2_1.hasNext()) {
            int v3_3 = Integer.valueOf(((String) v2_1.next()).length());
            while (v2_1.hasNext()) {
                int v0_4 = Integer.valueOf(((String) v2_1.next()).length());
                if (v3_3.compareTo(v0_4) < 0) {
                    v3_3 = v0_4;
                }
            }
            v2_0 = v3_3;
        } else {
            v2_0 = 0;
        }
        int v2_2;
        if (v2_0 == 0) {
            v2_2 = 0;
        } else {
            v2_2 = v2_0.intValue();
        }
        return kotlin.ranges.RangesKt.coerceIn(v2_2, 8, 24);
    }

    private final String identity(okhttp3.Request p2, long p3)
    {
        if (this.isSampledLog(p3)) {
            String v1_2 = new StringBuilder;
            v1_2();
            String v3_10 = p2.header("userId");
            if (v3_10 != null) {
                v1_2.append("u=");
                v1_2.append(v3_10);
                v1_2.append(32);
            }
            String v3_2 = p2.header("token");
            if (v3_2 != null) {
                v1_2.append("t=");
                v1_2.append(v3_2);
                v1_2.append(32);
            }
            String v3_4 = p2.header("ykcode");
            if (v3_4 != null) {
                v1_2.append("yk=");
                v1_2.append(v3_4);
                v1_2.append(32);
            }
            String v3_6 = p2.header("version");
            if (v3_6 != null) {
                v1_2.append("v=");
                v1_2.append(v3_6);
                v1_2.append(32);
            }
            String v2_1 = p2.header("imei");
            if (v2_1 != null) {
                v1_2.append("imei=");
                v1_2.append(v2_1);
            }
            return kotlin.text.StringsKt.m0(v1_2.toString()).toString();
        } else {
            return "";
        }
    }

    private final boolean isLargeResponsePath(String p2)
    {
        return this.matchesListedPath(p2, com.yunke.lib_http.http.HttpLogInterceptor.LARGE_RESPONSE_PATHS);
    }

    private final boolean isQuietSuccessPath(String p2)
    {
        return this.matchesListedPath(p2, com.yunke.lib_http.http.HttpLogInterceptor.QUIET_SUCCESS_PATHS);
    }

    private final boolean isSampledLog(long p3)
    {
        if ((p3 % 10) != 0) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean isTextBody(okhttp3.MediaType p2)
    {
        if (p2 != null) {
            int v1_5 = p2.type();
            String v2_1 = p2.subtype();
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v1_5, "text")) && ((!kotlin.text.StringsKt.q(v2_1, "json")) && ((!kotlin.text.StringsKt.q(v2_1, "xml")) && ((!kotlin.text.StringsKt.q(v2_1, "html")) && (!kotlin.jvm.internal.Intrinsics.areEqual(v2_1, "x-www-form-urlencoded")))))) {
                return 0;
            }
        }
        return 1;
    }

    private final boolean isThrottledSuccessPath(String p2)
    {
        return this.matchesListedPath(p2, com.yunke.lib_http.http.HttpLogInterceptor.THROTTLED_SUCCESS_PATHS);
    }

    private final boolean isVerbosePath(String p2)
    {
        return this.matchesListedPath(p2, com.yunke.lib_http.http.HttpLogInterceptor.VERBOSE_PATHS);
    }

    private final void logRequest(long p6, okhttp3.Request p8, long p9)
    {
        StringBuilder v0_1 = new StringBuilder();
        String v1_1 = p8.method();
        String v2 = this.requestLocation(p8, p6);
        String v1_2 = s12.n(p6, "#", " → ", v1_1);
        ec4.u(v1_2, " ", v2, " ");
        v1_2.append(p9);
        v1_2.append("B");
        v0_1.append(v1_2.toString());
        boolean v9_3 = this.identity(p8, p6);
        String v1_0 = 0;
        if (v9_3.length() <= 0) {
            v9_3 = 0;
        }
        if (v9_3) {
            v0_1.append("  ");
            v0_1.append(v9_3);
        }
        com.yunke.lib_common.util.LogUtil.w("HTTP", v0_1.toString());
        String v8_1 = this.peekReqBody(p8);
        if (v8_1 != null) {
            if ((v8_1.length() > 0) && (!kotlin.jvm.internal.Intrinsics.areEqual(v8_1, "{}"))) {
                v1_0 = v8_1;
            }
            if (v1_0 != null) {
                com.yunke.lib_common.util.LogUtil.w("HTTP", ax3.m(p6, "#", "   ↑ ", this.truncate(v1_0, 1024)));
            }
        }
        return;
    }

    private final void logSuccessResponse(long p5, String p7, okhttp3.Response p8, long p9, long p11)
    {
        StringBuilder v0_1 = ec4.e(p8.code(), p5, "#", " ← ");
        ec4.s(v0_1, " ", p9, "ms ");
        v0_1.append(p11);
        v0_1.append("B");
        com.yunke.lib_common.util.LogUtil.w("HTTP", v0_1.toString());
        String v7_1 = this.responseBodyForLog(p7, p8);
        if (v7_1 != null) {
            com.yunke.lib_common.util.LogUtil.w("HTTP", ax3.m(p5, "#", "   ↓ ", this.truncate(v7_1, 32768)));
        }
        return;
    }

    private final boolean matchesListedPath(String p5, java.util.List p6)
    {
        if (!p6.isEmpty()) {
            String v4_3 = kotlin.text.StringsKt.h0(p5, 63);
            boolean v1_12 = new char[1];
            v1_12[0] = 47;
            String v4_1 = kotlin.text.StringsKt.trimEnd(v4_3, v1_12);
            if ((!(((Iterable) p6) instanceof java.util.Collection)) || (!((java.util.Collection) ((Iterable) p6)).isEmpty())) {
                java.util.Iterator v6_2 = ((Iterable) p6).iterator();
                while (v6_2.hasNext()) {
                    boolean v1_8 = kotlin.text.StringsKt.trim(((String) v6_2.next())).toString();
                    String v3_0 = new char[1];
                    v3_0[0] = 47;
                    boolean v1_9 = kotlin.text.StringsKt.trim(v1_8, v3_0);
                    if ((v1_9.length() > 0) && ((kotlin.text.StringsKt.v(v4_1, v1_9)) || (kotlin.text.StringsKt.s(v4_1, "/".concat(v1_9))))) {
                        return 1;
                    }
                }
            }
        }
        return 0;
    }

    private final String peekReqBody(okhttp3.Request p3)
    {
        String v3_1 = p3.body();
        String v0 = 0;
        if (v3_1 != null) {
            if (this.isTextBody(v3_1.contentType())) {
                try {
                    boolean v1_1 = new okio.Buffer();
                    v3_1.writeTo(v1_1);
                    String v3_3 = kotlin.Result.constructor-impl(v1_1.readUtf8());
                } catch (String v3_4) {
                    v3_3 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_4));
                }
                if (kotlin.Result.isFailure-impl(v3_3)) {
                    v3_3 = 0;
                }
                String v3_6 = ((String) v3_3);
                if (v3_6 != null) {
                    v0 = this.redactPromptFields(v3_6);
                }
            } else {
                return 0;
            }
        }
        return v0;
    }

    private final String peekRespBody(okhttp3.Response p3)
    {
        try {
            String v3_2 = kotlin.Result.constructor-impl(p3.peekBody(32768).string());
        } catch (String v3_6) {
            v3_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_6));
        }
        String v1 = 0;
        if (kotlin.Result.isFailure-impl(v3_2)) {
            v3_2 = 0;
        }
        String v3_3 = ((String) v3_2);
        if (v3_3 != null) {
            v1 = this.redactPromptFields(v3_3);
        }
        return v1;
    }

    private final String redactPromptFields(String p3)
    {
        if ((kotlin.text.StringsKt.o(p3, "prompt")) || (kotlin.text.StringsKt.o(p3, "instructions"))) {
            return com.yunke.lib_http.http.HttpLogInterceptor.PROMPT_FIELD.replace(p3, new q81(8));
        } else {
            return p3;
        }
    }

    private static final CharSequence redactPromptFields$lambda$0(kotlin.text.MatchResult p3)
    {
        p3.getClass();
        String v0_3 = ((String) p3.getGroupValues().get(1));
        String v3_3 = ((String) p3.getGroupValues().get(2)).length();
        StringBuilder v1_1 = new StringBuilder("\"");
        v1_1.append(v0_3);
        v1_1.append("\":\"【ignored:prompt ");
        v1_1.append(v3_3);
        v1_1.append("chars】\"");
        return v1_1.toString();
    }

    private final String requestLocation(okhttp3.Request p1, long p2)
    {
        if (!this.isSampledLog(p2)) {
            return p1.url().encodedPath();
        } else {
            return p1.url().toString();
        }
    }

    private final String responseBodyForLog(String p5, okhttp3.Response p6)
    {
        if ((!p6.isSuccessful()) || (!this.matchesListedPath(p5, com.yunke.lib_http.http.HttpLogInterceptor.SECRET_RESPONSE_PATHS))) {
            if ((!p6.isSuccessful()) || (!this.isLargeResponsePath(p5))) {
                StringBuilder v5_3;
                StringBuilder v5_2 = p6.body();
                if (v5_2 == null) {
                    v5_3 = 0;
                } else {
                    v5_3 = v5_2.contentType();
                }
                if (this.isTextBody(v5_3)) {
                    String v4_1 = this.peekRespBody(p6);
                    if ((v4_1 == null) || (v4_1.length() <= 0)) {
                        return 0;
                    } else {
                        return v4_1;
                    }
                } else {
                    return 0;
                }
            } else {
                String v4_3;
                String v4_2 = p6.body();
                if (v4_2 == null) {
                    v4_3 = 0;
                } else {
                    v4_3 = Long.valueOf(v4_2.contentLength());
                    if (v4_3.longValue() < 0) {
                    }
                }
                if ((v4_3 == null) || (v4_3.longValue() != 0)) {
                    if (v4_3 == null) {
                        return "【ignored:too large】";
                    } else {
                        StringBuilder v5_9 = new StringBuilder("【ignored:too large】 (");
                        v5_9.append(v4_3);
                        v5_9.append("B)");
                        return v5_9.toString();
                    }
                } else {
                    return 0;
                }
            }
        } else {
            return "【ignored:contains key】";
        }
    }

    private final String truncate(String p1, int p2)
    {
        if (p1.length() > p2) {
            String v0_4 = kotlin.text.StringsKt.take(p1, p2);
            int v1_2 = (p1.length() - p2);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v0_4);
            v2_2.append(" ...(+");
            v2_2.append(v1_2);
            v2_2.append("B)");
            return v2_2.toString();
        } else {
            return p1;
        }
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p17)
    {
        com.yunke.lib_http.http.HttpLogInterceptor v5_0;
        p17.getClass();
        String v4_0 = p17.request();
        long v2 = com.yunke.lib_http.http.HttpLogInterceptor.SEQ.incrementAndGet();
        String v0_8 = v4_0.body();
        if (v0_8 == null) {
            v5_0 = 0;
        } else {
            v5_0 = v0_8.contentLength();
        }
        long v7_0 = android.os.SystemClock.elapsedRealtime();
        String v0_1 = v4_0.url().encodedPath();
        com.yunke.lib_http.http.HttpLogInterceptor v9_0 = this.isVerbosePath(v0_1);
        okhttp3.Request v11_0 = this.isQuietSuccessPath(v0_1);
        boolean v12 = this.isThrottledSuccessPath(v0_1);
        if ((v11_0 == null) && (!v12)) {
            this.logRequest(v2, v4_0, v5_0);
        }
        try {
            long v7_2;
            void v1_2 = p17.proceed(v4_0);
            long v13_1 = (android.os.SystemClock.elapsedRealtime() - v7_0);
            long v7_1 = v1_2.body();
        } catch (String v0_2) {
            long v8_0 = v0_2;
            com.yunke.lib_common.util.LogUtil.w("HTTP", this.dump(v2, v4_0, 0, (android.os.SystemClock.elapsedRealtime() - v7_1), v8_0));
            throw v8_0;
        }
        if (v7_1 == 0) {
            v7_2 = -1;
        } else {
            v7_2 = v7_1.contentLength();
        }
        if (v9_0 == null) {
            com.yunke.lib_http.http.HttpLogInterceptor v5_4;
            com.yunke.lib_http.http.HttpLogInterceptor v9_1 = v1_2;
            if ((v9_1.isSuccessful()) && (v11_0 != null)) {
                v5_4 = v9_1;
            } else {
                if ((!v9_1.isSuccessful()) || (!v12)) {
                    com.yunke.lib_http.http.HttpLogInterceptor v5_3 = v9_1;
                    long v6_1 = v13_1;
                    if (!v5_3.isSuccessful()) {
                        com.yunke.lib_common.util.LogUtil.w("HTTP", this.dump(v2, v4_0, v5_3, v6_1, 0));
                        return v5_3;
                    } else {
                        this.logSuccessResponse(v2, v0_1, v5_3, v6_1, v7_2);
                        return v5_3;
                    }
                } else {
                    if (!this.admitSuccessLog(v0_1)) {
                    } else {
                        v5_4 = v9_1;
                        this.logRequest(v2, v4_0, v5_0).logSuccessResponse(v2, v0_1, v5_4, v13_1, v7_2);
                    }
                }
            }
            return v5_4;
        } else {
            com.yunke.lib_http.http.HttpLogInterceptor v5_5 = v1_2;
            com.yunke.lib_http.http.HttpLogInterceptor v9_2 = v5_5;
            com.yunke.lib_common.util.LogUtil.w("HTTP", this.dump(v2, v4_0, v5_5, v13_1, 0));
            return v9_2;
        }
    }
}
