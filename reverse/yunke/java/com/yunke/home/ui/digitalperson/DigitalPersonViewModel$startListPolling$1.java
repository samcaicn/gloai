package com.yunke.home.ui.digitalperson;
final class DigitalPersonViewModel$startListPolling$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $intervalMs;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.digitalperson.DigitalPersonViewModel this$0;

    public DigitalPersonViewModel$startListPolling$1(long p1, com.yunke.home.ui.digitalperson.DigitalPersonViewModel p3, kotlin.coroutines.c p4)
    {
        this.$intervalMs = p1;
        this.this$0 = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p4, kotlin.coroutines.c p5)
    {
        com.yunke.home.ui.digitalperson.DigitalPersonViewModel$startListPolling$1 v0_1 = new com.yunke.home.ui.digitalperson.DigitalPersonViewModel$startListPolling$1(this.$intervalMs, this.this$0, p5);
        v0_1.L$0 = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.digitalperson.DigitalPersonViewModel$startListPolling$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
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
                com.yunke.home.ui.digitalperson.DigitalPersonViewModel.S(this.this$0, 0, 1, 0);
            }
        }
        if (!kotlinx.coroutines.n0.e(v1_1)) {
            return kotlin.l.a;
        } else {
            long v3_1 = this.$intervalMs;
            this.L$0 = v1_1;
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(v3_1, this) != v0) {
            } else {
                return v0;
            }
        }
    }
}
