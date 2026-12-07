package com.yunke.base.probe;
public final class l {
    public static final com.yunke.base.probe.l a;

    static l()
    {
        com.yunke.base.probe.l.a = new com.yunke.base.probe.l();
        return;
    }

    private l()
    {
        return;
    }

    public final long a(android.content.Context p2)
    {
        try {
            return p2.getPackageManager().getPackageInfo(p2.getPackageName(), 0).getLongVersionCode();
        } catch (Throwable) {
            return 0;
        }
    }

    public final String b(android.content.Context p3)
    {
        try {
            String v3_3 = p3.getPackageManager().getPackageInfo(p3.getPackageName(), 0).versionName;
        } catch (Throwable) {
            return "";
        }
        if (v3_3 != null) {
            return v3_3;
        } else {
            return "";
        }
    }

    public final String c(String p3, boolean p4, long p5, long p7, String p9, String p10, String p11, String p12, String p13, int p14, String p15)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "taskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "liveTaskId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "platform");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "ratioType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "renderFormat");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "configFingerprint");
        org.json.JSONObject v0_3 = new org.json.JSONObject();
        v0_3.put("session_id", p3);
        v0_3.put("stage", "B");
        v0_3.put("adopted_pending", p4);
        v0_3.put("live_start_ms", p5);
        v0_3.put("live_stop_ms", p7);
        v0_3.put("task_id", p9);
        v0_3.put("live_task_id", p10);
        v0_3.put("platform", p11);
        v0_3.put("ratio_type", p12);
        v0_3.put("render_format", p13);
        v0_3.put("component_count", p14);
        v0_3.put("config_fingerprint", p15);
        v0_3.put("metric", 1);
        v0_3.put("canonical_long_side", 512);
        String v2_9 = v0_3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "toString(...)");
        return v2_9;
    }

    public final String d(String p2, long p3, long p5, String p7, int p8, int p9, int p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "stopReason");
        String v1_3 = new org.json.JSONObject;
        v1_3();
        v1_3.put("session_id", p2);
        v1_3.put("stage", "A");
        v1_3.put("started_ms", p3);
        v1_3.put("stopped_ms", p5);
        v1_3.put("stop_reason", p7);
        v1_3.put("display_w", p8);
        v1_3.put("display_h", p9);
        v1_3.put("canvas_w", p10);
        v1_3.put("canvas_h", p11);
        v1_3.put("metric", 1);
        String v1_2 = v1_3.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "toString(...)");
        return v1_2;
    }

    public final String e(android.content.Context p5, String p6, long p7, String p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "sessionId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "origin");
        org.json.JSONObject v1_1 = new org.json.JSONObject();
        v1_1.put("schema", 2);
        v1_1.put("metric", 1);
        v1_1.put("session_id", p6);
        v1_1.put("created_ms", p7);
        v1_1.put("origin", p9);
        v1_1.put("app_version", this.b(p5));
        v1_1.put("version_code", this.a(p5));
        String v4_2 = android.os.Build.MODEL;
        String v5_1 = "";
        if (v4_2 == null) {
            v4_2 = "";
        }
        v1_1.put("device_model", v4_2);
        String v4_3 = android.os.Build.BRAND;
        if (v4_3 == null) {
            v4_3 = "";
        }
        v1_1.put("device_brand", v4_3);
        String v4_4 = android.os.Build.FINGERPRINT;
        if (v4_4 != null) {
            v5_1 = v4_4;
        }
        v1_1.put("build_fingerprint", v5_1);
        v1_1.put("android_sdk", android.os.Build$VERSION.SDK_INT);
        v1_1.put("canonical_long_side", 512);
        v1_1.put("color_long_side", 256);
        String v4_9 = v1_1.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "toString(...)");
        return v4_9;
    }
}
