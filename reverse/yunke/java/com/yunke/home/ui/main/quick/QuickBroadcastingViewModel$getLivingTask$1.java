package com.yunke.home.ui.main.quick;
final class QuickBroadcastingViewModel$getLivingTask$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.quick.QuickBroadcastingViewModel this$0;

    public QuickBroadcastingViewModel$getLivingTask$1(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getLivingTask$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getLivingTask$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        Object[] v1_1 = this.label;
        com.yunke.home.model.vo.LivingVO v2_2 = 0;
        if (v1_1 == null) {
            kotlin.e.b(p12);
            com.android.lib.base.data.Resource v12_5 = kotlinx.coroutines.x0.b();
            Object[] v1_0 = new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$getLivingTask$1$livingVO$1(0);
            this.label = 1;
            p12 = kotlinx.coroutines.g.e(v12_5, v1_0, this);
            if (p12 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v11_5 = new IllegalStateException;
                v11_5("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_5;
            } else {
                kotlin.e.b(p12);
            }
        }
        if (((com.yunke.api.live.model.LiveInfo) p12) != null) {
            String v0_7;
            String v0_3 = ((System.currentTimeMillis() - com.yunke.base.YKAppContext.Companion.getContext().getLiveService().getStartLiveTime()) / ((long) 1000));
            long v6 = (v0_3 / ((long) 3600));
            String v0_4 = (v0_3 % ((long) 3600));
            long v8 = (v0_4 / ((long) 60));
            com.yunke.home.model.vo.LivingVO v2_7 = v6 cmp 0;
            if ((v2_7 > null) || (v8 > 0)) {
                if (v2_7 > null) {
                    v0_7 = String.format(java.util.Locale.ROOT, "已开始%d小时%d分钟", java.util.Arrays.copyOf(new Object[] {d4.a.d(v6), d4.a.d(v8)}), 2));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "format(...)");
                } else {
                    v0_7 = String.format(java.util.Locale.ROOT, "已开始%d分钟", java.util.Arrays.copyOf(new Object[] {d4.a.d(v8)}), 1));
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "format(...)");
                }
            } else {
                v0_7 = String.format(java.util.Locale.ROOT, "已开始%d秒", java.util.Arrays.copyOf(new Object[] {d4.a.d((v0_4 % ((long) 60)))}), 1));
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "format(...)");
            }
            v2_2 = new com.yunke.home.model.vo.LivingVO(((com.yunke.api.live.model.LiveInfo) p12), v0_7);
        }
        if (v2_2 != null) {
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(v2_2));
            return kotlin.l.a;
        } else {
            com.yunke.home.ui.main.quick.QuickBroadcastingViewModel.c(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.noData());
            return kotlin.l.a;
        }
    }
}
