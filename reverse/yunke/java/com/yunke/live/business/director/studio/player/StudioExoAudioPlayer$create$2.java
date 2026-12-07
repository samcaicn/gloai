package com.yunke.live.business.director.studio.player;
final class StudioExoAudioPlayer$create$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.live.business.director.studio.player.StudioExoAudioPlayer this$0;

    public StudioExoAudioPlayer$create$2(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p1)
    {
        this.this$0 = p1;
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
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if (!com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.B(this.this$0)) {
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().putPlayerAudioChannelPcm(p2);
            return;
        } else {
            com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().putBgChannelPcm(p2);
            return;
        }
    }
}
