package com.yunke.lib_call.window;
final class CallingWindow$applyCallAudio$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int label;

    public CallingWindow$applyCallAudio$1(kotlin.coroutines.Continuation p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p1, kotlin.coroutines.Continuation p2)
    {
        this = new com.yunke.lib_call.window.CallingWindow$applyCallAudio$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.lib_call.window.CallingWindow$applyCallAudio$1) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.ResultKt.throwOnFailure(p6);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.delay(1000, this) == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                br2.j("call to \'resume\' before \'invoke\' with coroutine");
                return 0;
            } else {
                kotlin.ResultKt.throwOnFailure(p6);
            }
        }
        com.yunke.lib_common.util.LogUtil.w("AudioSetting", "setMicrophoneMute 延迟1秒后 开启静音");
        kotlin.Unit v5_5 = com.yunke.lib_call.CallApp.INSTANCE.getContext();
        v5_5.getClass();
        y35.z0(v5_5, 1);
        return kotlin.Unit.INSTANCE;
    }
}
