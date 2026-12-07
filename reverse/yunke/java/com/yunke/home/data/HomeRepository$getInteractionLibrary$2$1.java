package com.yunke.home.data;
final class HomeRepository$getInteractionLibrary$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $action;
    final synthetic String $groupId;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getInteractionLibrary$2$1(com.yunke.home.data.HomeRepository p1, int p2, int p3, String p4, String p5, com.yunke.api.live.model.LivePlatform p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$action = p4;
        this.$groupId = p5;
        this.$livePlatform = p6;
        super(1, p7);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.HomeRepository$getInteractionLibrary$2$1(this.this$0, this.$pageNum, this.$pageSize, this.$action, this.$groupId, this.$livePlatform, p9);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$getInteractionLibrary$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.api.live.model.LivePlatform v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p10);
            String v10_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.home.model.request.GetInteractionLibraryByGroupRequest v3_0 = new com.yunke.home.model.request.GetInteractionLibraryByGroupRequest(this.$pageNum, this.$pageSize, this.$action, this.$groupId, this.$livePlatform.getNameStr());
            this.label = 1;
            IllegalStateException v9_1 = v10_3.a0(v3_0, this);
            if (v9_1 != v0) {
                return v9_1;
            } else {
                return v0;
            }
        } else {
            if (v1_1 != 1) {
                IllegalStateException v9_2 = new IllegalStateException;
                v9_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v9_2;
            } else {
                kotlin.e.b(p10);
                return p10;
            }
        }
    }
}
