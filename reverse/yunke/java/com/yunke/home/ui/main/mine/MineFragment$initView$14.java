package com.yunke.home.ui.main.mine;
final class MineFragment$initView$14 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$initView$14(com.yunke.home.ui.main.mine.MineFragment p1)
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
        this.this$0.requireContext().startActivity(new android.content.Intent(this.this$0.requireContext(), com.yunke.home.ui.settings.MoreSettingsActivity));
        return;
    }
}
