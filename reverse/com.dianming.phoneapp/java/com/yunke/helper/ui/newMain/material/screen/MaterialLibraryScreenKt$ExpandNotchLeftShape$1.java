package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$ExpandNotchLeftShape$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchLeftShape$1 a;

    static MaterialLibraryScreenKt$ExpandNotchLeftShape$1()
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchLeftShape$1.a = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchLeftShape$1();
        return;
    }

    MaterialLibraryScreenKt$ExpandNotchLeftShape$1()
    {
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p3, Object p4, Object p5)
    {
        this.invoke-12SF9DM(((androidx.compose.ui.graphics.Path) p3), ((androidx.compose.ui.geometry.Size) p4).unbox-impl(), ((androidx.compose.ui.unit.LayoutDirection) p5));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke-12SF9DM(androidx.compose.ui.graphics.Path p5, long p6, androidx.compose.ui.unit.LayoutDirection p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$this$$receiver");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "<anonymous parameter 1>");
        p5.moveTo(0, 0);
        p5.lineTo(0, androidx.compose.ui.geometry.Size.getHeight-impl(p6));
        p5.lineTo(androidx.compose.ui.geometry.Size.getWidth-impl(p6), androidx.compose.ui.geometry.Size.getHeight-impl(p6));
        p5.arcTo(new androidx.compose.ui.geometry.Rect(0, (- androidx.compose.ui.geometry.Size.getHeight-impl(p6)), (androidx.compose.ui.geometry.Size.getWidth-impl(p6) * 1073741824), androidx.compose.ui.geometry.Size.getHeight-impl(p6)), 1119092736, 1119092736, 0);
        p5.close();
        return;
    }
}
