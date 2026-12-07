package com.yunke.helper.ui.newMain.material.screen;
final class MaterialLibraryScreenKt$ExpandNotchRightShape$1 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function3 {
    public static final com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchRightShape$1 a;

    static MaterialLibraryScreenKt$ExpandNotchRightShape$1()
    {
        com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchRightShape$1.a = new com.yunke.helper.ui.newMain.material.screen.MaterialLibraryScreenKt$ExpandNotchRightShape$1();
        return;
    }

    MaterialLibraryScreenKt$ExpandNotchRightShape$1()
    {
        super(3);
        return;
    }

    public bridge synthetic Object invoke(Object p3, Object p4, Object p5)
    {
        this.invoke-12SF9DM(((androidx.compose.ui.graphics.Path) p3), ((androidx.compose.ui.geometry.Size) p4).unbox-impl(), ((androidx.compose.ui.unit.LayoutDirection) p5));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke-12SF9DM(androidx.compose.ui.graphics.Path p4, long p5, androidx.compose.ui.unit.LayoutDirection p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$this$$receiver");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "<anonymous parameter 1>");
        p4.moveTo(androidx.compose.ui.geometry.Size.getWidth-impl(p5), 0);
        p4.lineTo(androidx.compose.ui.geometry.Size.getWidth-impl(p5), androidx.compose.ui.geometry.Size.getHeight-impl(p5));
        p4.lineTo(0, androidx.compose.ui.geometry.Size.getHeight-impl(p5));
        p4.arcTo(new androidx.compose.ui.geometry.Rect((- androidx.compose.ui.geometry.Size.getWidth-impl(p5)), (- androidx.compose.ui.geometry.Size.getHeight-impl(p5)), androidx.compose.ui.geometry.Size.getWidth-impl(p5), androidx.compose.ui.geometry.Size.getHeight-impl(p5)), 1119092736, -1028390912, 0);
        p4.close();
        return;
    }
}
