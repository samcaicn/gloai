package com.yunke.helper.script.tiktok;
final class TokerTiktokVideoScript$c0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.script.tiktok.TokerTiktokVideoScript b;

    TokerTiktokVideoScript$c0(com.yunke.helper.script.tiktok.TokerTiktokVideoScript p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c0(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.script.tiktok.TokerTiktokVideoScript$c0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            com.yunke.helper.utils.AppUtils.a.v();
            com.yunke.helper.script.tiktok.TokerTiktokVideoScript.m0(this.b, "启动抖音中，请稍等...");
            return kotlin.Unit.INSTANCE;
        }
    }
}
