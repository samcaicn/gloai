package com.yunke.helper.ui.newMain.material.components;
final class MaterialActionPopupKt$PopupRow$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic int a;
    final synthetic float b;
    final synthetic float c;
    final synthetic String d;
    final synthetic kotlin.jvm.functions.Function0 e;
    final synthetic int f;

    MaterialActionPopupKt$PopupRow$2(int p1, float p2, float p3, String p4, kotlin.jvm.functions.Function0 p5, int p6)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        this.f = p6;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p8, int p9)
    {
        com.yunke.helper.ui.newMain.material.components.MaterialActionPopupKt.access$PopupRow-djqs-MU(this.a, this.b, this.c, this.d, this.e, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.f | 1)));
        return;
    }
}
