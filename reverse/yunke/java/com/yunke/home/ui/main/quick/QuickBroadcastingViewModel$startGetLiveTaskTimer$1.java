package com.yunke.home.ui.main.quick;
final class QuickBroadcastingViewModel$startGetLiveTaskTimer$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic kotlin.jvm.internal.Ref$BooleanRef $isFirstTime;
    int label;
    final synthetic com.yunke.home.ui.main.quick.QuickBroadcastingViewModel this$0;

    public QuickBroadcastingViewModel$startGetLiveTaskTimer$1(com.yunke.home.ui.main.quick.QuickBroadcastingViewModel p1, kotlin.jvm.internal.Ref$BooleanRef p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$isFirstTime = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$startGetLiveTaskTimer$1(this.this$0, this.$isFirstTime, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.quick.QuickBroadcastingViewModel$startGetLiveTaskTimer$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object[] v0_0 = kotlin.coroutines.intrinsics.a.e();
        int v1_1 = this.label;
        if ((v1_1 != 0) && (v1_1 != 1)) {
            kotlin.l v5_3 = new IllegalStateException;
            v5_3("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_3;
        } else {
            kotlin.e.b(p6);
            while (kotlinx.coroutines.n0.e(androidx.lifecycle.ViewModelKt.getViewModelScope(this.this$0))) {
                this.this$0.o();
                this.this$0.r(this.$isFirstTime.element);
                this.$isFirstTime.element = 0;
                this.label = 1;
                if (kotlinx.coroutines.DelayKt.b(15000, this) == v0_0) {
                    return v0_0;
                }
            }
            Object[] v0_1 = new Object[0];
            timber.log.Timber.a.a("getLivingTaskJob is canceled", v0_1);
            return kotlin.l.a;
        }
    }
}
