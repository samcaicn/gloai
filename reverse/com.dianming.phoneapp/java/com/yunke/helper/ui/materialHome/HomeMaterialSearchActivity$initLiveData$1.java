package com.yunke.helper.ui.materialHome;
final class HomeMaterialSearchActivity$initLiveData$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity a;

    HomeMaterialSearchActivity$initLiveData$1(com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p3)
    {
        if ((p3 != null) && (!p3.isEmpty())) {
            com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity v0_1 = this.a;
            String v3_1 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) p3.get(0)).getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "it[0].id");
            com.yunke.helper.ui.materialHome.HomeMaterialSearchActivity.Q(v0_1, v3_1);
        }
        return;
    }
}
