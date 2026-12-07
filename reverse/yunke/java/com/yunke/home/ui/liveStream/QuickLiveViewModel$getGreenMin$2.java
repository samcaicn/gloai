package com.yunke.home.ui.liveStream;
final class QuickLiveViewModel$getGreenMin$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.liveStream.QuickLiveViewModel$getGreenMin$2 INSTANCE;

    static QuickLiveViewModel$getGreenMin$2()
    {
        com.yunke.home.ui.liveStream.QuickLiveViewModel$getGreenMin$2.INSTANCE = new com.yunke.home.ui.liveStream.QuickLiveViewModel$getGreenMin$2();
        return;
    }

    public QuickLiveViewModel$getGreenMin$2()
    {
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf(com.yunke.base.YKAppContext.Companion.getContext().getLiveService().getGreenMin());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
