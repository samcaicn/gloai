package com.yunke.home.ui.liveStream.quicklive.action;
final class LiveActionFragment$startLiveImmediate$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediate$1 INSTANCE;

    static LiveActionFragment$startLiveImmediate$1()
    {
        com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediate$1.INSTANCE = new com.yunke.home.ui.liveStream.quicklive.action.LiveActionFragment$startLiveImmediate$1();
        return;
    }

    public LiveActionFragment$startLiveImmediate$1()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.lxj.xpopup.core.BasePopupView) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.lxj.xpopup.core.BasePopupView p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        com.yunke.base.YKAppContext.Companion.getContext().getLiveService().stopCurrentLive();
        p1.p();
        return;
    }
}
