package com.yunke.home.ui.voicebank.player;
public final class SimpleAudioPlayer$handler$2$a extends android.os.Handler {
    public final synthetic com.yunke.home.ui.voicebank.player.SimpleAudioPlayer a;

    public SimpleAudioPlayer$handler$2$a(com.yunke.home.ui.voicebank.player.SimpleAudioPlayer p1, android.os.Looper p2)
    {
        this.a = p1;
        super(p2);
        return;
    }

    public void handleMessage(android.os.Message p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "msg");
        if (p4.what == 0) {
            int v4_5 = com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.c(this.a);
            if (v4_5 != 0) {
                long v0_6 = this.a;
                long v0_4 = ((int) ((((float) com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(v0_6).getCurrentPosition()) * 1120403456) / ((float) com.yunke.home.ui.voicebank.player.SimpleAudioPlayer.b(v0_6).getDuration())));
                v4_5.a(v0_4);
                if (v0_4 != 100) {
                    this.sendEmptyMessageDelayed(0, 1000);
                }
            }
        }
        return;
    }
}
