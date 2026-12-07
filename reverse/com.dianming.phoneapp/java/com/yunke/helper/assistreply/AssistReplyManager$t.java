package com.yunke.helper.assistreply;
final class AssistReplyManager$t extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    final synthetic com.yunke.helper.assistreply.session.ConversationState b;

    AssistReplyManager$t(com.yunke.helper.assistreply.session.ConversationState p1, kotlin.coroutines.Continuation p2)
    {
        this.b = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p2, kotlin.coroutines.Continuation p3)
    {
        return new com.yunke.helper.assistreply.AssistReplyManager$t(this.b, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$t) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p4)
    {
        int v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        com.yunke.helper.assistreply.aggregate.TriggerSource v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.ResultKt.throwOnFailure(p4);
            this.a = 1;
            if (kotlinx.coroutines.DelayKt.delay(2000, this) == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_0 != 1) {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            } else {
                kotlin.ResultKt.throwOnFailure(p4);
            }
        }
        com.yunke.helper.assistreply.aggregate.MessageAggregator v4_4;
        com.yunke.helper.assistreply.aggregate.MessageAggregator v4_3 = com.yunke.helper.assistreply.AssistReplyManager.l();
        if (v4_3 == null) {
            v4_4 = 0;
        } else {
            v4_4 = v4_3.p();
        }
        if (v4_4 == com.yunke.helper.assistreply.session.AssistSessionState.e) {
            com.yunke.helper.assistreply.aggregate.MessageAggregator v4_5 = com.yunke.helper.assistreply.AssistReplyManager.g();
            if (v4_5 != null) {
                com.yunke.helper.assistreply.aggregate.MessageAggregator v4_6 = v4_5.a();
                if (v4_6 != null) {
                    java.util.List v2_3;
                    java.util.List v2_1 = com.yunke.helper.assistreply.AssistReplyManager.g();
                    if (v2_1 == null) {
                        v2_3 = 0;
                    } else {
                        java.util.List v2_2 = v2_1.e();
                        if (v2_2 == null) {
                        } else {
                            v2_3 = v2_2.f();
                        }
                    }
                    if (v2_3 == null) {
                        v2_3 = kotlin.collections.CollectionsKt.emptyList();
                    }
                    v4_6.g(com.yunke.helper.assistreply.aggregate.TriggerSource.b, v2_3);
                }
            }
        }
        this.b.j(0);
        return kotlin.Unit.INSTANCE;
    }
}
