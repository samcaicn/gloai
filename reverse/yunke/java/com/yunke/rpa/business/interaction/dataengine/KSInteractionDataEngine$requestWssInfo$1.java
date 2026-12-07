package com.yunke.rpa.business.interaction.dataengine;
final class KSInteractionDataEngine$requestWssInfo$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $roomNumber;
    int label;
    final synthetic com.yunke.rpa.business.interaction.dataengine.o0 this$0;

    public KSInteractionDataEngine$requestWssInfo$1(com.yunke.rpa.business.interaction.dataengine.o0 p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$roomNumber = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$requestWssInfo$1(this.this$0, this.$roomNumber, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$requestWssInfo$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        Throwable v1_3 = this.label;
        if (v1_3 == null) {
            kotlin.e.b(p7);
            this.label = 1;
            if (kotlinx.coroutines.DelayKt.b(2500, this) != v0) {
                kotlinx.coroutines.a2 v7_2 = this.this$0;
                if (v7_2.i != null) {
                    try {
                        com.yunke.base.YKAppContext.Companion.getContext().unregisterReceiver(v7_2.i);
                    } catch (Throwable v1_4) {
                        timber.log.Timber.a.s(v1_4);
                    }
                }
                v7_2.i = 0;
                this.this$0.i = new com.yunke.rpa.business.interaction.dataengine.i0(this.this$0);
                androidx.core.content.ContextCompat.registerReceiver(com.yunke.base.YKAppContext.Companion.getContext(), this.this$0.i, new android.content.IntentFilter("com.yunke.ks.wss"), 4);
                kotlinx.coroutines.a2 v7_6 = kotlinx.coroutines.x0.c();
                timber.log.Timber$a v3_8 = new com.yunke.rpa.business.interaction.dataengine.KSInteractionDataEngine$requestWssInfo$1$1(this.$roomNumber, 0);
                this.label = 2;
                if (kotlinx.coroutines.g.e(v7_6, v3_8, this) == v0) {
                    return v0;
                }
            }
        } else {
            if (v1_3 == 1) {
                kotlin.e.b(p7);
            } else {
                if (v1_3 != 2) {
                    kotlin.l v6_2 = new IllegalStateException;
                    v6_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v6_2;
                } else {
                    kotlin.e.b(p7);
                }
            }
        }
        return kotlin.l.a;
    }
}
