package com.yunke.live.business.director.lanso.player.video;
public final class CustomAudioSink implements androidx.media3.exoplayer.audio.AudioSink {
    public final androidx.media3.exoplayer.audio.AudioSink a;
    public final j4.p b;
    public final j4.l c;
    public final boolean d;
    public long e;

    public CustomAudioSink(androidx.media3.exoplayer.audio.AudioSink p2, j4.p p3, j4.l p4, boolean p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "wrappedSink");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onConfigCallback");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onFrameOutCallback");
        this.a = p2;
        this.b = p3;
        this.c = p4;
        this.d = p5;
        this.e = -1;
        return;
    }

    public final void a(byte[] p3, long p4)
    {
        if (((p3.length != 4096) && ((p3.length != 2048) && ((p3.length != 4608) && (p3.length != 2304)))) || (this.e == p4)) {
            if (this.e != p4) {
                this.e = p4;
                this.c.invoke(p3);
            }
            return;
        } else {
            this.e = p4;
            this.c.invoke(p3);
            return;
        }
    }

    public void configure(androidx.media3.common.Format p3, int p4, int[] p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "inputFormat");
        this.a.configure(p3, p4, p5);
        if (this.d) {
            Integer v4_3 = p3.sampleRate;
            Integer v3_2 = p3.channelCount;
            timber.log.Timber$b v5_1 = timber.log.Timber.a.v("CustomAudioSink");
            String v0_2 = new StringBuilder();
            v0_2.append("configure: ");
            v0_2.append(v4_3);
            v0_2.append(", ");
            v0_2.append(v3_2);
            Object[] v1_3 = new Object[0];
            v5_1.k(v0_2.toString(), v1_3);
            this.b.invoke(Integer.valueOf(v4_3), Integer.valueOf(v3_2));
        }
        return;
    }

    public void disableTunneling()
    {
        this.a.disableTunneling();
        return;
    }

    public void enableTunnelingV21()
    {
        this.a.enableTunnelingV21();
        return;
    }

    public void flush()
    {
        this.a.flush();
        return;
    }

    public androidx.media3.common.AudioAttributes getAudioAttributes()
    {
        return this.a.getAudioAttributes();
    }

    public long getAudioTrackBufferSizeUs()
    {
        return this.a.getAudioTrackBufferSizeUs();
    }

    public long getCurrentPositionUs(boolean p1)
    {
        return this.a.getCurrentPositionUs(p1);
    }

    public androidx.media3.exoplayer.audio.AudioOffloadSupport getFormatOffloadSupport(androidx.media3.common.Format p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "format");
        androidx.media3.exoplayer.audio.AudioOffloadSupport v1_2 = this.a.getFormatOffloadSupport(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "getFormatOffloadSupport(...)");
        return v1_2;
    }

    public int getFormatSupport(androidx.media3.common.Format p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        return this.a.getFormatSupport(p2);
    }

    public androidx.media3.common.PlaybackParameters getPlaybackParameters()
    {
        return this.a.getPlaybackParameters();
    }

    public boolean getSkipSilenceEnabled()
    {
        return this.a.getSkipSilenceEnabled();
    }

    public boolean handleBuffer(java.nio.ByteBuffer p3, long p4, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "buffer");
        if ((this.d) && (!com.yunke.live.business.HeadsetDetectionManager.a.e())) {
            int v0_4 = p3.position();
            if (p3.hasRemaining()) {
                this.a(com.yunke.live.business.hook.audio.PcmByteArrayPool.INSTANCE.takeRemaining(p3), p4);
            }
            p3.position(v0_4);
        }
        return this.a.handleBuffer(p3, p4, p6);
    }

    public void handleDiscontinuity()
    {
        this.a.handleDiscontinuity();
        return;
    }

    public boolean hasPendingData()
    {
        return this.a.hasPendingData();
    }

    public boolean isEnded()
    {
        return this.a.isEnded();
    }

    public void pause()
    {
        this.a.pause();
        return;
    }

    public void play()
    {
        this.a.play();
        return;
    }

    public void playToEndOfStream()
    {
        this.a.playToEndOfStream();
        return;
    }

    public void release()
    {
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.k("release", v1_1);
        this.a.release();
        return;
    }

    public void reset()
    {
        this.a.reset();
        return;
    }

    public void setAudioAttributes(androidx.media3.common.AudioAttributes p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        this.a.setAudioAttributes(p2);
        return;
    }

    public void setAudioSessionId(int p1)
    {
        this.a.setAudioSessionId(p1);
        return;
    }

    public void setAuxEffectInfo(androidx.media3.common.AuxEffectInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        this.a.setAuxEffectInfo(p2);
        return;
    }

    public void setClock(androidx.media3.common.util.Clock p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "clock");
        this.a.setClock(p2);
        return;
    }

    public void setListener(androidx.media3.exoplayer.audio.AudioSink$Listener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        this.a.setListener(p2);
        return;
    }

    public void setOffloadDelayPadding(int p1, int p2)
    {
        this.a.setOffloadDelayPadding(p1, p2);
        return;
    }

    public void setOffloadMode(int p1)
    {
        this.a.setOffloadMode(p1);
        return;
    }

    public void setOutputStreamOffsetUs(long p1)
    {
        this.a.setOutputStreamOffsetUs(p1);
        return;
    }

    public void setPlaybackParameters(androidx.media3.common.PlaybackParameters p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        this.a.setPlaybackParameters(p2);
        return;
    }

    public void setPlayerId(androidx.media3.exoplayer.analytics.PlayerId p1)
    {
        this.a.setPlayerId(p1);
        return;
    }

    public void setPreferredDevice(android.media.AudioDeviceInfo p1)
    {
        this.a.setPreferredDevice(p1);
        return;
    }

    public void setSkipSilenceEnabled(boolean p1)
    {
        this.a.setSkipSilenceEnabled(p1);
        return;
    }

    public void setVolume(float p1)
    {
        this.a.setVolume(p1);
        return;
    }

    public boolean supportsFormat(androidx.media3.common.Format p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "p0");
        return this.a.supportsFormat(p2);
    }
}
