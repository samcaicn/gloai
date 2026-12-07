package com.yunke.live.business.director.lanso.player.video;
public final class SpeakerDelayAudioProcessor extends androidx.media3.common.audio.BaseAudioProcessor {
    public static final com.yunke.live.business.director.lanso.player.video.SpeakerDelayAudioProcessor$Companion Companion;
    public volatile int a;
    public final Object b;
    public byte[] c;
    public int d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public int j;
    public byte[] k;

    static SpeakerDelayAudioProcessor()
    {
        com.yunke.live.business.director.lanso.player.video.SpeakerDelayAudioProcessor.Companion = new com.yunke.live.business.director.lanso.player.video.SpeakerDelayAudioProcessor$Companion(0);
        return;
    }

    public SpeakerDelayAudioProcessor()
    {
        this(0, 1, 0);
        return;
    }

    public SpeakerDelayAudioProcessor(int p3)
    {
        this.a = kotlin.ranges.a.l(p3, 0, 1000);
        this.b = new Object();
        byte[] v3_4 = new byte[0];
        this.k = v3_4;
        return;
    }

    public synthetic SpeakerDelayAudioProcessor(int p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 100;
        }
        this(p1);
        return;
    }

    public final void a(byte[] p3, long p4, java.nio.ByteBuffer p6, int p7)
    {
        int v2_1 = this.d;
        int v4_2 = ((int) (p4 % ((long) v2_1)));
        int v5 = 0;
        while (v5 < p7) {
            int v0_1 = Math.min((p7 - v5), (v2_1 - v4_2));
            p6.put(p3, v4_2, v0_1);
            v4_2 = ((v4_2 + v0_1) % v2_1);
            v5 += v0_1;
        }
        return;
    }

    public final void b(byte[] p6, byte[] p7, int p8)
    {
        int v0 = this.d;
        int v5_2 = ((int) (this.e % ((long) v0)));
        int v1_1 = 0;
        while (v1_1 < p8) {
            int v2_0 = Math.min((p8 - v1_1), (v0 - v5_2));
            System.arraycopy(p7, v1_1, p6, v5_2, v2_0);
            v5_2 = ((v5_2 + v2_0) % v0);
            v1_1 += v2_0;
        }
        return;
    }

    public final long c(int p5)
    {
        if (p5 > 0) {
            long v0_0 = this.i;
            if ((v0_0 > 0) && (this.h > 0)) {
                long v4_2 = ((long) this.h);
                return (((((long) v0_0) * ((long) kotlin.ranges.a.h(p5, 1000))) / v4_2) * v4_2);
            }
        }
        return 0;
    }

    public final void d(int p2)
    {
        if (this.k.length < p2) {
            byte[] v2_1 = new byte[p2];
            this.k = v2_1;
        }
        return;
    }

    public final int e()
    {
        return this.a;
    }

    public final void f()
    {
        long v0_1 = this.c(this.a);
        if (this.g != v0_1) {
            long v2_1 = kotlin.ranges.a.e((((long) this.i) * ((long) 20)), ((long) this.h));
            long v4_2 = this.g;
            long v6 = (v4_2 + v2_1);
            if (v6 > v0_1) {
                long v4_3 = (v4_2 - v2_1);
                if (v4_3 >= v0_1) {
                    v0_1 = v4_3;
                }
            } else {
                v0_1 = v6;
            }
            this.g = v0_1;
            return;
        } else {
            return;
        }
    }

    public final void g(int p4)
    {
        int v4_1 = kotlin.ranges.a.l(p4, 0, 1000);
        this.a = v4_1;
        if (this.c == null) {
            this.g = this.c(v4_1);
        }
        return;
    }

    public long getDurationAfterProcessorApplied(long p1)
    {
        return p1;
    }

    public androidx.media3.common.audio.AudioProcessor$AudioFormat onConfigure(androidx.media3.common.audio.AudioProcessor$AudioFormat p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "inputAudioFormat");
        if (p8.encoding != 2) {
            kotlin.l v7_3 = new androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
            v7_3(p8);
            throw v7_3;
        } else {
            Object v0_2 = (p8.channelCount * 2);
            if (v0_2 > null) {
                long v1_0 = p8.sampleRate;
                if (v1_0 > 0) {
                    this.h = v0_2;
                    this.j = v1_0;
                    long v3 = ((long) v0_2);
                    long v1_4 = ((int) ((((long) v1_0) * v3) / 1000));
                    if (v1_4 > 0) {
                        v0_2 = v1_4;
                    }
                    this.i = v0_2;
                    long v1_12 = ((int) ((((((long) this.i) * ((long) 1000)) + ((long) 65536)) / v3) * v3));
                    if (this.c == null) {
                        byte[] v2_2 = new byte[v1_12];
                        this.c = v2_2;
                        this.d = v1_12;
                    } else {
                        if (this.d != v1_12) {
                        }
                    }
                    this.e = 0;
                    this.f = 0;
                    this.g = this.c(this.a);
                    return p8;
                }
            }
            kotlin.l v7_1 = new androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
            v7_1(p8);
            throw v7_1;
        }
    }

    public void onFlush()
    {
        long v2_0 = this.c;
        if (v2_0 != 0) {
            kotlin.collections.h.n(v2_0, 0, 0, 0, 6, 0);
        }
        this.e = 0;
        this.f = 0;
        this.g = this.c(this.a);
        return;
    }

    public void onQueueEndOfStream()
    {
        try {
            long v3_0 = this.c;
        } catch (String v0_2) {
            throw v0_2;
        }
        if (v3_0 != 0) {
            long v4_3 = kotlin.ranges.a.e((this.e - this.f), 0);
            if (v4_3 > 0) {
                if (v4_3 <= 1073741823) {
                    int v7 = ((int) v4_3);
                    java.nio.ByteBuffer v6_1 = this.replaceOutputBuffer(v7);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "replaceOutputBuffer(...)");
                    this.a(v3_0, this.f, v6_1, v7);
                    this.f = Throwable v2.e;
                    v6_1.flip();
                    return;
                } else {
                }
            }
            return;
        } else {
            return;
        }
    }

    public void onReset()
    {
        long v2_0 = this.c;
        if (v2_0 != 0) {
            kotlin.collections.h.n(v2_0, 0, 0, 0, 6, 0);
        }
        this.e = 0;
        this.f = 0;
        this.g = this.c(this.a);
        return;
    }

    public void queueInput(java.nio.ByteBuffer p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "inputBuffer");
        if (p10.hasRemaining()) {
            long v0_7 = p10.remaining();
            int v1_12 = this.h;
            if ((v1_12 > 0) && (this.d > 0)) {
                long v0_2 = ((v0_7 / v1_12) * v1_12);
                if (v0_2 > 0) {
                    int v1_0 = new byte[v0_2];
                    p10.get(v1_0);
                    try {
                        long v3_0 = this.c;
                    } catch (long v0_9) {
                        throw v0_9;
                    }
                    if (v3_0 != 0) {
                        this.f();
                        this.b(v3_0, v1_0, v0_2);
                        long v4_0 = ((long) v0_2);
                        int v1_2 = (this.e + v4_0);
                        this.e = v1_2;
                        java.nio.ByteBuffer v6_1 = this.f;
                        int v1_4 = ((v1_2 - this.g) - v6_1);
                        if (v1_4 <= v4_0) {
                            v4_0 = v1_4;
                        } else {
                            this.f = ((v1_4 - v4_0) + v6_1);
                        }
                        if (v4_0 < 0) {
                            v4_0 = 0;
                        }
                        int v7 = ((int) (v4_0 - (v4_0 % ((long) this.h))));
                        int v1_11 = (v0_2 - v7);
                        java.nio.ByteBuffer v6_3 = this.replaceOutputBuffer(v0_2);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "replaceOutputBuffer(...)");
                        if (v1_11 > 0) {
                            this.d(v1_11);
                            v6_3.put(this.k, 0, v1_11);
                        }
                        if (v7 > 0) {
                            this.a(v3_0, this.f, v6_3, v7);
                            this.f = (this.f + ((long) v7));
                        }
                        v6_3.flip();
                        return;
                    } else {
                        java.nio.ByteBuffer v9_2 = this.replaceOutputBuffer(v0_2);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "replaceOutputBuffer(...)");
                        v9_2.put(v1_0);
                        v9_2.flip();
                        return;
                    }
                }
            } else {
                java.nio.ByteBuffer v9_3 = this.replaceOutputBuffer(v0_7);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "replaceOutputBuffer(...)");
                v9_3.put(p10);
                v9_3.flip();
                return;
            }
        }
        return;
    }
}
