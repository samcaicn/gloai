package com.yunke.home.data;
final class HomeRepository$getInteractionLibraryByGroup$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $action;
    final synthetic String $groupId;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getInteractionLibraryByGroup$2(com.yunke.home.data.HomeRepository p1, int p2, int p3, String p4, String p5, kotlin.coroutines.c p6)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$action = p4;
        this.$groupId = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.HomeRepository$getInteractionLibraryByGroup$2(this.this$0, this.$pageNum, this.$pageSize, this.$action, this.$groupId, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getInteractionLibraryByGroup$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p11);
            com.yunke.home.data.HomeRepository$getInteractionLibraryByGroup$2$1 v3_0 = new com.yunke.home.data.HomeRepository$getInteractionLibraryByGroup$2$1(this.this$0, this.$pageNum, this.$pageSize, this.$action, this.$groupId, 0);
            this.label = 1;
            IllegalStateException v10_1 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_0, this, 1, 0);
            if (v10_1 != v0) {
                return v10_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v10_2 = new IllegalStateException;
                v10_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v10_2;
            } else {
                kotlin.e.b(p11);
                return p11;
            }
        }
    }
}
