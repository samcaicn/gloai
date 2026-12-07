package com.yunke.home.data;
final class NewAiRepository$generatePromptOnly$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $confirmContent;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$generatePromptOnly$2(com.yunke.home.data.NewAiRepository p1, String p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$confirmContent = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p2, kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.NewAiRepository$generatePromptOnly$2(this.this$0, this.$confirmContent, p3);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.NewAiRepository$generatePromptOnly$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        String v1_2 = this.label;
        if (v1_2 == null) {
            String v11;
            kotlin.e.b(p13);
            Object v13_4 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            java.util.List v5_3 = kotlin.collections.o.m(new com.yunke.home.model.request.BusinessChatMessage[] {new com.yunke.home.model.request.BusinessChatMessage("你是一个直播智能体提示词生成器。根据用户提供的已确认信息，直接生成一段完整、结构化、可直接使用的直播智能体系统提示词。要求：纯口语化、包含禁止行为（如不说违禁词、不夸大宣传、不承诺医疗效果等）、不要任何解释或提问，只输出提示词正文。", "system"), new com.yunke.home.model.request.BusinessChatMessage(kotlin.text.StringsKt__StringsKt.T0(this.$confirmContent).toString(), "user")}));
            String v7_1 = com.yunke.home.data.NewAiRepository.a(this.this$0);
            String v1_6 = com.yunke.base.data.d.a.l();
            if (v1_6 == null) {
                v11 = "";
            } else {
                String v1_7 = v1_6.getUserId();
                if (v1_7 != null) {
                    v11 = v1_7;
                }
            }
            com.yunke.home.model.request.BusinessChatRequest v4_1 = new com.yunke.home.model.request.BusinessChatRequest(v5_3, new com.yunke.home.model.request.BusinessChatMetadata(v7_1, 30, 0, "34435631-1870-484e-a637-8a7dbf2ddef8", v11), "doubao-seed-1.6", 0, 4604480259023595110);
            this.label = 1;
            p13 = v13_4.a(v4_1, this);
            if (p13 == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                String v12_1 = new IllegalStateException;
                v12_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_1;
            } else {
                kotlin.e.b(p13);
            }
        }
        String v12_7;
        String v12_4 = ((com.yunke.home.model.response.BusinessChatChoice) kotlin.collections.CollectionsKt___CollectionsKt.d0(((com.yunke.home.model.response.BusinessChatResponse) p13).getChoices()));
        if (v12_4 == null) {
            v12_7 = 0;
        } else {
            String v12_5 = v12_4.getMessage();
            if (v12_5 == null) {
            } else {
                String v12_6 = v12_5.getContent();
                if (v12_6 == null) {
                } else {
                    v12_7 = kotlin.text.StringsKt__StringsKt.T0(v12_6).toString();
                }
            }
        }
        if (v12_7 != null) {
            return v12_7;
        } else {
            return "";
        }
    }
}
