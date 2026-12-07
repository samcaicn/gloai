package com.yunke.helper.floating;
public final synthetic class c implements android.view.ViewTreeObserver$OnWindowFocusChangeListener {
    public final synthetic com.yunke.helper.floating.PanelWindowHandle a;

    public synthetic c(com.yunke.helper.floating.PanelWindowHandle p1)
    {
        this.a = p1;
        return;
    }

    public final void onWindowFocusChanged(boolean p2)
    {
        com.yunke.helper.floating.PanelWindowHandle.b(this.a, p2);
        return;
    }
}
