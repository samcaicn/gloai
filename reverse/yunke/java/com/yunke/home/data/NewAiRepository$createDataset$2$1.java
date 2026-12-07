package com.yunke.home.data;
final class NewAiRepository$createDataset$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $description;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$createDataset$2$1(com.yunke.home.data.NewAiRepository p1, String p2, String p3, kotlin.coroutines.c p4)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$description = p3;
        super(1, p4);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p4)
    {
        return new com.yunke.home.data.NewAiRepository$createDataset$2$1(this.this$0, this.$name, this.$description, p4);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$createDataset$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.NewAiRepository v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p12);
            String v12_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.CreateDatasetRequest v3_0 = new com.yunke.home.model.request.CreateDatasetRequest(0, com.yunke.home.data.NewAiRepository.a(this.this$0), this.$name, this.$description, 0, 17, 0);
            this.label = 1;
            IllegalStateException v11_1 = v12_3.r(v3_0, this);
            if (v11_1 != v0) {
                return v11_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v11_2 = new IllegalStateException;
                v11_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v11_2;
            } else {
                kotlin.e.b(p12);
                return p12;
            }
        }
    }
}
