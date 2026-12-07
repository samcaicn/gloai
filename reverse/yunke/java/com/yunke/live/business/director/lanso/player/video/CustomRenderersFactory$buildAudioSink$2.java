package com.yunke.live.business.director.lanso.player.video;
public final class CustomRenderersFactory$buildAudioSink$2 implements androidx.media3.exoplayer.audio.TeeAudioProcessor$AudioBufferSink {
    public final synthetic com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory a;

    public CustomRenderersFactory$buildAudioSink$2(com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory p1)
    {
        this.a = p1;
        return;
    }

    public void flush(int p3, int p4, int p5)
    {
        com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory.c(this.a).invoke(Integer.valueOf(p3), Integer.valueOf(p4));
        com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory.f(this.a, p3);
        com.yunke.live.business.hook.audio.PcmDelayLine v2_2 = com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory.b(this.a);
        if (v2_2 != null) {
            v2_2.onFormatChanged(p3, p4);
        }
        return;
    }

    public void handleBuffer(java.nio.ByteBuffer p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "buffer");
        if ((com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory.e(this.a)) && ((!com.yunke.live.business.HeadsetDetectionManager.a.e()) && (p3.hasRemaining()))) {
            byte[] v3_1 = com.yunke.live.business.hook.audio.PcmByteArrayPool.INSTANCE.takeRemaining(p3);
            com.yunke.live.business.hook.audio.SimLabAudioTap v0_4 = com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory.b(this.a);
            if ((v0_4 != null) && ((v0_4.getDelayMs() > 0) && (com.yunke.live.YKLiveService.Companion.getInstance().getAudioPCMHookManager().isAudioHookStart()))) {
                v3_1 = v0_4.process(v3_1);
            }
            com.yunke.live.business.avsync.h.a.d();
            if (v3_1.length > 0) {
                com.yunke.live.business.hook.audio.SimLabAudioTap.INSTANCE.enqueue(v3_1, v3_1.length);
            }
            com.yunke.live.business.director.lanso.player.video.CustomRenderersFactory.d(this.a).invoke(v3_1);
        }
        return;
    }
}
