package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$autoRefresh$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$autoRefresh$1(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$autoRefresh$1 v0_1 = new com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$autoRefresh$1(this.this$0, p3);
        v0_1.L$0 = p2;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment$autoRefresh$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlinx.coroutines.m0 v1_1;
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlinx.coroutines.m0 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p6);
            v1_1 = ((kotlinx.coroutines.m0) this.L$0);
        } else {
            if (v1_2 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                v1_1 = ((kotlinx.coroutines.m0) this.L$0);
                kotlin.e.b(p6);
                Object v6_3 = com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.v0(this.this$0);
                if (v6_3 != null) {
                    v6_3.requestRender();
                }
            }
        }
        if (!kotlinx.coroutines.n0.e(v1_1)) {
            return kotlin.l.a;
        } else {
            this.L$0 = v1_1;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(30, this) != v0) {
            } else {
                return v0;
            }
        }
    }
}
