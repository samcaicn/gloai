package com.yunke.helper.ui.materialHome.frag;
final class HomeMineFragment$bindLiveData$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.materialHome.frag.HomeMineFragment a;

    HomeMineFragment$bindLiveData$4(com.yunke.helper.ui.materialHome.frag.HomeMineFragment p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final void a(com.yunke.common.net.entity.UpdateAppEntity p3)
    {
        com.yunke.helper.ui.materialHome.frag.HomeMineFragment v0 = this.a;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p3, "it");
        com.yunke.helper.ui.materialHome.frag.HomeMineFragment.v(v0, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.yunke.common.net.entity.UpdateAppEntity) p1));
        return kotlin.Unit.INSTANCE;
    }
}
