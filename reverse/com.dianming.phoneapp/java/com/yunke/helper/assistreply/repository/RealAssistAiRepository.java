package com.yunke.helper.assistreply.repository;
public final class RealAssistAiRepository implements com.yunke.helper.assistreply.repository.AssistAiRepository {
    public static final com.yunke.helper.assistreply.repository.RealAssistAiRepository a = None;
    private static final String b = "AssistReply";
    private static final String c = "app/ai/analysis/stream/typewriter";
    private static final long d = 90000;
    private static final int e = 8;
    private static final com.google.gson.Gson f;
    private static final kotlin.Lazy g;
    private static final okhttp3.MediaType h;
    public static final int i;

    static RealAssistAiRepository()
    {
        com.yunke.helper.assistreply.repository.RealAssistAiRepository.a = new com.yunke.helper.assistreply.repository.RealAssistAiRepository();
        com.yunke.helper.assistreply.repository.RealAssistAiRepository.f = new com.google.gson.Gson();
        com.yunke.helper.assistreply.repository.RealAssistAiRepository.g = kotlin.LazyKt.lazy(com.yunke.helper.assistreply.repository.RealAssistAiRepository$b.a);
        com.yunke.helper.assistreply.repository.RealAssistAiRepository.h = okhttp3.MediaType.Companion.get("application/json");
        com.yunke.helper.assistreply.repository.RealAssistAiRepository.i = 8;
        return;
    }

    private RealAssistAiRepository()
    {
        return;
    }

    public static synthetic boolean b(String p0, javax.net.ssl.SSLSession p1)
    {
        return com.yunke.helper.assistreply.repository.RealAssistAiRepository.l(p0, p1);
    }

    public static final synthetic okhttp3.OkHttpClient c(com.yunke.helper.assistreply.repository.RealAssistAiRepository p0)
    {
        return p0.k();
    }

    public static final synthetic boolean d(com.yunke.helper.assistreply.repository.RealAssistAiRepository p0)
    {
        return p0.m();
    }

    public static final synthetic okhttp3.OkHttpClient e(com.yunke.helper.assistreply.repository.RealAssistAiRepository p0)
    {
        return p0.n();
    }

    public static final synthetic com.google.gson.Gson f()
    {
        return com.yunke.helper.assistreply.repository.RealAssistAiRepository.f;
    }

    public static final synthetic okhttp3.MediaType g()
    {
        return com.yunke.helper.assistreply.repository.RealAssistAiRepository.h;
    }

    public static final synthetic com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody h(com.yunke.helper.assistreply.repository.RealAssistAiRepository p0, com.yunke.helper.assistreply.repository.AiGenerateRequest p1)
    {
        return p0.o(p1);
    }

    public static final synthetic Object i(com.yunke.helper.assistreply.repository.RealAssistAiRepository p0, kotlinx.coroutines.flow.FlowCollector p1, okhttp3.Response p2, com.yunke.helper.assistreply.repository.AiGenerateRequest p3, kotlin.coroutines.Continuation p4)
    {
        return p0.p(p1, p2, p3, p4);
    }

    private final okhttp3.OkHttpClient$Builder j()
    {
        com.yunke.common.net.ApiDns v1_9 = java.util.concurrent.TimeUnit.SECONDS;
        okhttp3.OkHttpClient$Builder v0_3 = new okhttp3.OkHttpClient$Builder().retryOnConnectionFailure(1).connectTimeout(20, v1_9).readTimeout(180, v1_9).writeTimeout(20, v1_9);
        com.yunke.common.net.ApiDns v1_1 = com.yunke.net.d.b().e();
        if (v1_1 == null) {
            v1_1 = new com.yunke.common.net.a();
        }
        return v0_3.addInterceptor(v1_1).addInterceptor(new com.yunke.helper.assistreply.repository.RealAssistAiRepository$baseBuilder$$inlined$-addInterceptor$1()).proxy(java.net.Proxy.NO_PROXY).dns(new com.yunke.common.net.ApiDns());
    }

