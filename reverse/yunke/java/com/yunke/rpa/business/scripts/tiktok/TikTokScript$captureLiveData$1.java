package com.yunke.rpa.business.scripts.tiktok;
final class TikTokScript$captureLiveData$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveTaskId;
    final synthetic long $taskId;
    int label;

    public TikTokScript$captureLiveData$1(long p1, String p3, kotlin.coroutines.c p4)
    {
        this.$taskId = p1;
        this.$liveTaskId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.scripts.tiktok.TikTokScript$captureLiveData$1(this.$taskId, this.$liveTaskId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.tiktok.TikTokScript$captureLiveData$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p21)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
        } else {
            kotlin.e.b(p21);
            com.yunke.rpa.business.d.e(new com.yunke.rpa.model.db.EndLiveEntity(this.$taskId, this.$liveTaskId, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16380, 0));
            com.yunke.rpa.business.scripts.tiktok.b.k();
            return kotlin.l.a;
        }
    }
}
