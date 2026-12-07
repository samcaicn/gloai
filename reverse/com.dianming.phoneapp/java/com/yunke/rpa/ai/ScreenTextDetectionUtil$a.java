package com.yunke.rpa.ai;
final class ScreenTextDetectionUtil$a extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.rpa.ai.ScreenTextDetectionUtil$a a;

    static ScreenTextDetectionUtil$a()
    {
        com.yunke.rpa.ai.ScreenTextDetectionUtil$a.a = new com.yunke.rpa.ai.ScreenTextDetectionUtil$a();
        return;
    }

    ScreenTextDetectionUtil$a()
    {
        super(1);
        return;
    }

    public final Float a(kotlin.text.MatchResult p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Float.valueOf(Float.parseFloat(p2.getValue()));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((kotlin.text.MatchResult) p1));
    }
}
