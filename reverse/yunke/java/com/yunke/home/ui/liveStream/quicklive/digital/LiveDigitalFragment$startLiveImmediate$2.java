package com.yunke.home.ui.liveStream.quicklive.digital;
final class LiveDigitalFragment$startLiveImmediate$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment this$0;

    public LiveDigitalFragment$startLiveImmediate$2(com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment p1)
    {
        this.this$0 = p1;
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
        com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopCurrentLive();
        com.yunke.home.ui.liveStream.quicklive.digital.LiveDigitalFragment.P0(this.this$0);
        return;
    }
}
