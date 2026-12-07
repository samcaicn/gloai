package com.yunke.rpa.ai;
final class ScreenTextDetectionUtil$d extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object a;
    synthetic Object b;
    final synthetic com.yunke.rpa.ai.ScreenTextDetectionUtil c;
    int d;

    ScreenTextDetectionUtil$d(com.yunke.rpa.ai.ScreenTextDetectionUtil p1, kotlin.coroutines.Continuation p2)
    {
        this.c = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p12)
    {
        this.b = p12;
        this.d = (this.d | -2147483648);
        return com.yunke.rpa.ai.ScreenTextDetectionUtil.access$getNewAiPositionWithTimeoutAdvanced(this.c, 0, 0, 0, 0, 0, 0, 0, 0, 0, this);
    }
}
