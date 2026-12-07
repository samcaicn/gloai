package com.yunke.home.data;
final class HomeRepository$saveOrUpdateScriptLibrary$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Integer $categoryId;
    final synthetic String $content;
    final synthetic Long $goodsId;
    final synthetic Long $id;
    final synthetic String $title;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$saveOrUpdateScriptLibrary$2(com.yunke.home.data.HomeRepository p1, Long p2, String p3, Integer p4, String p5, Long p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$title = p3;
        this.$categoryId = p4;
        this.$content = p5;
        this.$goodsId = p6;
        super(2, p7);
        return;
    }

    public final kotlin.coroutines.c create(Object p9, kotlin.coroutines.c p10)
    {
        return new com.yunke.home.data.HomeRepository$saveOrUpdateScriptLibrary$2(this.this$0, this.$id, this.$title, this.$categoryId, this.$content, this.$goodsId, p10);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$saveOrUpdateScriptLibrary$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p12)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p12);
            com.yunke.home.data.HomeRepository$saveOrUpdateScriptLibrary$2$1 v3_0 = new com.yunke.home.data.HomeRepository$saveOrUpdateScriptLibrary$2$1(this.this$0, this.$id, this.$title, this.$categoryId, this.$content, this.$goodsId, 0);
            this.label = 1;
            IllegalStateException v11_1 = com.android.sdk.net.coroutines.nullable.DirectResultKt.executeApiCallNullable$default(0, v3_0, this, 1, 0);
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
