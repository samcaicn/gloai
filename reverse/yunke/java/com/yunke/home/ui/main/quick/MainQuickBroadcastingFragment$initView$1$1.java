package com.yunke.home.ui.main.quick;
final class MainQuickBroadcastingFragment$initView$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment this$0;

    public MainQuickBroadcastingFragment$initView$1$1(com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$initView$1$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment$initView$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        long v1_1 = this.label;
        if (v1_1 == 0) {
            kotlin.e.b(p6);
            long v1_2 = com.yunke.base.YKAppContext.Companion;
            com.android.lib.base.utils.l.a.d(v1_2.getContext(), "仅结束直播任务！若直播平台未关播，请手动去关播！");
            v1_2.getContext().getLiveService().stopCurrentLiveWithOutRpa();
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(100, this) == v0) {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        com.yunke.home.ui.main.quick.MainQuickBroadcastingFragment.D(this.this$0).o();
        return kotlin.l.a;
    }
}
