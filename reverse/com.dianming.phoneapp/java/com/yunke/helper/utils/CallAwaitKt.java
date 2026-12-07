package com.yunke.helper.utils;
public final class CallAwaitKt {

    public static final synthetic Object access$awaitViaCB(retrofit2.Call p0, kotlin.jvm.functions.Function2 p1, kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.utils.CallAwaitKt.awaitViaCB(p0, p1, p2);
    }

    public static final Object awaitBody(retrofit2.Call p1, kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.utils.CallAwaitKt.awaitViaCB(p1, com.yunke.helper.utils.CallAwaitKt$a.a, p2);
    }

    public static final Object awaitCB(retrofit2.Call p1, kotlin.coroutines.Continuation p2)
    {
        return com.yunke.helper.utils.CallAwaitKt.awaitViaCB(p1, com.yunke.helper.utils.CallAwaitKt$b.a, p2);
    }

    private static final Object awaitViaCB(retrofit2.Call p3, kotlin.jvm.functions.Function2 p4, kotlin.coroutines.Continuation p5)
    {
        kotlinx.coroutines.CancellableContinuationImpl v0_1 = new kotlinx.coroutines.CancellableContinuationImpl(kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(p5), 1);
        v0_1.initCancellability();
        p3.enqueue(new com.yunke.helper.utils.CallAwaitKt$awaitViaCB$2$1(v0_1, p4));
        v0_1.invokeOnCancellation(new com.yunke.helper.utils.CallAwaitKt$c(p3));
        Object v3_1 = v0_1.getResult();
        if (v3_1 == kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(p5);
        }
        return v3_1;
    }
}
