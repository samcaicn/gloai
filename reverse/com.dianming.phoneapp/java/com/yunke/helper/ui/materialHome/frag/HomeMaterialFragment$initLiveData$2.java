package com.yunke.helper.ui.materialHome.frag;
final class HomeMaterialFragment$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment a;

    HomeMaterialFragment$initLiveData$2(com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment p1)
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

    public final void invoke(java.util.List p5)
    {
        String v1_5 = ((com.yunke.common.net.entity.MaterialGroupNameEntity) p5.get(0)).getId();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("it.get(0).id");
        v2_1.append(v1_5);
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment v0_1 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "it");
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.x(v0_1, p5);
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.y(this.a, p5);
        com.yunke.helper.ui.materialHome.frag.HomeMaterialFragment.A(this.a);
        return;
    }
}
