package com.yunke.helper.assistreply;
final class AssistReplyManager$f0$a implements kotlinx.coroutines.flow.FlowCollector {
    final synthetic com.yunke.helper.assistreply.repository.AiGenerateRequest a;
    final synthetic String b;

    AssistReplyManager$f0$a(com.yunke.helper.assistreply.repository.AiGenerateRequest p1, String p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final Object a(com.yunke.helper.assistreply.repository.AiGenerateChunk p3, kotlin.coroutines.Continuation p4)
    {
        StringBuilder v4_6;
        StringBuilder v4_0 = com.yunke.helper.assistreply.AssistReplyManager.l();
        String v0_1 = 0;
        if (v4_0 == null) {
            v4_6 = 0;
        } else {
            v4_6 = v4_0.n();
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(v4_6, this.a.m())) {
            com.yunke.helper.assistreply.AssistReplyManager.u(com.yunke.helper.assistreply.AssistReplyManager.a, this.b, p3);
            return kotlin.Unit.INSTANCE;
        } else {
            kotlin.Unit v3_3 = this.a.m();
            StringBuilder v4_3 = com.yunke.helper.assistreply.AssistReplyManager.l();
            if (v4_3 != null) {
                v0_1 = v4_3.n();
            }
            StringBuilder v4_5 = new StringBuilder();
            v4_5.append("AssistReply [GEN] 拦截幽灵分片 req=");
            v4_5.append(v3_3);
            v4_5.append(" cur=");
            v4_5.append(v0_1);
            com.yunke.util.j.d(v4_5.toString());
            return kotlin.Unit.INSTANCE;
        }
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.Continuation p2)
    {
        return this.a(((com.yunke.helper.assistreply.repository.AiGenerateChunk) p1), p2);
    }
}
