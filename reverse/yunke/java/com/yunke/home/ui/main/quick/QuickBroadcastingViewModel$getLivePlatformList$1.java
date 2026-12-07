package com.yunke.home.ui.main.quick;
final class QuickBroadcastingViewModel$getLivePlatformList$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    Object L$0;
    int label;
    final synthetic com.yunke.home.ui.main.quick.QuickBroadcastingViewModel this$0;

    public QuickBroadcastingViewModel$getLivePlatformList$1(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getLivePlatformList$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getLivePlatformList$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_1;
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_3 = this.label;
        if (v1_3 == 0) {
            kotlin.e.b(p5);
            com.android.lib.base.data.Resource v5_1 = com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.b(this.this$0).v();
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v5_1));
            int v1_4 = com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.b(this.this$0);
            this.L$0 = v5_1;
            this.label = 1;
            int v1_5 = v1_4.G(this);
            if (v1_5 != v0_0) {
                v0_1 = v5_1;
                p5 = v1_5;
            } else {
                return v0_0;
            }
        } else {
            if (v1_3 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                v0_1 = ((java.util.List) this.L$0);
                kotlin.e.b(p5);
            }
        }
        if (((java.util.List) p5).size() != v0_1.size()) {
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.d(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p5)));
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }
}
