package com.yunke.home.data;
final class NewAiRepository$businessChatStream$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $conversationId;
    final synthetic java.util.List $messages;
    final synthetic String $model;
    private synthetic Object L$0;
    Object L$1;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$businessChatStream$1(com.yunke.home.data.NewAiRepository p1, String p2, java.util.List p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$conversationId = p2;
        this.$messages = p3;
        this.$model = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        com.yunke.home.data.NewAiRepository$businessChatStream$1 v0_1 = new com.yunke.home.data.NewAiRepository$businessChatStream$1(this.this$0, this.$conversationId, this.$messages, this.$model, p8);
        v0_1.L$0 = p7;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.channels.p) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.channels.p p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$businessChatStream$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p14)
    {
        kotlinx.coroutines.channels.p v5_0;
        Exception v3_1;
        Object v1 = kotlin.coroutines.intrinsics.a.e();
        Exception v0_0 = this.label;
        if (v0_0 == null) {
            Exception v14_4;
            kotlin.e.b(p14);
            v5_0 = ((kotlinx.coroutines.channels.p) this.L$0);
            java.util.List v7_0 = com.yunke.home.data.NewAiRepository.a(this.this$0);
            String v9_0 = this.$conversationId;
            Exception v14_3 = com.yunke.base.data.d.a.l();
            if (v14_3 == null) {
                v14_4 = "";
            } else {
                v14_4 = v14_3.getUserId();
                if (v14_4 == null) {
                }
            }
            Exception v14_8 = com.yunke.home.data.NewAiRepository.b(this.this$0).n(new com.yunke.home.model.request.BusinessChatRequest(this.$messages, new com.yunke.home.model.request.BusinessChatMetadata(v7_0, 30, v9_0, "34435631-1870-484e-a637-8a7dbf2ddef8", v14_4), this.$model, 1, 4604480259023595110));
            try {
                Exception v0_1 = kotlinx.coroutines.x0.b();
                String v6_5 = new com.yunke.home.data.NewAiRepository$businessChatStream$1$1(v14_8, v5_0, 0);
                this.L$0 = v5_0;
                this.L$1 = v14_8;
                this.label = 1;
            } catch (Exception v0_3) {
                v3_1 = v14_8;
                Exception v14_9 = v0_3;
                String v6_6 = v14_9.getMessage();
                if (v6_6 == null) {
                    v6_6 = v14_9.toString();
                }
                v5_0.trySend-JP2dKIU(new com.yunke.home.data.b$b(v6_6));
                Exception v14_11 = new com.yunke.home.data.NewAiRepository$businessChatStream$1$2(v3_1);
                this.L$0 = 0;
                this.L$1 = 0;
                this.label = 2;
                if (kotlinx.coroutines.channels.ProduceKt.a(v5_0, v14_11, this) == v1) {
                    return v1;
                }
            }
            if (kotlinx.coroutines.g.e(v0_1, v6_5, this) != v1) {
                v3_1 = v14_8;
            }
        } else {
            if (v0_0 == 1) {
                v3_1 = ((retrofit2.Call) this.L$1);
                v5_0 = ((kotlinx.coroutines.channels.p) this.L$0);
                try {
                    kotlin.e.b(p14);
                } catch (Exception v0_3) {
                }
            } else {
                if (v0_0 != 2) {
                    Object v13_2 = new IllegalStateException;
                    v13_2("call to \'resume\' before \'invoke\' with coroutine");
                    throw v13_2;
                } else {
                    kotlin.e.b(p14);
                }
            }
        }
        return kotlin.l.a;
    }
}
