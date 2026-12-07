package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$MaterialLibraryContent$onImagesClick$1$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic androidx.compose.runtime.MutableState a;
    final synthetic androidx.compose.runtime.MutableState b;

    MaterialLibraryScreenKt$MaterialLibraryContent$onImagesClick$1$1(androidx.compose.runtime.MutableState p1, androidx.compose.runtime.MutableState p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public final void a(java.util.List p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "images");
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$MaterialLibraryContent$lambda$32(this.a, p2);
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt.access$MaterialLibraryContent$lambda$35(this.b, p3);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.a(((java.util.List) p1), ((Number) p2).intValue());
        return kotlin.Unit.INSTANCE;
    }
}
