package com.yunke.home.ui.liveStream.audio.remote;
final class ChooseAudioRemoteViewModel$playOnLine$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$playOnLine$2 INSTANCE;

    static ChooseAudioRemoteViewModel$playOnLine$2()
    {
        com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$playOnLine$2.INSTANCE = new com.yunke.home.ui.liveStream.audio.remote.ChooseAudioRemoteViewModel$playOnLine$2();
        return;
    }

    public ChooseAudioRemoteViewModel$playOnLine$2()
    {
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        return Boolean.valueOf(com.yunke.base.YKAppContext.Companion.getContext().getLiveService().isPlayOnline());
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
