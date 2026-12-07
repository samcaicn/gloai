package com.yunke.live.business.director.lanso.player.video;
final class BGDynamicAudioListPlayer$create$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    public static final com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$1 INSTANCE;

    static BGDynamicAudioListPlayer$create$1()
    {
        com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$1.INSTANCE = new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$1();
        return;
    }

    public BGDynamicAudioListPlayer$create$1()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p7, int p8)
    {
        com.yunke.live.business.hook.audio.AudioPCMHookManager.setBgEnvironmentChannelSampleRate$default(com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager(), p7, p8, 0, 4, 0);
        return;
    }
}
