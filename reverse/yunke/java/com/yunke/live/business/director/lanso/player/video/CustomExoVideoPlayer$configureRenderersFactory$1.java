package com.yunke.live.business.director.lanso.player.video;
final class CustomExoVideoPlayer$configureRenderersFactory$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic boolean $enableHookPcm;

    public CustomExoVideoPlayer$configureRenderersFactory$1(boolean p1)
    {
        this.$enableHookPcm = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p8, int p9)
    {
        if (this.$enableHookPcm) {
            com.yunke.live.business.hook.audio.AudioPCMHookManager.setVideoChannelSampleRate$default(com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager(), 1, p8, p9, 0, 8, 0);
        }
        return;
    }
}
