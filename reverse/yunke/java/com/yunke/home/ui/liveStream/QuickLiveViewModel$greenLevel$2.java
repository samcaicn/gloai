package com.yunke.home.ui.liveStream;
final class QuickLiveViewModel$greenLevel$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.liveStream.QuickLiveViewModel$greenLevel$2 INSTANCE;

    static QuickLiveViewModel$greenLevel$2()
    {
        com.yunke.home.ui.liveStream.QuickLiveViewModel$greenLevel$2.INSTANCE = new com.yunke.home.ui.liveStream.QuickLiveViewModel$greenLevel$2();
        return;
    }

    public QuickLiveViewModel$greenLevel$2()
    {
        super(0);
        return;
    }

    public final Integer invoke()
    {
        return Integer.valueOf(com.yunke.base.YKAppContext.Companion.getContext().getLiveService().getGreenLevel());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
