package com.yunke.live.business.director.lanso.player.video;
public final class CustomExoVideoPlayer$startVolumeListener$2$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer this$0;

    public CustomExoVideoPlayer$startVolumeListener$2$a(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.live.business.h p1, kotlin.coroutines.c p2)
    {
        if (p1.a() == 1065353216) {
            com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.f0(this.this$0, 0, 1, 0);
        }
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.live.business.h) p1), p2);
    }
}
