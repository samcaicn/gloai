package com.yunke.helper.assistreply;
public final class AssistTrack {
    public static final com.yunke.helper.assistreply.AssistTrack a;
    public static final int b;

    static AssistTrack()
    {
        com.yunke.helper.assistreply.AssistTrack.a = new com.yunke.helper.assistreply.AssistTrack();
        return;
    }

    private AssistTrack()
    {
        return;
    }

    private final void d(android.content.Context p2, String p3, kotlin.jvm.functions.Function1 p4)
    {
        if (p2 != null) {
            try {
                java.util.LinkedHashMap v0_1 = new java.util.LinkedHashMap();
                p4.invoke(v0_1);
                com.umeng.analytics.MobclickAgent.onEvent(p2, p3, v0_1);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                return;
            } catch (Object v2_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v2_3));
            }
        }
        return;
    }

    public final void a(android.content.Context p3)
    {
        if (p3 != null) {
            try {
                com.umeng.analytics.MobclickAgent.onEvent(p3, "assist_auto_pause", new java.util.LinkedHashMap());
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (Object v3_3) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v3_3));
            }
        }
        return;
    }

    public final void b(android.content.Context p4, String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "targetForm");
        if (p4 != null) {
            try {
                java.util.LinkedHashMap v2_1 = new java.util.LinkedHashMap();
                v2_1.put("targetForm", p5);
                com.umeng.analytics.MobclickAgent.onEvent(p4, "assist_collapse", v2_1);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (Object v4_1) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_1));
            }
        }
        return;
    }

    public final void c(android.content.Context p6, long p7)
    {
        if (p6 != null) {
            String v7_2;
            java.util.LinkedHashMap v1_1 = new java.util.LinkedHashMap();
            if (p7 >= 50) {
                if (p7 >= 100) {
                    if (p7 >= 300) {
                        v7_2 = "300+";
                    } else {
                        v7_2 = "100-300";
                    }
                } else {
                    v7_2 = "50-100";
                }
            } else {
                v7_2 = "<50";
            }
            v1_1.put("bucket", v7_2);
            com.umeng.analytics.MobclickAgent.onEvent(p6, "assist_extract_cost", v1_1);
            kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
        }
        return;
    }

    public final void e(android.content.Context p5, String p6, String p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "chatType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "startSource");
        if (p5 != null) {
            try {
                java.util.LinkedHashMap v3_1 = new java.util.LinkedHashMap();
                v3_1.put("chatType", p6);
                v3_1.put("startSource", p7);
                com.umeng.analytics.MobclickAgent.onEvent(p5, "assist_start", v3_1);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (Object v5_2) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_2));
            }
        }
        return;
    }

    public final void f(android.content.Context p4, boolean p5, long p6)
    {
        if (p4 != null) {
            try {
                java.util.LinkedHashMap v1_1 = new java.util.LinkedHashMap();
                v1_1.put("isLatest", String.valueOf(p5));
                v1_1.put("cardAgeMs", String.valueOf(p6));
                com.umeng.analytics.MobclickAgent.onEvent(p4, "suggestion_copy", v1_1);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (Object v4_2) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_2));
            }
        }
        return;
    }

    public final void g(android.content.Context p4, long p5, int p7, int p8)
    {
        if (p4 != null) {
            try {
                java.util.LinkedHashMap v1_1 = new java.util.LinkedHashMap();
                v1_1.put("costMs", String.valueOf(p5));
                v1_1.put("charCount", String.valueOf(p7));
                v1_1.put("basisCount", String.valueOf(p8));
                com.umeng.analytics.MobclickAgent.onEvent(p4, "suggestion_ready", v1_1);
                kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            } catch (Object v4_2) {
                kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v4_2));
            }
        }
        return;
    }
}
