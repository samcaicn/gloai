package com.yunke.home.ui.liveStream.digitalperson;
public final class BaseChooseDigitalPersonFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment a;

    public BaseChooseDigitalPersonFragment$b(com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p3)
    {
        android.content.Context v2_2 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "requireContext(...)");
        com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity$Companion.to$default(com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity.Companion, v2_2, 0, 2, 0);
        return;
    }
}
