package com.yunke.helper.assistreply;
final class AssistReplyManager$a$a implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic kotlinx.coroutines.CoroutineScope a;

    AssistReplyManager$a$a(kotlinx.coroutines.CoroutineScope p1)
    {
        this.a = p1;
        return;
    }

    public final Object a(com.yunke.helper.accessibility.chatdetect.ChatDetectEvent p5, kotlin.coroutines.Continuation p6)
    {
        String v0_2;
        if (!(p6 instanceof com.yunke.helper.assistreply.AssistReplyManager$a$a$a)) {
            v0_2 = new com.yunke.helper.assistreply.AssistReplyManager$a$a$a(this, p6);
        } else {
            v0_2 = ((com.yunke.helper.assistreply.AssistReplyManager$a$a$a) p6);
            Object v1_2 = ((com.yunke.helper.assistreply.AssistReplyManager$a$a$a) p6).c;
            if ((v1_2 & -2147483648) == 0) {
            } else {
                ((com.yunke.helper.assistreply.AssistReplyManager$a$a$a) p6).c = (v1_2 - -2147483648);
            }
        }
        StringBuilder v6_1 = v0_2.a;
        Object v1_1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int v2_0 = v0_2.c;
        try {
            if (v2_0 == 0) {
                kotlin.ResultKt.throwOnFailure(v6_1);
                v0_2.c = 1;
                if (com.yunke.helper.assistreply.AssistReplyManager.s(com.yunke.helper.assistreply.AssistReplyManager.a, p5, v0_2) != v1_1) {
                    kotlin.Unit v5_6 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
                } else {
                    return v1_1;
                }
            } else {
                if (v2_0 != 1) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                } else {
                    kotlin.ResultKt.throwOnFailure(v6_1);
                }
            }
        } catch (kotlin.Unit v5_4) {
            v5_6 = kotlin.Result.constructor-impl(kotlin.ResultKt.createFailure(v5_4));
        }
        kotlin.Unit v5_8 = kotlin.Result.exceptionOrNull-impl(v5_6);
        if (v5_8 != null) {
            kotlin.Unit v5_9 = v5_8.getMessage();
            StringBuilder v6_5 = new StringBuilder();
            v6_5.append("AssistReply [WARN] chatdetect 事件处理异常（丢弃该事件，订阅永续）: ");
            v6_5.append(v5_9);
            com.yunke.util.j.d(v6_5.toString());
        }
        return kotlin.Unit.INSTANCE;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.accessibility.chatdetect.ChatDetectEvent) p1), p2);
    }
}
