package com.yunke.live.business.director.lanso.player.video;
public final class ExoDynamicAudioListPlayer$listenHookState$2$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer this$0;

    public ExoDynamicAudioListPlayer$listenHookState$2$a(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.live.business.h p4, kotlin.coroutines.c p5)
    {
        String v0_0 = p4.a();
        Object[] v1_3 = new StringBuilder();
        v1_3.append("volume:");
        v1_3.append(v0_0);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v1_1);
        kotlin.l v3_2 = com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer.d(this.this$0);
        if (v3_2 != null) {
            v3_2.setVolume(p4.a());
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.live.business.h) p1), p2);
    }
}
