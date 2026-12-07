package com.yunke.home.ui.liveStream.digitalperson;
final class BaseChooseDigitalPersonFragment$showNotPushingConfirmDialog$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic int $scriptId;
    final synthetic com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment this$0;

    public BaseChooseDigitalPersonFragment$showNotPushingConfirmDialog$2(com.yunke.home.ui.liveStream.digitalperson.BaseChooseDigitalPersonFragment p1, int p2)
    {
        this.this$0 = p1;
        this.$scriptId = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.lxj.xpopup.core.BasePopupView) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.lxj.xpopup.core.BasePopupView p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "it");
        p3.p();
        android.content.Context v0_2 = this.this$0.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "requireContext(...)");
        com.yunke.home.ui.digitalperson.ShowDigitalPersonActivity.Companion.to(v0_2, Integer.valueOf(this.$scriptId));
        return;
    }
}
