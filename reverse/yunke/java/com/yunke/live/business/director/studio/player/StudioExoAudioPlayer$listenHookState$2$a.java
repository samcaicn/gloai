package com.yunke.live.business.director.studio.player;
public final class StudioExoAudioPlayer$listenHookState$2$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.studio.player.StudioExoAudioPlayer this$0;

    public StudioExoAudioPlayer$listenHookState$2$a(com.yunke.live.business.director.studio.player.StudioExoAudioPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.live.business.h p4, kotlin.coroutines.c p5)
    {
        int v4_1;
        p5 = timber.log.Timber.a;
        String v0_4 = p4.a();
        Object[] v1_2 = new StringBuilder();
        v1_2.append("volume:");
        v1_2.append(v0_4);
        String v2_0 = new Object[0];
        p5.a(v1_2.toString(), v2_0);
        if ((!com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.A(this.this$0)) || ((com.yunke.live.business.HeadsetDetectionManager.a.e()) || (!com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().isAudioHookStart()))) {
            if (p4.a() != 1065353216) {
                v4_1 = p4.a();
            } else {
                v4_1 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.x(this.this$0);
            }
        } else {
            v4_1 = 0;
        }
        String v0_12 = new StringBuilder();
        v0_12.append("finalVolume:");
        v0_12.append(v4_1);
        Object[] v1_3 = new Object[0];
        p5.a(v0_12.toString(), v1_3);
        kotlin.l v3_2 = com.yunke.live.business.director.studio.player.StudioExoAudioPlayer.z(this.this$0);
        if (v3_2 != null) {
            v3_2.setVolume(v4_1);
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.live.business.h) p1), p2);
    }
}
