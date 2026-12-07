package com.yunke.live.business.director.lanso.player.video;
public final class CustomExoVideoPlayer$startVolumeListener$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer this$0;

    public CustomExoVideoPlayer$startVolumeListener$1$a(com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public final Object emit(com.yunke.live.business.h p4, kotlin.coroutines.c p5)
    {
        timber.log.Timber$b v5_1 = timber.log.Timber.a.v("VideoPlayer");
        String v0_2 = p4.a();
        Object[] v1_3 = new StringBuilder();
        v1_3.append("音量变化: ");
        v1_3.append(v0_2);
        Object[] v1_1 = new Object[0];
        v5_1.a(v1_3.toString(), v1_1);
        com.yunke.live.business.director.lanso.player.video.CustomExoVideoPlayer.K(this.this$0, p4.a());
        return kotlin.l.a;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((com.yunke.live.business.h) p1), p2);
    }
}
