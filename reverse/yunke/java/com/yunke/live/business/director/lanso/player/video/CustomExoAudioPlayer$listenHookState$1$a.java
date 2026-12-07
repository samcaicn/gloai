package com.yunke.live.business.director.lanso.player.video;
public final class CustomExoAudioPlayer$listenHookState$1$a implements kotlinx.coroutines.flow.d {
    final synthetic com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer this$0;

    public CustomExoAudioPlayer$listenHookState$1$a(com.yunke.live.business.director.lanso.player.video.CustomExoAudioPlayer p1)
    {
        this.this$0 = p1;
        return;
    }

    public bridge synthetic Object emit(Object p1, kotlin.coroutines.c p2)
    {
        return this.emit(((Boolean) p1).booleanValue(), p2);
    }

    public final Object emit(boolean p3, kotlin.coroutines.c p4)
    {
        String v0_1 = new StringBuilder();
        v0_1.append("plugIn:");
        v0_1.append(p3);
        Object[] v1_2 = new Object[0];
        timber.log.Timber.a.a(v0_1.toString(), v1_2);
        if (p3 == 0) {
            if (!j3.b.a.c()) {
                kotlin.l v2_2 = this.this$0.k();
                if (v2_2 != null) {
                    v2_2.setVolume(com.yunke.api.live.LiveConfig.a.i());
                }
            } else {
                kotlin.l v2_4 = this.this$0.k();
                if (v2_4 != null) {
                    v2_4.setVolume(0);
                }
            }
        } else {
            kotlin.l v2_6 = this.this$0.k();
            if (v2_6 != null) {
                v2_6.setVolume(com.yunke.api.live.LiveConfig.a.i());
            }
        }
        return kotlin.l.a;
    }
}
