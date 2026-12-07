package com.yunke.helper.ui.materialHome;
final class HomeMsgActivity$initView$1 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.materialHome.HomeMsgActivity a;

    HomeMsgActivity$initView$1(com.yunke.helper.ui.materialHome.HomeMsgActivity p1)
    {
        this.a = p1;
        return;
    }

    public final void a(Boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        if (p2.booleanValue()) {
            com.yunke.helper.ui.materialHome.HomeMsgActivity.L(this.a).q(com.yunke.helper.ui.materialHome.viewModel.HomeMsgViewModel$Intent$Refresh.a);
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((Boolean) p1));
        return;
    }
}
