package com.yunke.home.ui.digitalperson;
public final class DigitalPersonFragment$a implements c1.b {
    public final synthetic com.yunke.home.ui.digitalperson.DigitalPersonFragment a;

    public DigitalPersonFragment$a(com.yunke.home.ui.digitalperson.DigitalPersonFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p2)
    {
        android.content.Context v1_2 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext(...)");
        com.yunke.home.ui.digitalperson.DigitalPersonDescActivity.Companion.to(v1_2);
        return;
    }
}
