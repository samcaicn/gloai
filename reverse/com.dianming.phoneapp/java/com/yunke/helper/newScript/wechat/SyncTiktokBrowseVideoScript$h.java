package com.yunke.helper.newScript.wechat;
final class SyncTiktokBrowseVideoScript$h extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function1 {
    int a;

    SyncTiktokBrowseVideoScript$h(kotlin.coroutines.Continuation p2)
    {
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(kotlin.coroutines.Continuation p2)
    {
        return new com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$h(p2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.Continuation) p1));
    }

    public final Object invoke(kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.newScript.wechat.SyncTiktokBrowseVideoScript$h) this.create(p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.a != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.ResultKt.throwOnFailure(p2);
            return com.yunke.helper.newScript.core.StepResult$Success.b;
        }
    }
}
