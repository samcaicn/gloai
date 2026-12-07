package com.yunke.live.interaction;
public final class MinuteMetrics$Companion {

    private MinuteMetrics$Companion()
    {
        return;
    }

    public synthetic MinuteMetrics$Companion(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public final String formatTime(long p3)
    {
        String v2_0 = new java.text.SimpleDateFormat;
        v2_0("HH:mm:ss", java.util.Locale.getDefault());
        String v2_1 = v2_0.format(new java.util.Date(p3));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "format(...)");
        return v2_1;
    }
}
