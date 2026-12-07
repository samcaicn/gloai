package com.yunke.module_api.bean;
public final class HangupMetricType {
    public static final int DEFAULT_DURATION = 60;
    public static final int DEFAULT_ROUNDS = 5;
    public static final String DURATION = "duration";
    public static final com.yunke.module_api.bean.HangupMetricType INSTANCE = None;
    public static final int MAX_DURATION = 300;
    public static final int MAX_ROUNDS = 20;
    public static final int MIN_DURATION = 1;
    public static final int MIN_ROUNDS = 1;
    public static final String ROUNDS = "rounds";

    static HangupMetricType()
    {
        com.yunke.module_api.bean.HangupMetricType.INSTANCE = new com.yunke.module_api.bean.HangupMetricType();
        return;
    }

    private HangupMetricType()
    {
        return;
    }

    public final int coerceValue(String p1, int p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p1, "duration")) {
            return kotlin.ranges.RangesKt.coerceIn(p2, 1, 20);
        } else {
            return kotlin.ranges.RangesKt.coerceIn(p2, 1, 300);
        }
    }

    public final int defaultValue(String p1)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p1, "duration")) {
            return 5;
        } else {
            return 60;
        }
    }
}
