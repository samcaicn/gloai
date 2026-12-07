package com.yunke.home.data;
final class HomeRepository$saveOrUpdateScriptLibrary$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic Integer $categoryId;
    final synthetic String $content;
    final synthetic Long $goodsId;
    final synthetic Long $id;
    final synthetic String $title;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$saveOrUpdateScriptLibrary$2$1(com.yunke.home.data.HomeRepository p1, Long p2, String p3, Integer p4, String p5, Long p6, kotlin.coroutines.c p7)
    {
        this.this$0 = p1;
        this.$id = p2;
        this.$title = p3;
        this.$categoryId = p4;
        this.$content = p5;
        this.$goodsId = p6;
        super(1, p7);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p9)
    {
        return new com.yunke.home.data.HomeRepository$saveOrUpdateScriptLibrary$2$1(this.this$0, this.$id, this.$title, this.$categoryId, this.$content, this.$goodsId, p9);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$saveOrUpdateScriptLibrary$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p10)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p10);
            String v10_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.home.model.request.ScriptLibrarySaveRequest v3_0 = new com.yunke.home.model.request.ScriptLibrarySaveRequest(this.$id, this.$title, this.$categoryId, this.$content, this.$goodsId);
            this.label = 1;
            IllegalStateException v9_1 = v10_3.b0(v3_0, this);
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
