package com.yunke.home.ui.keyword;
final class KeyWordViewModel$getAll$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.keyword.KeyWordViewModel this$0;

    public KeyWordViewModel$getAll$1(com.yunke.home.ui.keyword.KeyWordViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.keyword.KeyWordViewModel$getAll$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.keyword.KeyWordViewModel$getAll$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        com.android.lib.base.data.Resource$Companion v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.keyword.KeyWordViewModel$getAll$1$list$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p5);
            com.android.lib.base.data.Resource v5_4 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.keyword.KeyWordViewModel$getAll$1$list$1 v1_0 = new com.yunke.home.ui.keyword.KeyWordViewModel$getAll$1$list$1(0);
            this.label = 1;
            p5 = kotlinx.coroutines.g.e(v5_4, v1_0, this);
            if (p5 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        com.yunke.home.ui.keyword.KeyWordViewModel.b(this.this$0).setValue(com.android.lib.base.data.Resource.Companion.success(((java.util.List) p5)));
        return kotlin.l.a;
    }
}
