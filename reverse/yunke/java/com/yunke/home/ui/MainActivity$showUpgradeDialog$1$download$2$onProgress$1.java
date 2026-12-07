package com.yunke.home.ui;
final class MainActivity$showUpgradeDialog$1$download$2$onProgress$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    final synthetic long $currentSize;
    final synthetic long $totalSize;
    int label;
    final synthetic com.yunke.home.ui.MainActivity this$0;

    public MainActivity$showUpgradeDialog$1$download$2$onProgress$1(long p1, long p3, com.yunke.home.ui.MainActivity p5, kotlin.coroutines.c p6)
    {
        this.$totalSize = p1;
        this.$currentSize = p3;
        this.this$0 = p5;
        super(2, p6);
        return;
    }

    public final kotlin.coroutines.c create(Object p8, kotlin.coroutines.c p9)
    {
        return new com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onProgress$1(this.$totalSize, this.$currentSize, this.this$0, p9);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.MainActivity$showUpgradeDialog$1$download$2$onProgress$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p7)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v6_4 = new IllegalStateException;
            v6_4("call to \'resume\' before \'invoke\' with coroutine");
            throw v6_4;
        } else {
            int v7_2;
            kotlin.e.b(p7);
            long v0_1 = this.$totalSize;
            if (v0_1 <= 0) {
                v7_2 = 0;
            } else {
                v7_2 = ((int) ((this.$currentSize * ((long) 100)) / v0_1));
            }
            kotlin.l v6_2 = com.yunke.home.ui.MainActivity.o(this.this$0);
            if (v6_2 != null) {
                v6_2.V(v7_2);
            }
            return kotlin.l.a;
        }
    }
}
