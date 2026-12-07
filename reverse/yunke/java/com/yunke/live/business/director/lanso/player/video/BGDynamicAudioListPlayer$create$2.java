package com.yunke.live.business.director.lanso.player.video;
final class BGDynamicAudioListPlayer$create$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$2 INSTANCE;

    static BGDynamicAudioListPlayer$create$2()
    {
        com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$2.INSTANCE = new com.yunke.live.business.director.lanso.player.video.BGDynamicAudioListPlayer$create$2();
        return;
    }

    public BGDynamicAudioListPlayer$create$2()
    {
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((byte[]) p1));
        return kotlin.l.a;
    }

    public final void invoke(byte[] p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "data");
        com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().putBgEnvChannelPcm(p1);
        return;
    }
}
