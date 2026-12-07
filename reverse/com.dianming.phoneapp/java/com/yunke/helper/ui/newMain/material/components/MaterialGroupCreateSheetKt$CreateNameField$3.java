package com.yunke.helper.ui.newMain.material.components;
final class MaterialGroupCreateSheetKt$CreateNameField$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic androidx.compose.ui.Modifier d;
    final synthetic int e;
    final synthetic int f;

    MaterialGroupCreateSheetKt$CreateNameField$3(String p1, kotlin.jvm.functions.Function1 p2, kotlin.jvm.functions.Function0 p3, androidx.compose.ui.Modifier p4, int p5, int p6)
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
        com.yunke.helper.ui.newMain.material.components.MaterialGroupCreateSheetKt.access$CreateNameField(this.a, this.b, this.c, this.d, p8, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)), this.f);
        return;
    }
}
