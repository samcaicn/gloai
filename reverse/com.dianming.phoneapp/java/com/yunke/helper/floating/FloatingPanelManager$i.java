package com.yunke.helper.floating;
final class FloatingPanelManager$i implements com.petterp.floatingx.system.SystemBackListener {
    final synthetic com.yunke.helper.floating.PanelConfig a;
    final synthetic com.yunke.helper.floating.PanelWindowHandle b;

    FloatingPanelManager$i(com.yunke.helper.floating.PanelConfig p1, com.yunke.helper.floating.PanelWindowHandle p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public final boolean a()
    {
        if (!this.a.u()) {
            this.b.g();
        }
        return 1;
    }
}
