package com.yunke.home.ui.main.mine;
final class MineFragment$initView$12 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$initView$12(com.yunke.home.ui.main.mine.MineFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        int v0_7 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "requireContext(...)");
        com.yunke.home.ui.main.mine.SetPlayTypeDialog v3_1 = new com.yunke.home.ui.main.mine.SetPlayTypeDialog(v0_7, com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isPlayOnline());
        v3_1.V(new com.yunke.home.ui.main.mine.MineFragment$initView$12$a(this.this$0));
        new y1.a$a(this.this$0.getContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(v3_1).J();
        return;
    }
}
