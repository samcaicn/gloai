package com.yunke.live.business.director.lanso.player.video;
public final class CustomExoAudioPlayer$listenHookState$2$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer this$0;

    public CustomExoAudioPlayer$listenHookState$2$a(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.live.business.h p3, kotlin.coroutines.c p4)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("volume:");
        v0_1.append(p3);
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v1_2);
        kotlin.l v2_2 = this.this$0.k();
        if (v2_2 != null) {
            v2_2.setVolume(p3.a());
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.live.business.h) p1), p2);
    }
}
