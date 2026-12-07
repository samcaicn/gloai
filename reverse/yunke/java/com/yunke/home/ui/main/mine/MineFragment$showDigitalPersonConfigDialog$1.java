package com.yunke.home.ui.main.mine;
final class MineFragment$showDigitalPersonConfigDialog$1 extends kotlin.coroutines.jvm.internal.SuspendLambda implements j4.p {
    int label;
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$showDigitalPersonConfigDialog$1(com.yunke.home.ui.main.mine.MineFragment p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(2, p2);
        return;
    }

    public final kotlin.coroutines.c create(Object p1, kotlin.coroutines.c p2)
    {
        return new com.yunke.home.ui.main.mine.MineFragment$showDigitalPersonConfigDialog$1(this.this$0, p2);
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        return this.invoke(((kotlinx.coroutines.m0) p1), ((kotlin.coroutines.c) p2));
    }

    public final Object invoke(kotlinx.coroutines.m0 p1, kotlin.coroutines.c p2)
    {
        return ((com.yunke.home.ui.main.mine.MineFragment$showDigitalPersonConfigDialog$1) this.create(p1, p2)).invokeSuspend(kotlin.l.a);
    }

    public final Object invokeSuspend(Object p6)
    {
        kotlin.coroutines.intrinsics.a.e();
        if (this.label != 0) {
            kotlin.l v5_2 = new IllegalStateException;
            v5_2("call to \'resume\' before \'invoke\' with coroutine");
            throw v5_2;
        } else {
            y1.a$a v6_2;
            kotlin.e.b(p6);
            y1.a$a v6_1 = com.yunke.home.ui.main.mine.MineFragment.F(this.this$0);
            if (v6_1 == null) {
                v6_2 = 0;
            } else {
                v6_2 = v6_1.getUk();
            }
            android.content.Context v1_1 = this.this$0.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
            new y1.a$a(this.this$0.requireContext()).n(1).j(d4.a.a(1)).d(new com.yunke.home.ui.dialog.DigitalPersonConfigDialog(v1_1, v6_2, new com.yunke.home.ui.main.mine.MineFragment$showDigitalPersonConfigDialog$1$dialog$1(this.this$0), new com.yunke.home.ui.main.mine.MineFragment$showDigitalPersonConfigDialog$1$dialog$2(this.this$0))).J();
            return kotlin.l.a;
        }
    }
}
