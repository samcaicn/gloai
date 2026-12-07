package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$initLiveData$7 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$initLiveData$7(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(java.util.ArrayList p2)
    {
        if ((p2 != null) && (!p2.isEmpty())) {
            int v0_0 = com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.u(this.a);
            if (v0_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mYxzToolAdapter");
                v0_0 = 0;
            }
            v0_0.setNewInstance(p2);
            return;
        } else {
            this.a.d0();
            return;
        }
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((java.util.ArrayList) p1));
        return kotlin.Unit.INSTANCE;
    }
}
