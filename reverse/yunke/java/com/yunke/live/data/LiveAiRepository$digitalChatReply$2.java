package com.yunke.live.data;
final class LiveAiRepository$digitalChatReply$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $id;
    final synthetic String $input;
    final synthetic String $instructions;
    final synthetic String $model;
    final synthetic String $previousResponseId;
    int label;
    final synthetic com.yunke.live.data.LiveAiRepository this$0;

    public LiveAiRepository$digitalChatReply$2(com.yunke.live.data.LiveAiRepository p1, String p2, String p3, String p4, String p5, String p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$model = p3;
        this.$input = p4;
        this.$previousResponseId = p5;
        this.$instructions = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.live.data.LiveAiRepository$digitalChatReply$2(this.this$0, this.$id, this.$model, this.$input, this.$previousResponseId, this.$instructions, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.live.data.LiveAiRepository$digitalChatReply$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p14);
            com.yunke.live.model.response.ChatResponseData v14_3 = this.this$0;
            com.yunke.live.model.response.DigitalChatRequest v3_0 = new com.yunke.live.model.response.DigitalChatRequest(this.$id, this.$model, this.$input, this.$previousResponseId, this.$instructions, 0, 0, 96, 0);
            this.label = 1;
            p14 = v14_3.b(v3_0, this);
            if (p14 == v0) {
                return v0;
            }
        } else {
            if (v1 != 1) {
                int v13_1 = new IllegalStateException;
                v13_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v13_1;
            } else {
                kotlin.e.b(p14);
            }
        }
        if (((com.yunke.live.model.response.ChatResponseData) p14) == null) {
            return 0;
        } else {
            return com.yunke.live.model.response.ChatResponseKt.extractAssistantText(((com.yunke.live.model.response.ChatResponseData) p14));
        }
    }
}
