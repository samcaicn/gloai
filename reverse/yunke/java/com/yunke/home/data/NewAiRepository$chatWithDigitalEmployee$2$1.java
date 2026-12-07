package com.yunke.home.data;
final class NewAiRepository$chatWithDigitalEmployee$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic com.yunke.home.model.request.DigitalEmployeeChatRequest $request;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$chatWithDigitalEmployee$2$1(com.yunke.home.data.NewAiRepository p1, com.yunke.home.model.request.DigitalEmployeeChatRequest p2, kotlin.coroutines.c p3)
    {
        this.this$0 = p1;
        this.$request = p2;
        super(1, p3);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p3)
    {
        return new com.yunke.home.data.NewAiRepository$chatWithDigitalEmployee$2$1(this.this$0, this.$request, p3);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$chatWithDigitalEmployee$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p4)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.DigitalEmployeeChatRequest v1_0 = this.label;
        if (v1_0 == null) {
            kotlin.e.b(p4);
            String v4_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.DigitalEmployeeChatRequest v1_1 = this.$request;
            this.label = 1;
            IllegalStateException v3_1 = v4_3.p(v1_1, this);
            if (v3_1 != v0) {
                return v3_1;
            } else {
                return v0;
            }
        } else {
            if (v1_0 != 1) {
                IllegalStateException v3_2 = new IllegalStateException;
                v3_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v3_2;
            } else {
                kotlin.e.b(p4);
                return p4;
            }
        }
    }
}
