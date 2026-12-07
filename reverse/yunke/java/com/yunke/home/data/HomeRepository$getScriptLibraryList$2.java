package com.yunke.home.data;
final class HomeRepository$getScriptLibraryList$2 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic Integer $categoryId;
    final synthetic boolean $isPage;
    final synthetic String $keyword;
    final synthetic int $pageNum;
    final synthetic int $pageSize;
    final synthetic String $title;
    int label;
    final synthetic com.yunke.home.data.HomeRepository this$0;

    public HomeRepository$getScriptLibraryList$2(com.yunke.home.data.HomeRepository p1, int p2, int p3, boolean p4, Integer p5, String p6, String p7, kotlin.coroutines.c p8)
    {
        this.this$0 = p1;
        this.$pageNum = p2;
        this.$pageSize = p3;
        this.$isPage = p4;
        this.$categoryId = p5;
        this.$title = p6;
        this.$keyword = p7;
        super(2, p8);
        return;
    }

    public final kotlin.coroutines.c create(Object p10, kotlin.coroutines.c p11)
    {
        return new com.yunke.home.data.HomeRepository$getScriptLibraryList$2(this.this$0, this.$pageNum, this.$pageSize, this.$isPage, this.$categoryId, this.$title, this.$keyword, p11);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.data.HomeRepository$getScriptLibraryList$2) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p13)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        int v1 = this.label;
        if (v1 == 0) {
            kotlin.e.b(p13);
            com.yunke.home.data.HomeRepository$getScriptLibraryList$2$1 v3_0 = new com.yunke.home.data.HomeRepository$getScriptLibraryList$2$1(this.this$0, this.$pageNum, this.$pageSize, this.$isPage, this.$categoryId, this.$title, this.$keyword, 0);
            this.label = 1;
            IllegalStateException v12_1 = com.android.sdk.net.coroutines.nonnull.DirectResultKt.executeApiCall$default(0, v3_0, this, 1, 0);
            if (v12_1 != v0) {
                return v12_1;
            } else {
                return v0;
            }
        } else {
            if (v1 != 1) {
                IllegalStateException v12_2 = new IllegalStateException;
                v12_2("call to \'resume\' before \'invoke\' with coroutine");
                throw v12_2;
            } else {
                kotlin.e.b(p13);
                return p13;
            }
        }
    }
}
