package com.yunke.helper.ui.home.frag;
final class FunctionMenuNewFragment$initRecyclerView$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.FunctionMenuNewFragment a;

    FunctionMenuNewFragment$initRecyclerView$3(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.FunctionGroup p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tool");
        com.yunke.helper.ui.BrowserUtil.b(this.a.requireActivity());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.FunctionGroup) p1));
        return kotlin.Unit.INSTANCE;
    }
}
