package com.yunke.tingwuasr.sdk;
public final class TingwuSdk$start$1$1 implements com.yunke.tingwuasr.TingwuAsrManager$TingwuAsrListener {

    public TingwuSdk$start$1$1()
    {
        return;
    }

    public void onAsrComplete(String p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "lastStreamTaskId");
        com.yunke.tingwuasr.sdk.TingwuListener v0_1 = com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE;
        boolean v1_8 = new StringBuilder("ASR complete, lastStreamTaskId=");
        v1_8.append(p8);
        v0_1.i("TingwuSdk", v1_8.toString());
        if ((!com.yunke.tingwuasr.sdk.TingwuSdk.access$getSuppressStaleComplete$p()) && (((kotlin.text.StringsKt.isBlank(com.yunke.tingwuasr.sdk.TingwuSdk.access$getCurrentTaskId$p()) ^ 1) == 0) || (kotlin.text.StringsKt.O(p8, com.yunke.tingwuasr.sdk.TingwuSdk.access$getCurrentTaskId$p())))) {
            com.yunke.tingwuasr.sdk.TingwuListener v0_2 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
            if (v0_2 != null) {
                v0_2.onComplete(p8);
            }
            com.yunke.tingwuasr.sdk.TingwuSdk.access$setListener$p(0);
            return;
        } else {
            boolean v1_7 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getCurrentTaskId$p();
            boolean v3 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getSuppressStaleComplete$p();
            int v8_2 = androidx.constraintlayout.core.motion.utils.a.u("Dropped stale ASR complete: lastStreamTaskId=", p8, ", currentTaskId=", v1_7, ", suppressing=");
            v8_2.append(v3);
            v0_1.w("TingwuSdk", v8_2.toString());
            return;
        }
    }

    public void onAsrError(String p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "message");
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.e("TingwuSdk", g.m("Fatal ASR error, code=", p5, ", msg=", p6, " — session reset, caller may start() to rebuild"));
        com.yunke.tingwuasr.sdk.TingwuSdk.access$prepareForRebuild(com.yunke.tingwuasr.sdk.TingwuSdk.INSTANCE);
        com.yunke.tingwuasr.sdk.TingwuListener v0_2 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
        if (v0_2 != null) {
            v0_2.onError(p5, p6);
        }
        return;
    }

    public void onAsrReady()
    {
        com.yunke.tingwuasr.sdk.TingwuLog.INSTANCE.i("TingwuSdk", "ASR ready, notifying caller to start feeding audio");
        com.yunke.tingwuasr.sdk.TingwuListener v0_1 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
        if (v0_1 != null) {
            v0_1.onReady();
        }
        return;
    }

    public void onAsrResult(String p11, String p12, long p13, long p15, boolean p17, String p18)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "text");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "speakerId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p18, "streamTaskId");
        if (!p17) {
            com.yunke.tingwuasr.sdk.TranscriptResult v0_1 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
            if (v0_1 != null) {
                v0_1.onPartialResult(p11);
            }
        } else {
            com.yunke.tingwuasr.sdk.TingwuListener v8 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
            if (v8 != null) {
                com.yunke.tingwuasr.sdk.TranscriptResult v9 = new com.yunke.tingwuasr.sdk.TranscriptResult;
                v9(p11, p12, p13, p15, p18);
                v8.onResult(v9);
            }
        }
        return;
    }

    public void onSentenceEnd()
    {
        com.yunke.tingwuasr.sdk.TingwuListener v0 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
        if (v0 != null) {
            v0.onSentenceEnd();
        }
        return;
    }

    public void onSentenceStart()
    {
        com.yunke.tingwuasr.sdk.TingwuListener v0 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
        if (v0 != null) {
            v0.onSentenceStart();
        }
        return;
    }

    public void onVolumeChanged(float p2)
    {
        com.yunke.tingwuasr.sdk.TingwuListener v0 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
        if (v0 != null) {
            v0.onVolumeChanged(p2);
        }
        return;
    }

    public void onWarning(String p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        com.yunke.tingwuasr.sdk.TingwuListener v0_2 = com.yunke.tingwuasr.sdk.TingwuSdk.access$getListener$p();
        if (v0_2 != null) {
            v0_2.onWarning(p2, p3);
        }
        return;
    }
}
