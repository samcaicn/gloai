package com.yunke.live.business.director.lanso.player.video;
public final class ExoDynamicAudioListPlayer$listenHookState$3$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer this$0;

    public ExoDynamicAudioListPlayer$listenHookState$3$a(com.yunke.live.business.director.lanso.player.video.ExoDynamicAudioListPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.api.live.model.AudioInfo p1, kotlin.coroutines.c p2)
    {
        if (p1 != null) {
            this.this$0.m(p1);
            return kotlin.l.a;
        } else {
            return kotlin.l.a;
        }
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.api.live.model.AudioInfo) p1), p2);
    }
}
