package com.yunke.home.ui.main.mine;
final class MineFragment$initView$10 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$initView$10(com.yunke.home.ui.main.mine.MineFragment p1)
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

    public final void invoke(android.view.View p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "it");
        y1.a$a v13_1 = new y1.a$a(this.this$0.requireContext()).n(1).j(Boolean.TRUE);
        android.content.Context v1_1 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext(...)");
        v13_1.d(new com.yunke.home.ui.dialog.CommonDialog(v1_1, "提醒", "清除缓存后，素材需重新下载。\n确定清除吗？", 0, "取消", "确定", com.yunke.home.ui.main.mine.MineFragment$initView$10$1.INSTANCE, new com.yunke.home.ui.main.mine.MineFragment$initView$10$2(this.this$0), 0, 264, 0)).J();
        return;
    }
}
