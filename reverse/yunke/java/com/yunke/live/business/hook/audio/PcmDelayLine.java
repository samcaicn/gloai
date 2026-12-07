package com.yunke.live.business.hook.audio;
public final class PcmDelayLine {
    public static final com.yunke.live.business.hook.audio.PcmDelayLine$Companion Companion = None;
    private static final int EXTRA_CAPACITY_BYTES = 65536;
    private static final int MAX_DELAY_MS = 1000;
    private static final int RAMP_STEP_MS = 20;
    private long absRead;
    private long absWrite;
    private int bytesPerFrame;
    private long bytesPerMs;
    private long currentDelayBytes;
    private final Object lock;
    private byte[] ring;
    private int ringCapacity;
    private volatile int targetDelayMs;

    static PcmDelayLine()
    {
        com.yunke.live.business.hook.audio.PcmDelayLine.Companion = new com.yunke.live.business.hook.audio.PcmDelayLine$Companion(0);
        return;
    }

    public PcmDelayLine()
    {
        this(0, 1, 0);
        return;
    }

    public PcmDelayLine(int p3)
    {
        this.targetDelayMs = kotlin.ranges.a.l(p3, 0, 1000);
        this.lock = new Object();
        return;
    }

    public synthetic PcmDelayLine(int p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    private final void copyFromRing(byte[] p3, long p4, byte[] p6, int p7)
    {
        int v2_1 = this.ringCapacity;
        int v4_2 = ((int) (p4 % ((long) v2_1)));
        int v5 = 0;
        while (v5 < p7) {
            int v0_1 = Math.min((p7 - v5), (v2_1 - v4_2));
            System.arraycopy(p3, v4_2, p6, v5, v0_1);
            v4_2 = ((v4_2 + v0_1) % v2_1);
            v5 += v0_1;
        }
        return;
    }

    private final void copyIntoRing(byte[] p6, byte[] p7, int p8)
    {
        int v0 = this.ringCapacity;
        int v5_2 = ((int) (this.absWrite % ((long) v0)));
        int v1_1 = 0;
        while (v1_1 < p8) {
            int v2_0 = Math.min((p8 - v1_1), (v0 - v5_2));
            System.arraycopy(p7, v1_1, p6, v5_2, v2_0);
            v5_2 = ((v5_2 + v2_0) % v0);
            v1_1 += v2_0;
        }
        return;
    }

    private final long delayBytesLocked(int p6)
    {
        if (p6 > 0) {
            long v2_3 = this.bytesPerMs;
            if ((v2_3 > 0) && (this.bytesPerFrame > 0)) {
                long v5_2 = ((long) this.bytesPerFrame);
                return (((v2_3 * ((long) kotlin.ranges.a.h(p6, 1000))) / v5_2) * v5_2);
            }
        }
        return 0;
    }

    private final void rampLocked()
    {
        long v0_1 = this.delayBytesLocked(this.targetDelayMs);
        if (this.currentDelayBytes != v0_1) {
            long v2_0 = kotlin.ranges.a.e((this.bytesPerMs * ((long) 20)), ((long) this.bytesPerFrame));
            long v4_2 = this.currentDelayBytes;
            long v6 = (v4_2 + v2_0);
            if (v6 > v0_1) {
                long v4_3 = (v4_2 - v2_0);
                if (v4_3 >= v0_1) {
                    v0_1 = v4_3;
                }
            } else {
                v0_1 = v6;
            }
            this.currentDelayBytes = v0_1;
            return;
        } else {
            return;
        }
    }

    public final int getDelayMs()
    {
        return this.targetDelayMs;
    }

    public final void onFormatChanged(int p8, int p9)
    {
        if (p8 <= 0) {
            p8 = 48000;
        }
        if (p9 <= 0) {
            p9 = 2;
        }
        int v9_1 = (p9 * 2);
        if ((p8 > 0) && (v9_1 > 0)) {
            long v3 = ((long) v9_1);
            try {
                long v1_1 = ((((long) p8) * v3) / 1000);
            } catch (kotlin.l v7_1) {
                throw v7_1;
            }
            if ((v1_1 != this.bytesPerMs) || (this.ring == null)) {
                this.bytesPerMs = v1_1;
                this.bytesPerFrame = v9_1;
                long v8_7 = ((int) ((((v1_1 * ((long) 1000)) + ((long) 65536)) / v3) * v3));
                this.ringCapacity = v8_7;
                long v8_8 = new byte[v8_7];
                this.ring = v8_8;
                this.absWrite = 0;
                this.absRead = 0;
                this.currentDelayBytes = this.delayBytesLocked(this.targetDelayMs);
                return;
            } else {
                return;
            }
        } else {
            return;
        }
    }

    public final byte[] process(byte[] p16)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "data");
        if (p16.length != 0) {
            long v4_0 = 0;
            if (this.bytesPerMs > 0) {
                int v2_0 = this.bytesPerFrame;
                if (v2_0 > 0) {
                    long v7_0 = this.ring;
                    if (v7_0 != 0) {
                        int v3_1 = (p16.length - (p16.length % v2_0));
                        if (v3_1 > 0) {
                            byte[] v10 = new byte[p16.length];
                            this.rampLocked();
                            this.copyIntoRing(v7_0, p16, v3_1);
                            int v11_0 = ((long) v3_1);
                            long v8_1 = (this.absWrite + v11_0);
                            this.absWrite = v8_1;
                            long v13_1 = this.absRead;
                            long v8_3 = ((v8_1 - this.currentDelayBytes) - v13_1);
                            if (v8_3 <= v11_0) {
                                v11_0 = v8_3;
                            } else {
                                this.absRead = ((v8_3 - v11_0) + v13_1);
                            }
                            if (v11_0 >= 0) {
                                v4_0 = v11_0;
                            } else {
                            }
                            int v11_1 = ((int) (v4_0 - (v4_0 % ((long) this.bytesPerFrame))));
                            if (v11_1 > 0) {
                                this.copyFromRing(v7_0, this.absRead, v10, v11_1);
                                this.absRead = (this.absRead + ((long) v11_1));
                            }
                            if (v3_1 < p16.length) {
                                System.arraycopy(p16, v3_1, v10, v3_1, (p16.length - v3_1));
                            }
                            return v10;
                        } else {
                            return p16;
                        }
                    } else {
                        return p16;
                    }
                } else {
                }
            }
            return p16;
        } else {
            return p16;
        }
    }

    public final void reset()
    {
        long v2_0 = this.ring;
        if (v2_0 != 0) {
            kotlin.collections.h.n(v2_0, 0, 0, 0, 6, 0);
        }
        this.absWrite = 0;
        this.absRead = 0;
        this.currentDelayBytes = this.delayBytesLocked(this.targetDelayMs);
        return;
    }

    public final void setDelayMs(int p4)
    {
        int v4_1 = kotlin.ranges.a.l(p4, 0, 1000);
        this.targetDelayMs = v4_1;
        if (this.ring == null) {
            this.currentDelayBytes = this.delayBytesLocked(v4_1);
        }
        return;
    }
}
