package com.yunke.tingwuasr.sdk;
public final class TingwuListener$DefaultImpls {

    public static void onComplete(com.yunke.tingwuasr.sdk.TingwuListener p0, String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "lastStreamTaskId");
        return;
    }

    public static synthetic void onComplete$default(com.yunke.tingwuasr.sdk.TingwuListener p0, String p1, int p2, Object p3)
    {
        if (p3 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onComplete");
        } else {
            if ((p2 & 1) != 0) {
                p1 = "";
            }
            p0.onComplete(p1);
            return;
        }
    }

    public static void onPartialResult(com.yunke.tingwuasr.sdk.TingwuListener p0, String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "text");
        return;
    }

    public static void onSentenceEnd(com.yunke.tingwuasr.sdk.TingwuListener p0)
    {
        return;
    }

    public static void onSentenceStart(com.yunke.tingwuasr.sdk.TingwuListener p0)
    {
        return;
    }

    public static void onTaskStarted(com.yunke.tingwuasr.sdk.TingwuListener p0, String p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "taskId");
        return;
    }

    public static void onVolumeChanged(com.yunke.tingwuasr.sdk.TingwuListener p0, float p1)
    {
        return;
    }

    public static void onWarning(com.yunke.tingwuasr.sdk.TingwuListener p0, String p1, String p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "code");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        return;
    }
}
