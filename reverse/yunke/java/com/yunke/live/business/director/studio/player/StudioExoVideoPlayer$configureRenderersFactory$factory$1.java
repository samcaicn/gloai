package com.yunke.live.business.director.studio.player;
final class StudioExoVideoPlayer$configureRenderersFactory$factory$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic boolean $enableHookPcm;
    final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer this$0;

    public StudioExoVideoPlayer$configureRenderersFactory$factory$1(boolean p1, com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p2)
    {
        this.$enableHookPcm = p1;
        this.this$0 = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p9, int p10)
    {
        if (this.$enableHookPcm) {
            com.yunke.live.business.hook.audio.AudioPCMHookManager.setVideoChannelSampleRate$default(com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager(), com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.y(this.this$0), p9, p10, 0, 8, 0);
        }
        return;
    }
}
