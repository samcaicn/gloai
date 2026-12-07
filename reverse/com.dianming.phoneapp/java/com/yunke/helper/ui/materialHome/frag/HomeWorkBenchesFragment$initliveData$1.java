package com.yunke.helper.ui.materialHome.frag;
final class HomeWorkBenchesFragment$initliveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment a;

    HomeWorkBenchesFragment$initliveData$1(com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p2)
    {
        int v0_1 = com.yunke.helper.ui.materialHome.frag.HomeWorkBenchesFragment.o(this.a);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mWcAdapter");
            v0_1 = 0;
        }
        v0_1.setNewInstance(p2);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
