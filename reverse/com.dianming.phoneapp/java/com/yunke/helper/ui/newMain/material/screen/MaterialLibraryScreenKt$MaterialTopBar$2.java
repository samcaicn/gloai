package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialTopBar$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic com.yunke.helper.ui.newMain.material.model.MaterialViewType a;
    final synthetic kotlin.jvm.functions.Function0 b;
    final synthetic kotlin.jvm.functions.Function0 c;
    final synthetic kotlin.jvm.functions.Function0 d;
    final synthetic int e;

    MaterialLibraryScreenKt$MaterialTopBar$2(com.yunke.helper.ui.newMain.material.model.MaterialViewType p1, kotlin.jvm.functions.Function0 p2, kotlin.jvm.functions.Function0 p3, kotlin.jvm.functions.Function0 p4, int p5)
    {
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        this.e = p5;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((androidx.compose.runtime.Composer) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.Composer p7, int p8)
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$MaterialTopBar(this.a, this.b, this.c, this.d, p7, androidx.compose.runtime.RecomposeScopeImplKt.updateChangedFlags((this.e | 1)));
        return;
    }
}
