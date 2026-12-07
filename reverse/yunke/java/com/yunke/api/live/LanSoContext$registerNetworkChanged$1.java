package com.yunke.api.live;
final class LanSoContext$registerNetworkChanged$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic android.app.Application $application;
    int label;

    public LanSoContext$registerNetworkChanged$1(android.app.Application p1, kotlin.coroutines.c p2)
    {
        this.$application = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.api.live.LanSoContext$registerNetworkChanged$1(this.$application, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.api.live.LanSoContext$registerNetworkChanged$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.LanSoContext$registerNetworkChanged$1$a v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p6);
            String v6_4 = kotlinx.coroutines.flow.e.f(kotlinx.coroutines.flow.e.m(new com.yunke.api.live.LanSoContext$registerNetworkChanged$1$invokeSuspend$$inlined$filter$1(com.android.sdk.net.NetContext.Companion.get().networkMonitor().isNetworkConnectFlow()), 800), new com.yunke.api.live.LanSoContext$registerNetworkChanged$1$2(0));
            com.yunke.api.live.LanSoContext$registerNetworkChanged$1$a v1_6 = new com.yunke.api.live.LanSoContext$registerNetworkChanged$1$a(this.$application);
            this.label = 1;
            if (v6_4.collect(v1_6, this) == v0) {
                return v0;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v5_2 = new IllegalStateException;
                v5_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_2;
            } else {
                kotlin.e.b(p6);
            }
        }
        return kotlin.l.a;
    }
}
