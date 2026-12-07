package com.yunke.rpa.business.newinteraction;
final class RemoteRuleChangeManager$loadNewRule$1$response$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    int label;
    final synthetic com.yunke.rpa.business.newinteraction.g this$0;

    public RemoteRuleChangeManager$loadNewRule$1$response$1(com.yunke.rpa.business.newinteraction.g p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(1, p2);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p2)
    {
        return new com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$loadNewRule$1$response$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.rpa.business.newinteraction.RemoteRuleChangeManager$loadNewRule$1$response$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.base.model.EmptyBody v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p4);
            String v4_1 = ((com.yunke.rpa.data.c) this.this$0.d.getValue());
            this.label = 1;
            IllegalStateException v3_1 = v4_1.j(new com.yunke.base.model.EmptyBody(), this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
