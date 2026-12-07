package com.yunke.live.business.director.lanso.player.video;
final class ExoDynamicAudioListPlayer$create$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer this$0;

    public ExoDynamicAudioListPlayer$create$1(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p13, int p14)
    {
        if (!com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.e(this.this$0)) {
            com.yunke.live.business.hook.audio.AudioPCMHookManager.setMainChannelSampleRate$default(com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager(), p13, p14, 0, 4, 0);
            return;
        } else {
            com.yunke.live.business.hook.audio.AudioPCMHookManager.setBgChannelSampleRate$default(com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager(), p13, p14, 0, 4, 0);
            return;
        }
    }
}
