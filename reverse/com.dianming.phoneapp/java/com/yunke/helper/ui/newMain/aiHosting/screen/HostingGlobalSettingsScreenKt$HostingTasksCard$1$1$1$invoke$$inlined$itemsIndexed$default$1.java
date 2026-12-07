package com.yunke.helper.ui.newMain.aiHosting.screen;
public final class HostingGlobalSettingsScreenKt$HostingTasksCard$1$1$1$invoke$$inlined$itemsIndexed$default$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function2 a;
    final synthetic java.util.List b;

    public HostingGlobalSettingsScreenKt$HostingTasksCard$1$1$1$invoke$$inlined$itemsIndexed$default$1(kotlin.jvm.functions.Function2 p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final Object invoke(int p4)
    {
        return this.a.invoke(Integer.valueOf(p4), this.b.get(p4));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Number) p1).intValue());
    }
}
