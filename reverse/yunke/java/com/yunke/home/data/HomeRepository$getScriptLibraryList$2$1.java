package com.yunke.home.data;
final class HomeRepository$getScriptLibraryList$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.l {
    final synthetic Integer $categoryId;
    final synthetic boolean $isPage;
    final synthetic String $keyword;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    final synthetic String $title;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getScriptLibraryList$2$1(com.yunke.home.data.HomeRepository p1, int p2, int p3, boolean p4, Integer p5, String p6, String p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$isPage = p4;
        this.$categoryId = p5;
        this.$title = p6;
        this.$keyword = p7;
        super(1, p8);
        return;
    }

    public final kotlin.coroutines.c create(kotlin.coroutines.c p10)
    {
        return new com.yunke.home.data.HomeRepository$getScriptLibraryList$2$1(this.this$0, this.$pageNum, this.$pageSize, this.$isPage, this.$categoryId, this.$title, this.$keyword, p10);
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((kotlin.coroutines.c) p1));
    }

    public final Object invoke(kotlin.coroutines.c p1)
    {
        return ((com.yunke.home.data.HomeRepository$getScriptLibraryList$2$1) this.create(p1)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p11)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p11);
            String v11_3 = com.yunke.home.data.HomeRepository.d(this.this$0);
            com.yunke.home.model.request.ScriptLibraryListRequest v3_0 = new com.yunke.home.model.request.ScriptLibraryListRequest(this.$pageNum, this.$pageSize, this.$isPage, this.$categoryId, this.$title, this.$keyword);
            this.label = 1;
            IllegalStateException v10_1 = v11_3.N(v3_0, this);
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
