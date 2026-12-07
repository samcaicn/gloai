package com.yunke.home.data;
final class HomeRepository$getGoodsList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $firstCategory;
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    final synthetic String $secondCategory;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getGoodsList$2(com.yunke.home.data.HomeRepository p1, String p2, String p3, String p4, int p5, int p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$firstCategory = p3;
        this.$secondCategory = p4;
        this.$pageNum = p5;
        this.$pageSize = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.data.HomeRepository$getGoodsList$2(this.this$0, this.$name, this.$firstCategory, this.$secondCategory, this.$pageNum, this.$pageSize, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getGoodsList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p12);
            com.yunke.home.data.HomeRepository$getGoodsList$2$1 v3_0 = new com.yunke.home.data.HomeRepository$getGoodsList$2$1(this.this$0, this.$name, this.$firstCategory, this.$secondCategory, this.$pageNum, this.$pageSize, 0);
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
