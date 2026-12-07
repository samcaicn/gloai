package com.yunke.home.data;
final class HomeRepository$getGoodsList$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic String $firstCategory;
    final synthetic String $name;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    final synthetic String $secondCategory;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getGoodsList$2$1(com.yunke.home.data.HomeRepository p1, String p2, String p3, String p4, int p5, int p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$name = p2;
        this.$firstCategory = p3;
        this.$secondCategory = p4;
        this.$pageNum = p5;
        this.$pageSize = p6;
        super(1, p7);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.HomeRepository$getGoodsList$2$1(this.this$0, this.$name, this.$firstCategory, this.$secondCategory, this.$pageNum, this.$pageSize, p9);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$getGoodsList$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            String v10_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.home.model.request.GoodsListRequest v3_0 = new com.yunke.home.model.request.GoodsListRequest(this.$name, this.$firstCategory, this.$secondCategory, this.$pageNum, this.$pageSize);
            this.label = 1;
            IllegalStateException v9_1 = v10_3.d0(v3_0, this);
            if (v9_1 != v0) {
                return v9_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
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
