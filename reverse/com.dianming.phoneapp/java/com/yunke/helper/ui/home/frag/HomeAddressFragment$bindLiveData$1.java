package com.yunke.helper.ui.home.frag;
final class HomeAddressFragment$bindLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.home.frag.HomeAddressFragment a;
    final synthetic boolean b;

    HomeAddressFragment$bindLiveData$1(com.yunke.helper.ui.home.frag.HomeAddressFragment p1, boolean p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final void a(Integer p3)
    {
        String v0_0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        com.yunke.helper.ui.home.frag.HomeAddressFragment.z(v0_0, p3.intValue());
        if ((p3.intValue() == 0) || (this.b)) {
            com.yunke.util.LogUtils v3_2 = com.yunke.helper.ui.home.frag.HomeAddressFragment.v(this.a);
            String v0_1 = 0;
            if (v3_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_2 = 0;
            }
            String v1_2 = com.yunke.helper.ui.home.frag.HomeAddressFragment.s(this.a);
            if (v1_2 != null) {
                v0_1 = v1_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("emptyView");
            }
            v3_2.setEmptyView(v0_1);
            com.yunke.helper.ui.home.frag.HomeAddressFragment.y(this.a).q(0);
            com.yunke.util.LogUtils.a.c("------首次进来 去获取手机数据");
        }
        com.yunke.helper.ui.home.frag.HomeAddressFragment.r(this.a);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((Integer) p1));
        return kotlin.Unit.INSTANCE;
    }
}
