package com.yunke.helper.ui.newMain.material.components;
public final class MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic kotlin.jvm.functions.Function1 a;
    final synthetic java.util.List b;

    public MaterialGroupPickSheetKt$MaterialGroupPickSheet$2$2$invoke$$inlined$items$2(kotlin.jvm.functions.Function1 p1, java.util.List p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public final Object invoke(int p3)
    {
        return this.a.invoke(this.b.get(p3));
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((Number) p1).intValue());
    }
}
