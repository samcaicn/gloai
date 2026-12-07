package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$AssistPanelContent$2$b extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.floating.PanelWindowHandle a;

    AssistPanelScreenKt$AssistPanelContent$2$b(com.yunke.helper.floating.PanelWindowHandle p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.layout.LayoutCoordinates) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.layout.LayoutCoordinates p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "coords");
        float v0_3 = androidx.compose.ui.layout.LayoutCoordinatesKt.positionInRoot(p11);
        com.yunke.helper.floating.PanelWindowHandle v2 = this.a;
        if (v2 != null) {
            v2.x(kotlin.collections.CollectionsKt.listOf(new com.yunke.helper.floating.PanelWindowHandle$DragScrollExclusion(new android.graphics.RectF(androidx.compose.ui.geometry.Offset.getX-impl(v0_3), androidx.compose.ui.geometry.Offset.getY-impl(v0_3), (androidx.compose.ui.geometry.Offset.getX-impl(v0_3) + ((float) androidx.compose.ui.unit.IntSize.getWidth-impl(p11.getSize-YbymL2g()))), (androidx.compose.ui.geometry.Offset.getY-impl(v0_3) + ((float) androidx.compose.ui.unit.IntSize.getHeight-impl(p11.getSize-YbymL2g())))), com.yunke.helper.assistreply.screen.AssistPanelScreenKt$AssistPanelContent$2$b$a.a)));
        }
        return;
    }
}
