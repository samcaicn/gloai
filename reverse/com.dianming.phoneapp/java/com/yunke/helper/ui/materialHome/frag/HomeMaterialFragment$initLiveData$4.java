package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$initLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$initLiveData$4(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p2)
    {
        int v0_1 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.t(this.a);
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.setNewInstance(p2);
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.A(this.a);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
