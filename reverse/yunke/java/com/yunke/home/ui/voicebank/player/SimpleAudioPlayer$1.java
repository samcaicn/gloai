package com.yunke.home.ui.voicebank.player;
public final class SimpleAudioPlayer$1 implements androidx.lifecycle.DefaultLifecycleObserver {
    public final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer a;

    public SimpleAudioPlayer$1(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1)
    {
        this.a = p1;
        return;
    }

    public void onDestroy(androidx.lifecycle.LifecycleOwner p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "owner");
        com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.f(this.a, 0);
        timber.log.Timber$a v2_5 = this.a;
        try {
            if (com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(v2_5).isPlaying()) {
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(v2_5).stop();
            }
            try {
                com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(this.a).release();
            } catch (Throwable v1_3) {
                timber.log.Timber.a.s(v1_3);
            }
            return;
        } catch (timber.log.Timber$a v2_1) {
            timber.log.Timber.a.s(v2_1);
        }
    }

    public void onPause(androidx.lifecycle.LifecycleOwner p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "owner");
        super.onPause(p2);
        this.a.j();
        return;
    }
}
