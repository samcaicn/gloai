package com.yunke.home.ui.keyword;
final class KeyWordViewModel$addKeyWord$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic String $name;
    private synthetic Object L$0;
    int label;
    final synthetic com.yunke.home.ui.keyword.KeyWordViewModel this$0;

    public KeyWordViewModel$addKeyWord$1$1(String p1, com.yunke.home.ui.keyword.KeyWordViewModel p2, kotlin.coroutines.c p3)
    {
        this.$name = p1;
        this.this$0 = p2;
        super(2, p3);
        return;
    }

    public final kotlin.coroutines.c create(Object p3, kotlin.coroutines.c p4)
    {
        com.yunke.home.ui.keyword.KeyWordViewModel$addKeyWord$1$1 v0_1 = new com.yunke.home.ui.keyword.KeyWordViewModel$addKeyWord$1$1(this.$name, this.this$0, p4);
        v0_1.L$0 = p3;
        return v0_1;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.keyword.KeyWordViewModel$addKeyWord$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v7_1 = new IllegalStateException;
            v7_1("call to \'resume\' before \'invoke\' with coroutine");
            throw v7_1;
        } else {
            int v0_4;
            kotlin.e.b(p8);
            com.android.lib.base.data.Resource v8_1 = com.yunke.home.model.db.MaterialDatabase.Companion;
            if (v8_1.getInstance().keywordDao().findByName(this.$name) == null) {
                v0_4 = 0;
            } else {
                com.yunke.home.ui.keyword.KeyWordViewModel.a(this.this$0).postValue(com.android.lib.base.data.Resource.Companion.error(new IllegalArgumentException("关键词重复，请重新输入")));
                v0_4 = kotlin.l.a;
            }
            if (v0_4 == 0) {
                kotlin.l v7_2 = this.this$0;
                com.yunke.home.model.db.table.KeywordEntity v1_4 = new com.yunke.home.model.db.table.KeywordEntity(0, this.$name, new java.util.Date(), 1, 0);
                v8_1.getInstance().keywordDao().insert(v1_4);
                com.yunke.home.ui.keyword.KeyWordViewModel.a(v7_2).postValue(com.android.lib.base.data.Resource.Companion.success(v1_4));
            }
            return kotlin.l.a;
        }
    }
}
