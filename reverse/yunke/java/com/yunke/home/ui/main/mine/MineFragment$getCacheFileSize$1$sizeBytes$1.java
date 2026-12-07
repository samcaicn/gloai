package com.yunke.home.ui.main.mine;
final class MineFragment$getCacheFileSize$1$sizeBytes$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;

    public MineFragment$getCacheFileSize$1$sizeBytes$1(kotlin.coroutines.c p2)
    {
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        this = new com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1$sizeBytes$1;
        this(p2);
        return this;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1$sizeBytes$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            Long v5_5 = new IllegalStateException;
            v5_5("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_5;
        } else {
            kotlin.e.b(p6);
            Long v5_3 = com.yunke.base.utils.TaskFileDirUtil.a.c().listFiles();
            long v0 = 0;
            if (v5_3 != null) {
                int v6_2;
                int v2 = 0;
                if (v5_3.length != 0) {
                    v6_2 = 0;
                } else {
                    v6_2 = 1;
                }
                if ((v6_2 ^ 1) == 1) {
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v5_3);
                    int v6_4 = v5_3.length;
                    while (v2 < v6_4) {
                        v0 += v5_3[v2].length();
                        v2++;
                    }
                }
            }
            return d4.a.d(v0);
        }
    }
}
