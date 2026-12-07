package com.yunke.home.ui.liveStream.quicklive.studio;
final class DigitalPersonHelper$showDigitalPersonMergeConfirmDialog$dialog$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.api.studio.model.DigitalPersonComponent $digitalPersonComponent;
    final synthetic j4.a $onProceed;
    final synthetic com.yunke.home.ui.liveStream.quicklive.studio.a this$0;

    public DigitalPersonHelper$showDigitalPersonMergeConfirmDialog$dialog$2(com.yunke.home.ui.liveStream.quicklive.studio.a p1, com.yunke.api.studio.model.DigitalPersonComponent p2, j4.a p3)
    {
        this.$digitalPersonComponent = p2;
        this.$onProceed = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.lxj.xpopup.core.BasePopupView) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.lxj.xpopup.core.BasePopupView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        p2.p();
        com.yunke.home.ui.liveStream.quicklive.studio.a.d(0, this.$digitalPersonComponent, this.$onProceed);
        return;
    }
}
