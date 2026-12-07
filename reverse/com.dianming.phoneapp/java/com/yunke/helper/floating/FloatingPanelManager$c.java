package com.yunke.helper.floating;
final class FloatingPanelManager$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    public static final com.yunke.helper.floating.FloatingPanelManager$c a;

    static FloatingPanelManager$c()
    {
        com.yunke.helper.floating.FloatingPanelManager$c.a = new com.yunke.helper.floating.FloatingPanelManager$c();
        return;
    }

    FloatingPanelManager$c()
    {
        super(1);
        return;
    }

    public final void a(com.petterp.floatingx.core.internal.FxControlImpl p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "cancelled");
        com.yunke.helper.floating.FloatingPanelManager.a().remove(p2.getTag());
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.a(((com.petterp.floatingx.core.internal.FxControlImpl) p1));
        return kotlin.Unit.INSTANCE;
    }
}
