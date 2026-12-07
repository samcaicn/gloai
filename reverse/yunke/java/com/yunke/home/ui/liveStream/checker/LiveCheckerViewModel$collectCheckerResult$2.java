package com.yunke.home.ui.liveStream.checker;
final class LiveCheckerViewModel$collectCheckerResult$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.q {
    synthetic Object L$0;
    int label;

    public LiveCheckerViewModel$collectCheckerResult$2(kotlin.coroutines.c p2)
    {
        super(3, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2, Object p3)
    {
        return this.invoke(((kotlinx.coroutines.flow.d) p1), ((Throwable) p2), ((kotlin.coroutines.c) p3));
    }

    public final Object invoke(kotlinx.coroutines.flow.d p1, Throwable p2, kotlin.coroutines.c p3)
    {
        Object v0_0 = new com.yunke.home.ui.liveStream.checker.LiveCheckerViewModel$collectCheckerResult$2;
        v0_0(p3);
        v0_0.L$0 = p2;
        return v0_0.invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v1_2 = new IllegalStateException;
            v1_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_2;
        } else {
            kotlin.e.b(p2);
            timber.log.Timber.a.s(((Throwable) this.L$0));
            return kotlin.l.a;
        }
    }
}
