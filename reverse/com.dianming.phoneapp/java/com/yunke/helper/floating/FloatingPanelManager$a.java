package com.yunke.helper.floating;
final class FloatingPanelManager$a implements com.petterp.floatingx.core.FxListener {
    private final com.yunke.helper.floating.FloatingPanelOwner a;
    private final androidx.compose.ui.platform.ComposeView b;
    private final com.petterp.floatingx.core.FxControl c;
    private final com.yunke.helper.floating.PanelWindowHandle d;

    public FloatingPanelManager$a(com.yunke.helper.floating.FloatingPanelOwner p2, androidx.compose.ui.platform.ComposeView p3, com.petterp.floatingx.core.FxControl p4, com.yunke.helper.floating.PanelWindowHandle p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "owner");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "composeView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "control");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "windowHandle");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        return;
    }

    public void a(com.petterp.floatingx.core.FxControl p1, float p2, float p3)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.e(this, p1, p2, p3);
        return;
    }

    public void b(com.petterp.floatingx.core.FxControl p1, android.view.View p2)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.c(this, p1, p2);
        return;
    }

    public void c(com.petterp.floatingx.core.FxControl p1)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.g(this, p1);
        return;
    }

    public void d(com.petterp.floatingx.core.FxControl p1)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.d(this, p1);
        return;
    }

    public void e(com.petterp.floatingx.core.FxControl p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "control");
        this.a.c();
        return;
    }

    public void f(com.petterp.floatingx.core.FxControl p1, com.petterp.floatingx.core.layout.FxAnchor p2)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.j(this, p1, p2);
        return;
    }

    public void g(com.petterp.floatingx.core.FxControl p1)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.a(this, p1);
        return;
    }

    public void h(com.petterp.floatingx.core.FxControl p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "control");
        this.d.q();
        this.b.disposeComposition();
        this.a.a();
        return;
    }

    public void i(com.petterp.floatingx.core.FxControl p1, float p2, float p3)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.f(this, p1, p2, p3);
        return;
    }

    public void j(com.petterp.floatingx.core.FxControl p1, android.view.View p2)
    {
        com.petterp.floatingx.core.FxListener$DefaultImpls.i(this, p1, p2);
        return;
    }

    public void k(com.petterp.floatingx.core.FxControl p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "control");
        this.a.b();
        return;
    }

    public final androidx.compose.ui.platform.ComposeView l()
    {
        return this.b;
    }

    public final com.petterp.floatingx.core.FxControl m()
    {
        return this.c;
    }

    public final com.yunke.helper.floating.FloatingPanelOwner n()
    {
        return this.a;
    }

    public final com.yunke.helper.floating.PanelWindowHandle o()
    {
        return this.d;
    }
}
