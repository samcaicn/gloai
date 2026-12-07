package com.yunke.helper.ui.home.frag;
final class SystemMsgFragment$initView$2 implements androidx.lifecycle.Observer {
    final synthetic com.yunke.helper.ui.home.frag.SystemMsgFragment a;

    SystemMsgFragment$initView$2(com.yunke.helper.ui.home.frag.SystemMsgFragment p1)
    {
        this.a = p1;
        return;
    }

    public final void a(Boolean p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "it");
        if (p2.booleanValue()) {
            com.yunke.helper.ui.home.frag.SystemMsgFragment.p(this.a).b(1);
        }
        return;
    }

    public bridge synthetic void onChanged(Object p1)
    {
        this.a(((Boolean) p1));
        return;
    }
}
