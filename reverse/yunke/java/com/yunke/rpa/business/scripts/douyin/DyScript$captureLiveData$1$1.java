package com.yunke.rpa.business.scripts.douyin;
final class DyScript$captureLiveData$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveTaskId;
    final synthetic long $taskId;
    Object L$0;
    int label;

    public DyScript$captureLiveData$1$1(long p1, String p3, kotlin.coroutines.c p4)
    {
        this.$taskId = p1;
        this.$liveTaskId = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$1$1(this.$taskId, this.$liveTaskId, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.scripts.douyin.DyScript$captureLiveData$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p23)
    {
        kotlin.l v0_2;
        String v1_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.live.YKLiveService v2_4 = this.label;
        if (v2_4 == null) {
            kotlin.e.b(p23);
            long v5_0 = new Object[0];
            timber.log.Timber.a.v("DY").a("触发直播结束页面", v5_0);
            com.yunke.rpa.business.scripts.douyin.m.a = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.c = 0;
            com.google.android.accessibility.selecttospeak.SelectToSpeakServiceSelectToSpeakService.d = 0;
            com.yunke.live.YKLiveService.Companion.getInstance().stopCurrentLive();
            com.yunke.rpa.model.db.EndLiveEntity v4_2 = new com.yunke.rpa.model.db.EndLiveEntity(this.$taskId, this.$liveTaskId, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16380, 0);
            this.L$0 = v4_2;
            this.label = 1;
            if (com.yunke.rpa.data.d.e(v4_2, this) != v1_0) {
                v0_2 = v4_2;
            } else {
                return v1_0;
            }
        } else {
            if (v2_4 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                v0_2 = ((com.yunke.rpa.model.db.EndLiveEntity) this.L$0);
                kotlin.e.b(p23);
            }
        }
        com.yunke.rpa.business.d.e(v0_2);
        com.yunke.rpa.business.scripts.douyin.m.u();
        return kotlin.l.a;
    }
}
