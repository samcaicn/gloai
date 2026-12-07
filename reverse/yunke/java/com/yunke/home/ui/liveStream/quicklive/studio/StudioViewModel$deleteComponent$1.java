package com.yunke.home.ui.liveStream.quicklive.studio;
final class StudioViewModel$deleteComponent$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic String $componentId;

    public StudioViewModel$deleteComponent$1(String p1)
    {
        this.$componentId = p1;
        super(1);
        return;
    }

    public final Boolean invoke(com.yunke.api.studio.model.BaseComponent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        return Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(p2.getId(), this.$componentId));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.api.studio.model.BaseComponent) p1));
    }
}
