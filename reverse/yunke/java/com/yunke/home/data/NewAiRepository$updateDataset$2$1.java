package com.yunke.home.data;
final class NewAiRepository$updateDataset$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $description;
    final synthetic String $id;
    final synthetic String $name;
    int label;
    final synthetic com.yunke.home.data.NewAiRepository this$0;

    public NewAiRepository$updateDataset$2$1(com.yunke.home.data.NewAiRepository p1, String p2, String p3, String p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$name = p3;
        this.$description = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.home.data.NewAiRepository$updateDataset$2$1(this.this$0, this.$id, this.$name, this.$description, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.NewAiRepository$updateDataset$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.data.NewAiRepository v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p12);
            String v12_3 = com.yunke.home.data.NewAiRepository.b(this.this$0);
            com.yunke.home.model.request.CreateDatasetRequest v3_0 = new com.yunke.home.model.request.CreateDatasetRequest(this.$id, com.yunke.home.data.NewAiRepository.a(this.this$0), this.$name, this.$description, 0, 16, 0);
            this.label = 1;
            IllegalStateException v11_1 = v12_3.l(v3_0, this);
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
