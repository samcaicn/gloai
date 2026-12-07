package com.yunke.home.ui.settings;
final class MoreSettingsActivity$bindSwitchRow$1$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.kyleduo.switchbutton.SwitchButton $switch;

    public MoreSettingsActivity$bindSwitchRow$1$1(com.kyleduo.switchbutton.SwitchButton p1)
    {
        this.$switch = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((android.view.View) p1));
        return kotlin.l.a;
    }

    public final void invoke(android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        this.$switch.toggle();
        return;
    }
}
