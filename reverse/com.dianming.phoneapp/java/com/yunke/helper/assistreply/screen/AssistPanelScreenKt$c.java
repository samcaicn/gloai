package com.yunke.helper.assistreply.screen;
final class AssistPanelScreenKt$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.assistreply.screen.AssistPanelScreenKt$c a;

    static AssistPanelScreenKt$c()
    {
        com.yunke.helper.assistreply.screen.AssistPanelScreenKt$c.a = new com.yunke.helper.assistreply.screen.AssistPanelScreenKt$c();
        return;
    }

    AssistPanelScreenKt$c()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((androidx.compose.ui.layout.LayoutCoordinates) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.ui.layout.LayoutCoordinates p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "coords");
        if (com.yunke.helper.assistreply.AssistReplyManager.a.i0()) {
            String v0_5 = androidx.compose.ui.unit.IntSize.getWidth-impl(p4.getSize-YbymL2g());
            String v4_1 = androidx.compose.ui.unit.IntSize.getHeight-impl(p4.getSize-YbymL2g());
            StringBuilder v1_2 = new StringBuilder();
            v1_2.append("AssistReply [PANEL] cardMeasuredPx=");
            v1_2.append(v0_5);
            v1_2.append("x");
            v1_2.append(v4_1);
            com.yunke.util.j.d(v1_2.toString());
        }
        return;
    }
}
