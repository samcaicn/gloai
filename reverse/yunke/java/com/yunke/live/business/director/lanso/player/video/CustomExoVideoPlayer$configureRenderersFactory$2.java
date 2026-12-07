package com.yunke.live.business.director.lanso.player.video;
final class CustomExoVideoPlayer$configureRenderersFactory$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic boolean $enableHookPcm;

    public CustomExoVideoPlayer$configureRenderersFactory$2(boolean p1)
    {
        this.$enableHookPcm = p1;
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
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().putVideoChannelPcm(1, p2);
        }
        return;
    }
}
