package com.yunke.home.data;
final class HomeRepository$getInteractionLibraryByGroup$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $action;
    final synthetic String $groupId;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getInteractionLibraryByGroup$2$1(com.yunke.home.data.HomeRepository p1, int p2, int p3, String p4, String p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$action = p4;
        this.$groupId = p5;
        super(1, p6);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.HomeRepository$getInteractionLibraryByGroup$2$1(this.this$0, this.$pageNum, this.$pageSize, this.$action, this.$groupId, p8);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$getInteractionLibraryByGroup$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p12);
            String v12_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.home.model.request.GetInteractionLibraryByGroupRequest v3_0 = new com.yunke.home.model.request.GetInteractionLibraryByGroupRequest(this.$pageNum, this.$pageSize, this.$action, this.$groupId, 0, 16, 0);
            this.label = 1;
            IllegalStateException v11_1 = v12_3.a0(v3_0, this);
            if (v11_1 != v0) {
                return v11_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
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
