package com.yunke.helper.ui.materialHome;
final class MaterialLabelSettingActivity$initLiveData$2$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;

    MaterialLabelSettingActivity$initLiveData$2$1(String p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public final Boolean a(com.yunke.common.net.entity.MaterialGroupNameEntity p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "entity");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p2.getId(), this.a));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.a(((com.yunke.common.net.entity.MaterialGroupNameEntity) p1));
    }
}
