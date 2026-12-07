package com.yunke.live.business.director.studio.player;
public final class StudioExoAudioPlayer$listenHookState$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.studio.player.StudioExoAudioPlayer this$0;

    public StudioExoAudioPlayer$listenHookState$1$a(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.live.business.h p1, kotlin.coroutines.c p2)
    {
        if ((com.yunke.live.business.HeadsetDetectionManager.a.e()) || ((!com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.A(this.this$0)) || (!com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().isAudioHookStart()))) {
            int v1_5 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.x(this.this$0);
        } else {
            v1_5 = 0;
        }
        kotlin.l v0_2 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.z(this.this$0);
        if (v0_2 != null) {
            v0_2.setVolume(v1_5);
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.live.business.h) p1), p2);
    }
}
