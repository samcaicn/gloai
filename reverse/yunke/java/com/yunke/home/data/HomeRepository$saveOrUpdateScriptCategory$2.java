package com.yunke.home.data;
final class HomeRepository$saveOrUpdateScriptCategory$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Integer $id;
    final synthetic String $name;
    final synthetic int $sort;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$saveOrUpdateScriptCategory$2(com.yunke.home.data.HomeRepository p1, Integer p2, String p3, int p4, kotlin.coroutines.c p5)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$name = p3;
        this.$sort = p4;
        super(2, p5);
        return;
    }

    public final kotlin.coroutines.c create(Object p7, kotlin.coroutines.c p8)
    {
        return new com.yunke.home.data.HomeRepository$saveOrUpdateScriptCategory$2(this.this$0, this.$id, this.$name, this.$sort, p8);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$saveOrUpdateScriptCategory$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            com.yunke.home.data.HomeRepository$saveOrUpdateScriptCategory$2$1 v3_0 = new com.yunke.home.data.HomeRepository$saveOrUpdateScriptCategory$2$1(this.this$0, this.$id, this.$name, this.$sort, 0);
            this.label = 1;
            IllegalStateException v9_1 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_0, this, 1, 0);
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
