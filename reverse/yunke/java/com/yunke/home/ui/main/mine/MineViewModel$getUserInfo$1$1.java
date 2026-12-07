package com.yunke.home.ui.main.mine;
final class MineViewModel$getUserInfo$1$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineViewModel this$0;

    public MineViewModel$getUserInfo$1$1(com.yunke.home.ui.main.mine.MineViewModel p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineViewModel$getUserInfo$1$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineViewModel$getUserInfo$1$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p3)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v2_5 = new IllegalStateException;
            v2_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v2_5;
        } else {
            kotlin.e.b(p3);
            com.android.lib.base.data.Resource v3_6 = com.yunke.base.data.d.a;
            if (v3_6.i() != null) {
                com.android.lib.base.data.Resource$Companion v0_2 = this.this$0;
                com.android.lib.base.data.Resource v3_1 = v3_6.l();
                if (v3_1 != null) {
                    com.yunke.home.ui.main.mine.MineViewModel.d(v0_2).postValue(com.android.lib.base.data.Resource.Companion.success(v3_1));
                    return kotlin.l.a;
                }
            }
            com.yunke.home.ui.main.mine.MineViewModel.d(this.this$0).postValue(com.android.lib.base.data.Resource.Companion.error(new IllegalAccessException("获取用户信息失败")));
            return kotlin.l.a;
        }
    }
}
