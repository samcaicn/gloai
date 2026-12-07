package com.yunke.home.ui.interactionbank;
public final class InteractionEnterTheMouthFragment$a implements c1.b {
    public final synthetic com.yunke.home.ui.interactionbank.InteractionEnterTheMouthFragment a;

    public InteractionEnterTheMouthFragment$a(com.yunke.home.ui.interactionbank.InteractionEnterTheMouthFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        androidx.fragment.app.FragmentActivity v0_2 = this.a.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireActivity(...)");
        v0_2.finish();
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }
}
