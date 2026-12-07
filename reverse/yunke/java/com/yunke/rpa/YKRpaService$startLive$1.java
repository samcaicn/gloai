package com.yunke.rpa;
final class YKRpaService$startLive$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic com.yunke.api.live.model.LiveInfo $liveInfo;
    int label;

    public YKRpaService$startLive$1(com.yunke.api.live.model.LiveInfo p1, kotlin.coroutines.c p2)
    {
        this.$liveInfo = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.YKRpaService$startLive$1(this.$liveInfo, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.YKRpaService$startLive$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v4_1 = new IllegalStateException;
            v4_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v4_1;
        } else {
            kotlin.e.b(p5);
            com.yunke.base.YKAppContext v5_2 = this.$liveInfo.getTaskInfo().getLiveUrl();
            if ((v5_2 != null) && (v5_2.length() != 0)) {
                String v0_3 = this.$liveInfo.getTaskInfo().getLiveUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                if (com.yunke.base.utils.u.a.a(v0_3)) {
                    com.yunke.base.YKAppContext v5_7 = com.yunke.base.YKAppContext.Companion.getContext();
                    String v0_6 = this.$liveInfo.getTaskInfo().getLiveUrl();
                    String v1_0 = System.currentTimeMillis();
                    StringBuilder v3_1 = new StringBuilder();
                    v3_1.append(v1_0);
                    v3_1.append(".jpg");
                    com.yunke.base.utils.m.b(v5_7, v0_6, v3_1.toString());
                }
            }
            com.yunke.rpa.business.d.i(this.$liveInfo);
            return kotlin.l.a;
        }
    }
}
