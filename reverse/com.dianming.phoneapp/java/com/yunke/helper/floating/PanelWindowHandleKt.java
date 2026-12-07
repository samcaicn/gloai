package com.yunke.helper.floating;
public final class PanelWindowHandleKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal LocalFloatingPanelWindow;

    static PanelWindowHandleKt()
    {
        com.yunke.helper.floating.PanelWindowHandleKt.LocalFloatingPanelWindow = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(com.yunke.helper.floating.PanelWindowHandleKt$a.a);
        return;
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal getLocalFloatingPanelWindow()
    {
        return com.yunke.helper.floating.PanelWindowHandleKt.LocalFloatingPanelWindow;
    }
}
