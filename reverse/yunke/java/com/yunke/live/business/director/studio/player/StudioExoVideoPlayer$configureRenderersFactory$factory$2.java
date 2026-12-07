package com.yunke.live.business.director.studio.player;
final class StudioExoVideoPlayer$configureRenderersFactory$factory$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic boolean $enableHookPcm;
    final synthetic com.yunke.live.business.director.studio.player.StudioExoVideoPlayer this$0;

    public StudioExoVideoPlayer$configureRenderersFactory$factory$2(boolean p1, com.yunke.live.business.director.studio.player.StudioExoVideoPlayer p2)
    {
        this.$enableHookPcm = p1;
        this.this$0 = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((byte[]) p1));
        return kotlin.l.a;
    }

    public final void invoke(byte[] p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "audioData");
        if (this.$enableHookPcm) {
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().putVideoChannelPcm(com.yunke.live.business.director.studio.player.StudioExoVideoPlayer.y(this.this$0), p2);
        }
        return;
    }
}
