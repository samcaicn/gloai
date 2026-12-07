package com.yunke.home.data;
final class HomeRepository$getInteractionLibrary$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $action;
    final synthetic String $groupId;
    final synthetic com.yunke.api.live.model.LivePlatform $livePlatform;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getInteractionLibrary$2(com.yunke.home.data.HomeRepository p1, int p2, int p3, String p4, String p5, com.yunke.api.live.model.LivePlatform p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$action = p4;
        this.$groupId = p5;
        this.$livePlatform = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.data.HomeRepository$getInteractionLibrary$2(this.this$0, this.$pageNum, this.$pageSize, this.$action, this.$groupId, this.$livePlatform, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getInteractionLibrary$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p12);
            com.yunke.home.data.HomeRepository$getInteractionLibrary$2$1 v3_0 = new com.yunke.home.data.HomeRepository$getInteractionLibrary$2$1(this.this$0, this.$pageNum, this.$pageSize, this.$action, this.$groupId, this.$livePlatform, 0);
            this.label = 1;
            IllegalStateException v11_1 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_0, this, 1, 0);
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
