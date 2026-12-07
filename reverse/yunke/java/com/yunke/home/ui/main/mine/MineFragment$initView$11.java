package com.yunke.home.ui.main.mine;
final class MineFragment$initView$11 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$initView$11(com.yunke.home.ui.main.mine.MineFragment p1)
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

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        android.content.Context v1_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.newai.dataset.DatasetActivity.Companion.start(v1_2);
        return;
    }
}
