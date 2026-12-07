package com.yunke.helper.assistreply;
final class AssistReplyManager$f0 extends kotlin.coroutines.jvm.internal.SuspendLambda implements kotlin.jvm.functions.Function2 {
    int a;
    private synthetic Object b;
    final synthetic com.yunke.helper.assistreply.repository.AiGenerateRequest c;
    final synthetic String d;

    AssistReplyManager$f0(com.yunke.helper.assistreply.repository.AiGenerateRequest p1, String p2, kotlin.coroutines.Continuation p3)
    {
        this.c = p1;
        this.d = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.Continuation create(Object p4, kotlin.coroutines.Continuation p5)
    {
        com.yunke.helper.assistreply.AssistReplyManager$f0 v0_1 = new com.yunke.helper.assistreply.AssistReplyManager$f0(this.c, this.d, p5);
        v0_1.b = p4;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.CoroutineScope) p1), ((kotlin.coroutines.Continuation) p2));
    }

    public final Object invoke(kotlinx.coroutines.CoroutineScope p1, kotlin.coroutines.Continuation p2)
    {
        return ((com.yunke.helper.assistreply.AssistReplyManager$f0) this.create(p1, p2)).invokeSuspend(kotlin.Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object p6)
    {
        com.yunke.helper.assistreply.AssistReplyManager v0_0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        String v1_0 = this.a;
        try {
            if (v1_0 == null) {
                kotlin.ResultKt.throwOnFailure(p6);
                String v6_12 = this.c;
                String v1_2 = this.d;
                int v3_1 = com.yunke.helper.assistreply.AssistReplyManager.h().a(v6_12);
                com.yunke.helper.assistreply.AssistReplyManager$f0$a v4_1 = new com.yunke.helper.assistreply.AssistReplyManager$f0$a(v6_12, v1_2);
                this.a = 1;
                if (v3_1.collect(v4_1, this) != v0_0) {
                    String v6_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v0_0;
                }
            } else {
                if (v1_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(p6);
                }
            }
        } catch (String v6_4) {
            v6_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v6_4));
        }
        com.yunke.helper.assistreply.AssistReplyManager v0_2 = this.c;
        String v1_1 = this.d;
        String v6_8 = kotlin.Result.exceptionOrNull-impl(v6_6);
        if (v6_8 != null) {
            com.yunke.helper.assistreply.repository.AiGenerateChunk$Error v2_2;
            com.yunke.helper.assistreply.repository.AiGenerateChunk$Error v2_1 = com.yunke.helper.assistreply.AssistReplyManager.l();
            if (v2_1 == null) {
                v2_2 = 0;
            } else {
                v2_2 = v2_1.n();
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(v2_2, v0_2.m())) {
                com.yunke.helper.assistreply.AssistReplyManager v0_5 = v6_8.getMessage();
                com.yunke.helper.assistreply.repository.AiGenerateChunk$Error v2_4 = new StringBuilder();
                v2_4.append("AssistReply [GEN] 流异常 requestId=");
                v2_4.append(v1_1);
                v2_4.append(": ");
                v2_4.append(v0_5);
                com.yunke.util.j.d(v2_4.toString());
                String v6_10 = v6_8.getMessage();
                if (v6_10 == null) {
                    v6_10 = "unknown";
                }
                com.yunke.helper.assistreply.AssistReplyManager.u(com.yunke.helper.assistreply.AssistReplyManager.a, v1_1, new com.yunke.helper.assistreply.repository.AiGenerateChunk$Error(-2, v6_10));
            }
        }
        return kotlin.Unit.INSTANCE;
    }
}
