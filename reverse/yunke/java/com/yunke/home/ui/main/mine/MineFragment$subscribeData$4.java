package com.yunke.home.ui.main.mine;
final class MineFragment$subscribeData$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$subscribeData$4(com.yunke.home.ui.main.mine.MineFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p2)
    {
        if (!(p2 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, com.android.lib.base.data.a.a)) {
                if (!(p2 instanceof p.a)) {
                    if ((p2 instanceof p.c)) {
                        this.this$0.dismissLoadingDialog();
                        android.content.Context v1_2 = this.this$0.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v1_2, "已是最新版本");
                    }
                    return;
                } else {
                    this.this$0.dismissLoadingDialog();
                    return;
                }
            } else {
                this.this$0.showLoadingDialog();
                return;
            }
        } else {
            this.this$0.dismissLoadingDialog();
            return;
        }
    }
}
