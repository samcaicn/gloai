package com.yunke.home;
final class YKHomeUIService$onNotifySaveStartLiveFromLiveProcess$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $liveInfoJson;
    int label;

    public YKHomeUIService$onNotifySaveStartLiveFromLiveProcess$1(String p1, kotlin.coroutines.c p2)
    {
        this.$liveInfoJson = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.YKHomeUIService$onNotifySaveStartLiveFromLiveProcess$1(this.$liveInfoJson, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.YKHomeUIService$onNotifySaveStartLiveFromLiveProcess$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.HomeLiveRepository v1_2 = this.label;
        try {
            if (v1_2 == null) {
                kotlin.e.b(p5);
                timber.log.Timber$a v5_2 = ((com.yunke.api.live.model.LiveInfo) com.yunke.base.utils.JsonUtils.a.a(this.$liveInfoJson, com.yunke.api.live.model.LiveInfo));
                if (v5_2 != null) {
                    com.yunke.home.data.HomeLiveRepository v1_1 = new com.yunke.home.data.HomeLiveRepository();
                    this.label = 1;
                    if (v1_1.v(v5_2, this) == v0_0) {
                        return v0_0;
                    }
                } else {
                    return kotlin.l.a;
                }
            } else {
                if (v1_2 != 1) {
                    Object v4_3 = new IllegalStateException;
                    v4_3("call to \'resume\' before \'invoke\' with coroutine");
                    throw v4_3;
                } else {
                    kotlin.e.b(p5);
                }
            }
        } catch (Object v4_4) {
            Object[] v0_2 = new Object[0];
            timber.log.Timber.a.t(v4_4, "onNotifySaveStartLiveFromLiveProcess", v0_2);
        }
        return kotlin.l.a;
    }
}
