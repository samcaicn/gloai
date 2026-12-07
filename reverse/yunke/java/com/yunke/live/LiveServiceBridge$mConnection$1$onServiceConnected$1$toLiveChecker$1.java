package com.yunke.live;
final class LiveServiceBridge$mConnection$1$onServiceConnected$1$toLiveChecker$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveInfo;
    int label;

    public LiveServiceBridge$mConnection$1$onServiceConnected$1$toLiveChecker$1(String p1, kotlin.coroutines.c p2)
    {
        this.$liveInfo = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$toLiveChecker$1(this.$liveInfo, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.LiveServiceBridge$mConnection$1$onServiceConnected$1$toLiveChecker$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        com.yunke.api.home.b v0_0 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p4);
            com.yunke.base.YKAppContext.Companion.getContext().startMainProcess();
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(2000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v3_1 = new IllegalStateException;
                v3_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_1;
            } else {
                kotlin.e.b(p4);
            }
        }
        try {
            kotlin.l v3_4 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.a(this.$liveInfo, com.yunke.api.live.model.LiveInfo));
        } catch (kotlin.l v3_6) {
            timber.log.Timber.a.v("LiveServiceBridge").s(v3_6);
            return kotlin.l.a;
        }
        if (v3_4 != null) {
            com.yunke.base.YKAppContext v4_4 = com.yunke.base.YKAppContext.Companion;
            v4_4.getContext().getHomeUIService().e(v4_4.getContext(), v3_4);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
