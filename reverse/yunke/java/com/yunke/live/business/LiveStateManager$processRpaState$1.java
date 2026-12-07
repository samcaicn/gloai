package com.yunke.live.business;
final class LiveStateManager$processRpaState$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic boolean $currentState;
    int label;

    public LiveStateManager$processRpaState$1(boolean p1, kotlin.coroutines.c p2)
    {
        this.$currentState = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.business.LiveStateManager$processRpaState$1(this.$currentState, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.business.LiveStateManager$processRpaState$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            IllegalStateException v2_4 = new IllegalStateException;
            v2_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_4;
        } else {
            kotlin.e.b(p3);
            com.yunke.api.live.LiveBroadcastUtil.a.b(this.$currentState);
            IllegalStateException v2_1 = this.$currentState;
            Object[] v0_2 = new StringBuilder();
            v0_2.append("RPA状态变化: ");
            v0_2.append(v2_1);
            Object[] v0_4 = new Object[0];
            timber.log.Timber.a.a(v0_2.toString(), v0_4);
            return kotlin.l.a;
        }
    }
}
