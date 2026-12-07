package com.yunke.live.interaction;
final class EnhancedUserActionReplyHandler$triggerImmediateProcessing$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.live.interaction.EnhancedUserActionReplyHandler this$0;

    public EnhancedUserActionReplyHandler$triggerImmediateProcessing$1(com.yunke.live.interaction.EnhancedUserActionReplyHandler p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.live.interaction.EnhancedUserActionReplyHandler$triggerImmediateProcessing$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.interaction.EnhancedUserActionReplyHandler$triggerImmediateProcessing$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        kotlin.l v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            String v6_1 = com.yunke.live.interaction.EnhancedUserActionReplyHandler.k(this.this$0);
            this.label = 1;
            if (v6_1.send(kotlin.l.a, this) != v0) {
                String v6_4 = com.yunke.live.interaction.EnhancedUserActionReplyHandler.e(this.this$0);
                this.label = 2;
                if (v6_4.send(kotlin.l.a, this) != v0) {
                    String v6_7 = com.yunke.live.interaction.EnhancedUserActionReplyHandler.a(this.this$0);
                    this.label = 3;
                    if (v6_7.send(kotlin.l.a, this) == v0) {
                        return v0;
                    }
                }
            }
        } else {
            if (v1_1 == 1) {
                kotlin.e.b(p6);
            } else {
                if (v1_1 == 2) {
                    kotlin.e.b(p6);
                } else {
                    if (v1_1 != 3) {
                        kotlin.l v5_2 = new IllegalStateException;
                        v5_2("call to \'resume\' before \'invoke\' with coroutine");
                        throw v5_2;
                    } else {
                        kotlin.e.b(p6);
                    }
                }
            }
        }
        return kotlin.l.a;
    }
}
