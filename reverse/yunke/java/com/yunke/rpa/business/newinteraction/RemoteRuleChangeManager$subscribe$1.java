package com.yunke.rpa.business.newinteraction;
final class RemoteRuleChangeManager$subscribe$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.g this$0;

    public RemoteRuleChangeManager$subscribe$1(com.yunke.rpa.business.newinteraction.g p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$subscribe$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.rpa.business.newinteraction.d v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p7);
            String v7_1 = kotlinx.coroutines.flow.e.m(new com.yunke.rpa.business.newinteraction.f(com.yunke.mqtt.g.a, this.this$0), 1000);
            com.yunke.rpa.business.newinteraction.d v1_1 = new com.yunke.rpa.business.newinteraction.d(this.this$0);
            this.label = 1;
            if (v7_1.collect(v1_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
            }
        }
        return kotlin.l.a;
    }
}
