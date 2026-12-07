package com.yunke.helper.ui.home.frag;
final class FunctionMenuNewFragment$initRecyclerView$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.FunctionMenuNewFragment a;

    FunctionMenuNewFragment$initRecyclerView$2(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.repository.model.HomeFunctionItem p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "tool");
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment.p(this.a, p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.repository.model.HomeFunctionItem) p1));
        return kotlin.Unit.INSTANCE;
    }
}