    private final okhttp3.OkHttpClient k()
    {
        try {
            okhttp3.OkHttpClient v0_5 = new com.yunke.helper.assistreply.repository.RealAssistAiRepository$buildClient$trustAll$1[] {new com.yunke.helper.assistreply.repository.RealAssistAiRepository$buildClient$trustAll$1()});
            StringBuilder v1_6 = javax.net.ssl.SSLContext.getInstance("SSL");
            v1_6.init(0, ((javax.net.ssl.TrustManager[]) v0_5), new java.security.SecureRandom());
            String v2_0 = this.j();
            StringBuilder v1_0 = v1_6.getSocketFactory();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "sslContext.socketFactory");
            okhttp3.OkHttpClient v0_2 = v0_5[0];
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            return v2_0.sslSocketFactory(v1_0, v0_2).hostnameVerifier(new com.yunke.helper.assistreply.repository.a()).build();
        } catch (okhttp3.OkHttpClient v0_7) {
            okhttp3.OkHttpClient v0_8 = v0_7.getMessage();
            StringBuilder v1_4 = new StringBuilder();
            v1_4.append("AssistReply [AI] 独立 client SSL 初始化失败，退默认配置: ");
            v1_4.append(v0_8);
            com.yunke.util.j.d(v1_4.toString());
            return this.j().build();
        }
    }

    private static final boolean l(String p0, javax.net.ssl.SSLSession p1)
    {
        return 1;
    }

    private final boolean m()
    {
        try {
            boolean v0_2 = kotlin.Result.constructor-impl(Boolean.valueOf(com.yunke.common.utils.b0.b("chatdetect_debug_detail", 0)));
        } catch (boolean v0_7) {
            v0_2 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_7));
        }
        if (kotlin.Result.isFailure-impl(v0_2)) {
            v0_2 = Boolean.FALSE;
        }
        return ((Boolean) v0_2).booleanValue();
    }

    private final okhttp3.OkHttpClient n()
    {
        return ((okhttp3.OkHttpClient) com.yunke.helper.assistreply.repository.RealAssistAiRepository.g.getValue());
    }

    private final com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody o(com.yunke.helper.assistreply.repository.AiGenerateRequest p14)
    {
        com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody v0_1 = new com.yunke.common.net.request.gptChatting.GptChattingAnalysisBody();
        v0_1.setAnalysisType("24");
        boolean v1_11 = p14.i().l();
        String v2_11 = new java.util.ArrayList();
        boolean v1_0 = v1_11.iterator();
        while (v1_0.hasNext()) {
            java.util.ArrayList v3_5 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v1_0.next()).j();
            if (v3_5 != null) {
                v2_11.add(v3_5);
            }
        }
        com.yunke.common.net.request.gptChatting.GptChatRecords v4_2 = new java.util.ArrayList();
        boolean v1_1 = v2_11.iterator();
        while (v1_1.hasNext()) {
            String v2_0 = v1_1.next();
            if (!kotlin.text.StringsKt.isBlank(((String) v2_0))) {
                v4_2.add(v2_0);
            }
        }
        boolean v1_3 = kotlin.collections.CollectionsKt.joinToString$default(v4_2, ",", 0, 0, 0, 0, 0, 62, 0);
        java.util.ArrayList v3_7 = 0;
        if (v1_3.length() == 0) {
            v1_3 = 0;
        }
        v0_1.setContent(v1_3);
        v0_1.setThirdFriendNickName(p14.k());
        v0_1.setThirdFriendId(p14.k());
        java.util.ArrayList v14_2 = p14.i().n();
        boolean v1_7 = new java.util.ArrayList();
        java.util.ArrayList v14_3 = v14_2.iterator();
        while (v14_3.hasNext()) {
            com.yunke.common.net.request.gptChatting.GptChatRecords v4_0;
            String v2_12 = v14_3.next();
            com.yunke.common.net.request.gptChatting.GptChatRecords v4_7 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v2_12).j();
            if ((v4_7 != null) && (!kotlin.text.StringsKt.isBlank(v4_7))) {
                v4_0 = 0;
            } else {
                v4_0 = 1;
            }
            if (v4_0 == null) {
                v1_7.add(v2_12);
            }
        }
        java.util.ArrayList v14_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_7, 10));
        boolean v1_9 = v1_7.iterator();
        while (v1_9.hasNext()) {
            String v5_3;
            String v2_8 = ((com.yunke.helper.accessibility.chatdetect.VisibleMessage) v1_9.next());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_8.n(), Boolean.FALSE)) {
                v5_3 = "friend";
            } else {
                v5_3 = "user";
            }
            String v2_10 = v2_8.j();
            if (v2_10 == null) {
                v2_10 = "";
            }
            v14_5.add(new com.yunke.common.net.request.gptChatting.GptChatRecords(v5_3, v2_10));
        }
        if (!v14_5.isEmpty()) {
            v3_7 = v14_5;
        }
        v0_1.setChatRecords(v3_7);
        return v0_1;
    }

    private final Object p(kotlinx.coroutines.flow.FlowCollector p25, okhttp3.Response p26, com.yunke.helper.assistreply.repository.AiGenerateRequest p27, kotlin.coroutines.Continuation p28)
    {
        int v2_1;
        Throwable v1_0 = "data:";
        if (!(p28 instanceof com.yunke.helper.assistreply.repository.RealAssistAiRepository$d)) {
            v2_1 = new com.yunke.helper.assistreply.repository.RealAssistAiRepository$d(this, p28);
        } else {
            v2_1 = ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$d) p28);
            int v3_15 = ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$d) p28).n;
            if ((v3_15 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$d) p28).n = (v3_15 - -2147483648);
            }
        }
        int v2_3;
        StringBuilder v21;
        Throwable v8_0;
        int v3_7;
        int v4_1;
        int v15_0;
        Throwable v8_2;
        int v15_1;
        Throwable v8_4;
        int v7_0;
        Throwable v1_1;
        int v12_1;
        Throwable v8_5;
        int v10_1;
        Throwable v1_2;
        int v12_2;
        Object v0_53;
        int v5_0;
        int v5_1;
        Throwable v1_23;
        int v6_0;
        int v25_2;
        String v19;
        int v13_0;
        okhttp3.Response v9_1;
        int v20;
        int v11_0;
        okhttp3.Response v9_3;
        int v2_2;
        int v3_3;
        okhttp3.Response v14_0;
        Object v0_5 = v2_1.l;
        int v4_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v5_2 = v2_1.n;
        int v6_1 = "]";
        int v7_1 = " ";
        try {
            if (v5_2 == 0) {
                kotlin.ResultKt.throwOnFailure(v0_5);
                Object v0_34 = this.m();
                int v3_9 = new java.util.ArrayList();
                int v5_4 = new StringBuilder();
                v8_4 = new kotlin.jvm.internal.Ref$BooleanRef();
                okhttp3.Response v9_5 = new kotlin.jvm.internal.Ref$IntRef();
                int v10_3 = p26.body();
                if (v10_3 != 0) {
                    int v10_4 = v10_3.byteStream();
                    if (v10_4 != 0) {
                        v10_1 = new java.io.BufferedReader(new java.io.InputStreamReader(v10_4, kotlin.text.Charsets.UTF_8), 8192);
                        v11_0 = new kotlin.collections.ArrayDeque();
                        v13_0 = v3_9;
                        v14_0 = v5_4;
                        v15_1 = v8_4;
                        v12_2 = v9_5;
                        v3_7 = p26;
                        v5_1 = p27;
                        v8_0 = v0_34;
                        v9_1 = v2_1;
                        v2_3 = p25;
                        v25_2 = v10_1;
                        try {
                            while(true) {
                                Object v0_3 = v25_2.readLine();
                                v15_1 = int v26_1;
                                v13_0 = int v27_1;
                                v6_1 = v19;
                            }
                        } catch (Object v0_2) {
                            v5_1 = v10_1;
                            throw v0_2;
                        } catch (Object v0_1) {
                            v19 = v6_1;
                            v21 = v7_1;
                            v2_3 = v3_7;
                            v1_2 = v8_0;
                            v15_0 = v10_1;
                            int v3_5 = v11_0;
                            if (v1_2 != null) {
                                Throwable v1_33 = kotlin.collections.CollectionsKt.joinToString$default(v3_5, " | ", 0, 0, 0, 0, 0, 62, 0);
                            } else {
                                if (v12_2.element != 0) {
                                    v1_33 = "含话术原文默认略（开 chatdetect_debug_detail 看全量）";
                                } else {
                                }
                            }
                            int v3_18 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(v0_1.getClass()).getSimpleName();
                            int v4_4 = v2_3.code();
                            int v2_7 = okhttp3.Response.header$default(v2_3, "Content-Type", 0, 2, 0);
                            int v5_16 = v12_2.element;
                            int v6_13 = v14_0.length();
                            int v7_13 = new StringBuilder();
                            v7_13.append("AssistReply [AI] 流读取中断 ");
                            v7_13.append(v3_18);
                            v7_13.append("（HTTP ");
                            v7_13.append(v4_4);
                            v7_13.append(v21);
                            v7_13.append(v2_7);
                            v7_13.append("，已收 chunks=");
                            v7_13.append(v5_16);
                            v7_13.append(" 文本");
                            v7_13.append(v6_13);
                            v7_13.append("字）行尾=[");
                            v7_13.append(v1_33);
                            v7_13.append(v19);
                            com.yunke.util.j.d(v7_13.toString());
                            throw v0_1;
                        }
                        if (v0_3 != null) {
                            v19 = v6_1;
                            try {
                                int v6_2 = kotlin.text.StringsKt.trim(v0_3).toString();
                            } catch (Object v0_1) {
                            }
                            if (v6_2.length() != 0) {
                                v26_1 = v15_1;
                                try {
                                    if (v13_0.size() < 3) {
                                        v13_0.add(kotlin.text.StringsKt.take(v6_2, 120));
                                    }
                                } catch (Object v0_1) {
                                    v2_3 = v3_7;
                                    v21 = v7_1;
                                }
                                if (v11_0.size() == 8) {
                                    v11_0.removeFirst();
                                }
                                v11_0.addLast(kotlin.text.StringsKt.take(v6_2, 300));
                                v27_1 = v13_0;
                                if (kotlin.text.StringsKt.startsWith$default(v6_2, v1_0, 0, 2, 0)) {
                                    Object v0_17 = kotlin.text.StringsKt.trim(kotlin.text.StringsKt.removePrefix(v6_2, v1_0)).toString();
                                    if (v0_17.length() != 0) {
                                        try {
                                            Object v0_20 = kotlin.Result.constructor-impl(((com.yunke.helper.assistreply.repository.AssistStreamChunk) com.yunke.helper.assistreply.repository.RealAssistAiRepository.f.fromJson(v0_17, com.yunke.helper.assistreply.repository.AssistStreamChunk)));
                                        } catch (Object v0_21) {
                                            v0_20 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_21));
                                        }
                                        if (kotlin.Result.isFailure-impl(v0_20)) {
                                            v0_20 = 0;
                                        }
                                        int v13_5;
                                        Object v0_23 = ((com.yunke.helper.assistreply.repository.AssistStreamChunk) v0_20);
                                        if (v0_23 == null) {
                                            v13_5 = 0;
                                        } else {
                                            v13_5 = v0_23.getType();
                                        }
                                        int v13_6;
                                        int v15_6;
                                        if (v13_5 == 0) {
                                            v13_6 = v26_1;
                                            v15_6 = v27_1;
                                            v20 = v1_0;
                                            v21 = v7_1;
                                            int v18 = 3;
                                            v1_2 = v25_2;
                                            if (v8_0 != null) {
                                                Object v0_25 = new StringBuilder();
                                                v0_25.append("AssistReply [AI] 解析失败行: ");
                                                v0_25.append(v6_2);
                                                com.yunke.util.j.d(v0_25.toString());
                                            }
                                        } else {
                                            int v22;
                                            int v15_7 = v13_5.hashCode();
                                            v20 = v1_0;
                                            v21 = v7_1;
                                            if (v15_7 == 100571) {
                                                v1_2 = v25_2;
                                                v22 = v26_1;
                                                v15_6 = v27_1;
                                                if (v13_5.equals("end")) {
                                                    v22.element = 1;
                                                    if (v8_0 != null) {
                                                        Object v0_27 = kotlin.text.StringsKt.take(v6_2, 500);
                                                        Throwable v1_5 = new StringBuilder();
                                                        v1_5.append("AssistReply [AI] 事件: end 原始行截500=");
                                                        v1_5.append(v0_27);
                                                        com.yunke.util.j.d(v1_5.toString());
                                                        Object v0_29 = v14_0.length();
                                                        Throwable v1_7 = new StringBuilder();
                                                        v1_7.append("AssistReply [AI] chunk全文(");
                                                        v1_7.append(v0_29);
                                                        v1_7.append("字)=");
                                                        v1_7.append(v14_0);
                                                        com.yunke.util.j.d(v1_7.toString());
                                                    }
                                                    Object v0_33 = new com.yunke.helper.assistreply.repository.AiGenerateChunk$Done(v5_1.l());
                                                    v9_1.a = v3_7;
                                                    v9_1.b = v14_0;
                                                    v9_1.c = v12_2;
                                                    v9_1.d = v10_1;
                                                    v9_1.e = v11_0;
                                                    v9_1.f = 0;
                                                    v9_1.g = 0;
                                                    v9_1.h = 0;
                                                    v9_1.i = 0;
                                                    v9_1.j = 0;
                                                    v9_1.k = v8_0;
                                                    v9_1.n = 3;
                                                    if (v2_3.emit(v0_33, v9_1) != v4_0) {
                                                        v2_3 = v3_7;
                                                        v1_2 = v8_0;
                                                        v5_1 = v10_1;
                                                        v4_1 = v11_0;
                                                        v8_2 = v12_2;
                                                        v9_3 = v14_0;
                                                        try {
                                                            kotlin.io.CloseableKt.closeFinally(v5_1, 0);
                                                            return kotlin.Unit.INSTANCE;
                                                        } catch (Object v0_1) {
                                                            v3_5 = v4_1;
                                                            v15_0 = v5_1;
                                                            v12_2 = v8_2;
                                                            v14_0 = v9_3;
                                                        }
                                                    } else {
                                                        return v4_0;
                                                    }
                                                } else {
                                                    Object v0_39 = v0_23.getType();
                                                    int v6_6 = kotlin.text.StringsKt.take(v6_2, 500);
                                                    int v7_10 = new StringBuilder();
                                                    v7_10.append("AssistReply [AI] 未知分片 type=");
                                                    v7_10.append(v0_39);
                                                    v7_10.append(" 原始行截500=");
                                                    v7_10.append(v6_6);
                                                    com.yunke.util.j.d(v7_10.toString());
                                                    v13_6 = v22;
                                                }
                                            } else {
                                                if (v15_7 == 94642797) {
                                                    if (v13_5.equals("chunk")) {
                                                        Object v0_36 = v0_23.getText();
                                                        if (v0_36 != null) {
                                                            if (v0_36.length() <= 0) {
                                                                v0_36 = 0;
                                                            } else {
                                                            }
                                                            if (v0_36 != null) {
                                                                v12_2.element = (v12_2.element + 1);
                                                                v14_0.append(v0_36);
                                                                Throwable v1_17 = new com.yunke.helper.assistreply.repository.AiGenerateChunk$Delta(v0_36);
                                                                v9_1.a = v2_3;
                                                                v9_1.b = v3_7;
                                                                v9_1.c = v5_1;
                                                                v15_0 = v27_1;
                                                                v9_1.d = v15_0;
                                                                v9_1.e = v14_0;
                                                                v6_0 = v26_1;
                                                                v9_1.f = v6_0;
                                                                v9_1.g = v12_2;
                                                                v9_1.h = v10_1;
                                                                v7_0 = v25_2;
                                                                v9_1.i = v7_0;
                                                                v9_1.j = v11_0;
                                                                v9_1.k = v8_0;
                                                                v9_1.n = 2;
                                                                if (v2_3.emit(v1_17, v9_1) != v4_0) {
                                                                    v3_3 = v2_3;
                                                                    v2_2 = v3_7;
                                                                    v1_1 = v8_0;
                                                                    v8_5 = v12_2;
                                                                    v12_1 = v5_1;
                                                                    v5_0 = v10_1;
                                                                    try {
                                                                        v3_7 = v2_2;
                                                                        v2_3 = v3_3;
                                                                        v10_1 = v5_0;
                                                                        v5_1 = v12_1;
                                                                        v13_0 = v15_0;
                                                                        v15_1 = v6_0;
                                                                        v12_2 = v8_5;
                                                                        v8_0 = v1_1;
                                                                        v1_2 = v7_0;
                                                                    } catch (Object v0_1) {
                                                                        v15_0 = v5_1;
                                                                        v12_2 = v8_0;
                                                                    }
                                                                    v25_2 = v1_2;
                                                                    v6_1 = v19;
                                                                    v1_0 = v20;
                                                                    v7_1 = v21;
                                                                }
                                                            }
                                                        }
                                                        v15_6 = v27_1;
                                                        v13_6 = v26_1;
                                                        v1_2 = v25_2;
                                                        v15_1 = v13_6;
                                                        v13_0 = v15_6;
                                                    } else {
                                                    }
                                                } else {
                                                    if (v15_7 == 109757538) {
                                                        if (v13_5.equals("start")) {
                                                            if (v8_0 != null) {
                                                                com.yunke.util.j.d("AssistReply [AI] 事件: start");
                                                            }
                                                            v1_2 = v25_2;
                                                            v13_6 = v26_1;
                                                            v15_6 = v27_1;
                                                        } else {
                                                        }
                                                    }
                                                }
                                                v1_2 = v25_2;
                                                v22 = v26_1;
                                                v15_6 = v27_1;
                                            }
                                        }
                                    }
                                } else {
                                    try {
                                        Object v0_45 = kotlin.Result.constructor-impl(((com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody) com.yunke.helper.assistreply.repository.RealAssistAiRepository.f.fromJson(v6_2, com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody)));
                                    } catch (Object v0_46) {
                                        v0_45 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v0_46));
                                    }
                                    if (kotlin.Result.isFailure-impl(v0_45)) {
                                        v0_45 = 0;
                                    }
                                    int v13_13;
                                    Object v0_48 = ((com.yunke.helper.assistreply.repository.RealAssistAiRepository$ApiErrorBody) v0_45);
                                    if (v0_48 == null) {
                                        v13_13 = 0;
                                    } else {
                                        v13_13 = v0_48.getCode();
                                    }
                                    if (v13_13 == 0) {
                                        if (v8_0 != null) {
                                            Object v0_50 = new StringBuilder();
                                            v0_50.append("AssistReply [AI] 非data行: ");
                                            v0_50.append(v6_2);
                                            com.yunke.util.j.d(v0_50.toString());
                                        }
                                    } else {
                                        Throwable v1_22 = v0_48.getCode();
                                        int v5_5 = v0_48.getMessage();
                                        int v6_8 = new StringBuilder();
                                        v6_8.append("AssistReply [AI] 后端业务错误 code=");
                                        v6_8.append(v1_22);
                                        v6_8.append(v7_1);
                                        v6_8.append(v5_5);
                                        com.yunke.util.j.d(v6_8.toString());
                                        int v5_7 = v0_48.getCode().intValue();
                                        Object v0_52 = v0_48.getMessage();
                                        if (v0_52 == null) {
                                            v0_52 = "后端业务失败";
                                        }
                                        Throwable v1_26 = new com.yunke.helper.assistreply.repository.AiGenerateChunk$Error(v5_7, v0_52);
                                        v9_1.a = v3_7;
                                        v9_1.b = v14_0;
                                        v9_1.c = v12_2;
                                        v9_1.d = v10_1;
                                        v9_1.e = v11_0;
                                        v9_1.f = 0;
                                        v9_1.g = 0;
                                        v9_1.h = 0;
                                        v9_1.i = 0;
                                        v9_1.j = 0;
                                        v9_1.k = v8_0;
                                        v9_1.n = 1;
                                        if (v2_3.emit(v1_26, v9_1) != v4_0) {
                                            v2_3 = v3_7;
                                            v1_2 = v8_0;
                                            v5_1 = v10_1;
                                            v4_1 = v11_0;
                                            v8_2 = v12_2;
                                            v9_3 = v14_0;
                                            try {
                                                kotlin.io.CloseableKt.closeFinally(v5_1, 0);
                                                return kotlin.Unit.INSTANCE;
                                            } catch (Object v0_1) {
                                                v3_5 = v4_1;
                                                v15_0 = v5_1;
                                                v21 = v7_1;
                                            }
                                        }
                                    }
                                }
                            } else {
                                v27_1 = v13_0;
                                v26_1 = v15_1;
                            }
                        } else {
                            kotlin.io.CloseableKt.closeFinally(v10_1, 0);
                            v1_23 = v6_1;
                            v0_53 = v12_2;
                            v10_1 = v13_0;
                            v8_4 = v15_1;
                            Throwable v1_29;
                            if (v0_53.element != 0) {
                                v1_29 = "";
                            } else {
                                int v3_11 = kotlin.collections.CollectionsKt.joinToString$default(v10_1, " | ", 0, 0, 0, 0, 0, 62, 0);
                                int v5_10 = new StringBuilder();
                                v5_10.append(" 首3行=[");
                                v5_10.append(v3_11);
                                v5_10.append(v1_23);
                                v1_29 = v5_10.toString();
                            }
                            int v3_12 = v8_4.element;
                            Object v0_57 = v0_53.element;
                            int v5_12 = new StringBuilder();
                            v5_12.append("AssistReply [AI] 流异常收尾 end=");
                            v5_12.append(v3_12);
                            v5_12.append(" chunks=");
                            v5_12.append(v0_57);
                            v5_12.append(v1_29);
                            com.yunke.util.j.d(v5_12.toString());
                            Object v0_60 = new com.yunke.helper.assistreply.repository.AiGenerateChunk$Error(-1, "流结束但未收到 end 事件");
                            v9_1.a = 0;
                            v9_1.b = 0;
                            v9_1.c = 0;
                            v9_1.d = 0;
                            v9_1.e = 0;
                            v9_1.f = 0;
                            v9_1.g = 0;
                            v9_1.h = 0;
                            v9_1.i = 0;
                            v9_1.j = 0;
                            v9_1.n = 4;
                            if (v2_3.emit(v0_60, v9_1) == v4_0) {
                                return v4_0;
                            }
                        }
                    }
                }
                v1_23 = "]";
                v10_1 = v3_9;
                v0_53 = v9_5;
                v9_1 = v2_1;
                v2_3 = p25;
            } else {
                try {
                    if (v5_2 == 1) {
                        v1_2 = v2_1.k;
                        v4_1 = ((kotlin.collections.ArrayDeque) v2_1.e);
                        v5_1 = ((java.io.Closeable) v2_1.d);
                        v8_2 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.c);
                        v9_3 = ((StringBuilder) v2_1.b);
                        v2_3 = ((okhttp3.Response) v2_1.a);
                        kotlin.ResultKt.throwOnFailure(v0_5);
                        v19 = "]";
                    } else {
                        if (v5_2 == 2) {
                            int v5_19 = v2_1.k;
                            int v13_23 = ((kotlin.collections.ArrayDeque) v2_1.j);
                            okhttp3.Response v14_3 = ((java.io.BufferedReader) v2_1.i);
                            int v15_10 = ((java.io.Closeable) v2_1.h);
                            v8_5 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.g);
                            int v11_8 = ((kotlin.jvm.internal.Ref$BooleanRef) v2_1.f);
                            int v10_8 = ((StringBuilder) v2_1.e);
                            okhttp3.Response v9_0 = ((java.util.List) v2_1.d);
                            v12_1 = ((com.yunke.helper.assistreply.repository.AiGenerateRequest) v2_1.c);
                            int v25_1 = ((okhttp3.Response) v2_1.b);
                            v3_3 = ((kotlinx.coroutines.flow.FlowCollector) v2_1.a);
                            try {
                                kotlin.ResultKt.throwOnFailure(v0_5);
                                v20 = "data:";
                                v1_1 = v5_19;
                                v19 = "]";
                                v21 = " ";
                                v6_0 = v11_8;
                                v11_0 = v13_23;
                                v7_0 = v14_3;
                                v5_0 = v15_10;
                                v15_0 = v9_0;
                                v14_0 = v10_8;
                                v9_1 = v2_1;
                                v2_2 = v25_1;
                            } catch (Object v0_2) {
                                v5_1 = v15_0;
                            } catch (Object v0_1) {
                                v2_3 = v25_1;
                                v1_2 = v5_0;
                                v19 = v6_0;
                                v21 = v7_0;
                                v12_2 = v8_5;
                                v14_0 = v10_8;
                                v3_5 = v13_23;
                            }
                        } else {
                            if (v5_2 == 3) {
                                v1_2 = v2_1.k;
                                v4_1 = ((kotlin.collections.ArrayDeque) v2_1.e);
                                v5_1 = ((java.io.Closeable) v2_1.d);
                                v8_2 = ((kotlin.jvm.internal.Ref$IntRef) v2_1.c);
                                v9_3 = ((StringBuilder) v2_1.b);
                                v2_3 = ((okhttp3.Response) v2_1.a);
                                kotlin.ResultKt.throwOnFailure(v0_5);
                                v19 = "]";
                                v21 = " ";
                            } else {
                                if (v5_2 != 4) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                } else {
                                    kotlin.ResultKt.throwOnFailure(v0_5);
                                }
                            }
                        }
                    }
                } catch (Object v0_1) {
                    v3_5 = v4_1;
                    v15_0 = v5_1;
                    v19 = "]";
                }
            }
        } catch (Object v0_2) {
        } catch (Object v0_64) {
            Throwable v1_28 = v0_64;
            try {
                throw v1_28;
            } catch (Object v0_65) {
                kotlin.io.CloseableKt.closeFinally(v5_1, v1_28);
                throw v0_65;
            }
        } catch (Object v0_63) {
            v1_28 = v0_63;
            v5_1 = v15_0;
        } catch (Object v0_56) {
            v1_28 = v0_56;
            v5_1 = v10_1;
        }
        return kotlin.Unit.INSTANCE;
    }

    public kotlinx.coroutines.flow.Flow a(com.yunke.helper.assistreply.repository.AiGenerateRequest p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "request");
        return kotlinx.coroutines.flow.FlowKt.flowOn(kotlinx.coroutines.flow.FlowKt.flow(new com.yunke.helper.assistreply.repository.RealAssistAiRepository$c(p3, 0)), kotlinx.coroutines.Dispatchers.getIO());
    }
}
