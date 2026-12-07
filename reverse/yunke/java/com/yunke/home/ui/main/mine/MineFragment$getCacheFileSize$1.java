package com.yunke.home.ui.main.mine;
final class MineFragment$getCacheFileSize$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$getCacheFileSize$1(com.yunke.home.ui.main.mine.MineFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p8)
    {
        StringBuilder v0_0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1$sizeBytes$1 v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p8);
            String v8_21 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1$sizeBytes$1 v1_0 = new com.yunke.home.ui.main.mine.MineFragment$getCacheFileSize$1$sizeBytes$1(0);
            this.label = 1;
            p8 = kotlinx.coroutines.g.e(v8_21, v1_0, this);
            if (p8 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v7_1 = new IllegalStateException;
                v7_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v7_1;
            } else {
                kotlin.e.b(p8);
            }
        }
        String v8_13;
        StringBuilder v0_1 = ((Number) p8).longValue();
        if (v0_1 >= 1073741824) {
            String v8_11 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {d4.a.b((((((float) v0_1) / 1149239296) / ((float) 1024)) / ((float) 1024)))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_11, "format(...)");
            StringBuilder v0_4 = new StringBuilder();
            v0_4.append(v8_11);
            v0_4.append(" G");
            v8_13 = v0_4.toString();
        } else {
            String v8_20 = String.format("%.2f", java.util.Arrays.copyOf(new Object[] {d4.a.b(((((float) v0_1) / 1149239296) / ((float) 1024)))}), 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_20, "format(...)");
            StringBuilder v0_7 = new StringBuilder();
            v0_7.append(v8_20);
            v0_7.append(" M");
            v8_13 = v0_7.toString();
        }
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvCacheSize.setText(v8_13);
        return kotlin.l.a;
    }
}
