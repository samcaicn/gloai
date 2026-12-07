package com.yunke.helper.provider;
public final class ExternalTaskDispatcher {
    public static final com.yunke.helper.provider.ExternalTaskDispatcher$Companion c = None;
    public static final int d = 0;
    private static final long e = 2000;
    private static final int f = 100;
    private static final java.util.LinkedHashMap g;
    private final com.yunke.helper.provider.ExternalTaskOrchestrator a;
    private final com.yunke.util.InjectHostBridge b;

    static ExternalTaskDispatcher()
    {
        com.yunke.helper.provider.ExternalTaskDispatcher.c = new com.yunke.helper.provider.ExternalTaskDispatcher$Companion(0);
        com.yunke.helper.provider.ExternalTaskDispatcher.d = 8;
        com.yunke.helper.provider.ExternalTaskDispatcher.g = new java.util.LinkedHashMap();
        return;
    }

    public ExternalTaskDispatcher(com.yunke.helper.provider.ExternalTaskOrchestrator p2, com.yunke.util.InjectHostBridge p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "orchestrator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "hostBridge");
        this.a = p2;
        this.b = p3;
        return;
    }

    public static final synthetic java.util.LinkedHashMap a()
    {
        return com.yunke.helper.provider.ExternalTaskDispatcher.g;
    }

    private final android.os.Bundle b(String p4)
    {
        android.os.Bundle v0_1 = new StringBuilder();
        v0_1.append("createErrorBundle--");
        v0_1.append(p4);
        com.yunke.util.j.c("ExternalTaskDispatcher", v0_1.toString());
        android.os.Bundle v0_2 = new android.os.Bundle();
        v0_2.putInt("code", 1);
        v0_2.putString("message", p4);
        v0_2.putBoolean("accepted", 0);
        return v0_2;
    }

    private final android.os.Bundle d(String p4, android.os.Bundle p5)
    {
        if ((!this.f(p4)) || (!this.e(p4, p5))) {
            String v0_7 = this.b;
            android.app.Application v1 = com.yunke.helper.UiApp.mContext;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "mContext");
            com.yunke.util.InjectSdkHelper.h(v0_7, v1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, "submit_add_friend")) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p4, "submit_wechat_search_and_send")) {
                    StringBuilder v5_2 = new StringBuilder();
                    v5_2.append("不支持的method:");
                    v5_2.append(p4);
                    return this.b(v5_2.toString());
                } else {
                    return this.a.g(p5);
                }
            } else {
                return this.a.f(p5);
            }
        } else {
            return this.b("请求过于频繁，请稍后再试");
        }
    }

    private final boolean e(String p3, android.os.Bundle p4)
    {
        int v4_1 = p4.getString("request_id");
        if (v4_1 != 0) {
            if (kotlin.text.StringsKt.isBlank(v4_1)) {
                v4_1 = 0;
            }
            if (v4_1 != 0) {
                StringBuilder v1_1 = new StringBuilder();
                v1_1.append(p3);
                v1_1.append(":");
                v1_1.append(v4_1);
                return com.yunke.helper.provider.ExternalTaskDispatcher$Companion.a(com.yunke.helper.provider.ExternalTaskDispatcher.c, v1_1.toString());
            }
        }
        return 0;
    }

    private final boolean f(String p2)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2, "submit_add_friend")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "submit_wechat_search_and_send"))) {
            return 0;
        } else {
            return 1;
        }
    }

    public final android.os.Bundle c(String p4, android.os.Bundle p5)
    {
        android.os.Bundle v1_0 = "参数不合法";
        if (p5 != null) {
            if (p4 != null) {
                if (!kotlin.text.StringsKt.isBlank(p4)) {
                    return this.d(p4, p5);
                } else {
                }
            }
            return this.b("method不能为空");
        } else {
            return this.b("参数不合法");
        }
        return android.os.Bundle v4_7;
    }
}
