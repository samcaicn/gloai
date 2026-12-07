package com.yunke.home.ui.main.mine;
final class MineFragment$initView$10$2$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$initView$10$2$1(com.yunke.home.ui.main.mine.MineFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineFragment$initView$10$2$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$initView$10$2$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p5)
    {
        Object v0 = kotlin.coroutines.intrinsics.a.e();
        com.yunke.home.ui.main.mine.MineFragment$initView$10$2$1$1 v1_2 = this.label;
        if (v1_2 == null) {
            kotlin.e.b(p5);
            this.this$0.showLoadingDialog();
            String v5_6 = kotlinx.coroutines.x0.b();
            com.yunke.home.ui.main.mine.MineFragment$initView$10$2$1$1 v1_1 = new com.yunke.home.ui.main.mine.MineFragment$initView$10$2$1$1(0);
            this.label = 1;
            if (kotlinx.coroutines.g.e(v5_6, v1_1, this) == v0) {
                return v0;
            }
        } else {
            if (v1_2 != 1) {
                kotlin.l v4_1 = new IllegalStateException;
                v4_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v4_1;
            } else {
                kotlin.e.b(p5);
            }
        }
        this.this$0.dismissLoadingDialog();
        ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvCacheSize.setText("0.00 M");
        return kotlin.l.a;
    }
}
