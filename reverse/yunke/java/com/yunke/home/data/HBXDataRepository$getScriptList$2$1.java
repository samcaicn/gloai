package com.yunke.home.data;
final class HBXDataRepository$getScriptList$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic int $page;
    final synthetic int $pageSize;
    final synthetic java.util.List $scriptIds;
    int label;
    final synthetic com.yunke.home.data.HBXDataRepository this$0;

    public HBXDataRepository$getScriptList$2$1(com.yunke.home.data.HBXDataRepository p1, java.util.List p2, int p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$scriptIds = p2;
        this.$page = p3;
        this.$pageSize = p4;
        super(1, p5);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p7)
    {
        return new com.yunke.home.data.HBXDataRepository$getScriptList$2$1(this.this$0, this.$scriptIds, this.$page, this.$pageSize, p7);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HBXDataRepository$getScriptList$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.model.request.HBScriptListRequest v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p7);
            String v7_3 = com.yunke.home.data.HBXDataRepository.a(this.this$0);
            com.yunke.home.model.request.HBScriptListRequest v1_0 = new com.yunke.home.model.request.HBScriptListRequest(this.$scriptIds, this.$page, this.$pageSize);
            this.label = 1;
            IllegalStateException v6_1 = v7_3.b(v1_0, this);
            if (v6_1 != v0) {
                return v6_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v6_2 = new IllegalStateException;
                v6_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v6_2;
            } else {
                kotlin.e.b(p7);
                return p7;
            }
        }
    }
}
