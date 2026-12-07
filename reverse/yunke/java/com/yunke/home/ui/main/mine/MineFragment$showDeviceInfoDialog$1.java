package com.yunke.home.ui.main.mine;
final class MineFragment$showDeviceInfoDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$showDeviceInfoDialog$1(com.yunke.home.ui.main.mine.MineFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineFragment$showDeviceInfoDialog$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$showDeviceInfoDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        String v0_0 = kotlin.coroutines.intrinsics.a.e();
        String v1_1 = this.label;
        if (v1_1 == null) {
            kotlin.e.b(p6);
            String v6_5 = kotlinx.coroutines.x0.b();
            String v1_0 = new com.yunke.home.ui.main.mine.MineFragment$showDeviceInfoDialog$1$1(0);
            this.label = 1;
            p6 = kotlinx.coroutines.g.e(v6_5, v1_0, this);
            if (p6 == v0_0) {
                return v0_0;
            }
        } else {
            if (v1_1 != 1) {
                kotlin.l v5_1 = new IllegalStateException;
                v5_1("call to \'resume\' before \'invoke\' with coroutine");
                throw v5_1;
            } else {
                kotlin.e.b(p6);
            }
        }
        String v0_2 = ((String) ((kotlin.Triple) p6).component1());
        String v1_3 = ((String) ((kotlin.Triple) p6).component2());
        String v6_4 = ((String) ((kotlin.Triple) p6).component3());
        y1.a$a v2_2 = new y1.a$a(this.this$0.requireContext()).n(1).j(d4.a.a(1));
        kotlin.l v5_3 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "requireContext(...)");
        v2_2.d(new com.yunke.home.ui.dialog.DeviceInfoDialog(v5_3, v0_2, v1_3, v6_4)).J();
        return kotlin.l.a;
    }
}
