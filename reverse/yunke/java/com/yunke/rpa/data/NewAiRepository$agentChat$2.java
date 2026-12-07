package com.yunke.rpa.data;
final class NewAiRepository$agentChat$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $agentId;
    final synthetic String $message;
    int label;
    final synthetic com.yunke.rpa.data.g this$0;

    public NewAiRepository$agentChat$2(com.yunke.rpa.data.g p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$agentId = p2;
        this.$message = p3;
        super(2, p4);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        return new com.yunke.rpa.data.NewAiRepository$agentChat$2(this.this$0, this.$agentId, this.$message, p4);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.rpa.data.NewAiRepository$agentChat$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p13);
            com.yunke.live.data.LiveAiRepository v3 = this.this$0.b;
            String v4 = this.$agentId;
            String v5 = this.$message;
            this.label = 1;
            IllegalStateException v12_1 = com.yunke.live.data.LiveAiRepository.d(v3, v4, v5, 0, 0, 0, this, 28, 0);
            if (v12_1 != v0) {
                return v12_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v12_2 = new IllegalStateException;
                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_2;
            } else {
                kotlin.e.b(p13);
                return p13;
            }
        }
    }
}
