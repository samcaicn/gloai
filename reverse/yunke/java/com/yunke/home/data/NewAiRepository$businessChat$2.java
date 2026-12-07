package com.yunke.home.data;
final class NewAiRepository$businessChat$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $conversationId;
    final synthetic java.util.List $messages;
    final synthetic String $model;
    final synthetic boolean $stream;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$businessChat$2(com.yunke.home.data.NewAiRepository p1, String p2, java.util.List p3, String p4, boolean p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$conversationId = p2;
        this.$messages = p3;
        this.$model = p4;
        this.$stream = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.NewAiRepository$businessChat$2(this.this$0, this.$conversationId, this.$messages, this.$model, this.$stream, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$businessChat$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            com.yunke.home.data.k v11_3;
            kotlin.e.b(p11);
            java.util.List v4_1 = com.yunke.home.data.NewAiRepository.a(this.this$0);
            String v6_0 = this.$conversationId;
            com.yunke.home.data.k v11_2 = com.yunke.base.data.d.a.l();
            if (v11_2 == null) {
                v11_3 = "";
            } else {
                v11_3 = v11_2.getUserId();
                if (v11_3 == null) {
                }
            }
            com.yunke.home.model.request.BusinessChatRequest v3_0 = new com.yunke.home.model.request.BusinessChatMetadata(v4_1, 30, v6_0, "34435631-1870-484e-a637-8a7dbf2ddef8", v11_3);
            com.yunke.home.data.k v11_5 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.BusinessChatRequest v3_2 = new com.yunke.home.model.request.BusinessChatRequest(this.$messages, v3_0, this.$model, this.$stream, 4604480259023595110);
            this.label = 1;
            Object v10_1 = v11_5.a(v3_2, this);
            if (v10_1 != v0) {
                return v10_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                Object v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                kotlin.e.b(p11);
                return p11;
            }
        }
    }
}
