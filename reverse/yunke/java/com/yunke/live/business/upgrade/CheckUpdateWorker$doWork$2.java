package com.yunke.live.business.upgrade;
final class CheckUpdateWorker$doWork$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.business.upgrade.CheckUpdateWorker this$0;

    public CheckUpdateWorker$doWork$2(com.yunke.live.business.upgrade.CheckUpdateWorker p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$2(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.upgrade.CheckUpdateWorker$doWork$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p2)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v1_4 = new IllegalStateException;
            v1_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v1_4;
        } else {
            kotlin.e.b(p2);
            try {
                com.android.lib.base.utils.l.a.d(com.yunke.live.business.upgrade.CheckUpdateWorker.access$getContext$p(this.this$0), "导播台正在静默升级...");
            } catch (kotlin.l v1_2) {
                timber.log.Timber.a.s(v1_2);
            }
            return kotlin.l.a;
        }
    }
}
