package com.yunke.live.business.hook.audio;
public final class AudioPcmStore {
    public static final com.yunke.live.business.hook.audio.AudioPcmStore$Companion Companion = None;
    public static final int DEFAULT_CAPACITY = 10;
    private int capacity;
    private int channelCount;
    private int channelOriginalSampleRate;
    private java.util.concurrent.LinkedBlockingDeque channelPcmQueue;
    private boolean isGT7pro;
    private byte[] pcmReadBuffer;

    static AudioPcmStore()
    {
        com.yunke.live.business.hook.audio.AudioPcmStore.Companion = new com.yunke.live.business.hook.audio.AudioPcmStore$Companion(0);
        return;
    }

    public AudioPcmStore()
    {
        this.channelOriginalSampleRate = 48000;
        this.channelCount = 2;
        this.capacity = 10;
        this.isGT7pro = com.yunke.base.utils.o.a.d();
        return;
    }

    public final void clearAllPcm()
    {
        this.pcmReadBuffer = 0;
        java.util.concurrent.LinkedBlockingDeque v2_1 = this.channelPcmQueue;
        if (v2_1 != null) {
            byte[] v0_2 = ((byte[]) v2_1.poll());
            while (v0_2 != null) {
                com.yunke.live.business.hook.audio.PcmByteArrayPool.INSTANCE.recycle(v0_2);
                v0_2 = ((byte[]) v2_1.poll());
            }
        }
        return;
    }

    public final int getChannelCount()
    {
        return this.channelCount;
    }

    public final byte[] getPcm(int p8)
    {
        byte[] v0_0 = this.channelPcmQueue;
        byte[] v1 = 0;
        if ((v0_0 != null) && (!v0_0.isEmpty())) {
            byte[] v0_1 = this.pcmReadBuffer;
            if ((v0_1 == null) || (v0_1.length != p8)) {
                v0_1 = new byte[p8];
                this.pcmReadBuffer = v0_1;
            }
            int v3 = 0;
            while (v3 < p8) {
                java.util.concurrent.LinkedBlockingDeque v4_1;
                java.util.concurrent.LinkedBlockingDeque v4_0 = this.channelPcmQueue;
                if (v4_0 == null) {
                    v4_1 = 0;
                } else {
                    v4_1 = ((byte[]) v4_0.poll());
                }
                if (v4_1 != null) {
                    if ((v4_1.length + v3) > p8) {
                        byte[] v5_4 = ((v4_1.length + v3) - p8);
                        System.arraycopy(v4_1, 0, v0_1, v3, (v4_1.length - v5_4));
                        byte[] v5_6 = kotlin.collections.h.h(v4_1, (v4_1.length - v5_4), v4_1.length);
                        com.yunke.live.business.hook.audio.PcmByteArrayPool.INSTANCE.recycle(v4_1);
                        java.util.concurrent.LinkedBlockingDeque v4_3 = this.channelPcmQueue;
                        if (v4_3 != null) {
                            v4_3.addFirst(v5_6);
                        }
                        v3 = p8;
                    } else {
                        System.arraycopy(v4_1, 0, v0_1, v3, v4_1.length);
                        v3 += v4_1.length;
                        com.yunke.live.business.hook.audio.PcmByteArrayPool.INSTANCE.recycle(v4_1);
                    }
                } else {
                    break;
                }
            }
            if (v3 == p8) {
                v1 = v0_1;
            }
        }
        return v1;
    }

    public final int getPcmQueueSize()
    {
        int v0_1 = this.channelPcmQueue;
        if (v0_1 == 0) {
            return 0;
        } else {
            return v0_1.size();
        }
    }

    public final int getSourceSampleRate()
    {
        return this.channelOriginalSampleRate;
    }

    public final void init(int p1, int p2, int p3)
    {
        this.channelOriginalSampleRate = p1;
        this.channelCount = p2;
        if ((this.channelPcmQueue == null) || (this.capacity != p3)) {
            this.channelPcmQueue = new java.util.concurrent.LinkedBlockingDeque(p3);
        }
        this.capacity = p3;
        return;
    }

    public final void putPcm(byte[] p9, int p10, int p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "pcmData");
        if ((this.channelPcmQueue != null) && (p9.length != 0)) {
            if ((this.channelOriginalSampleRate != p10) || (this.channelCount != p11)) {
                p9 = hardwarebuffer.HardwareBufferJni.getInstance().resamplePcmDataSmart(p9, this.channelOriginalSampleRate, p10, this.channelCount, p11, this.isGT7pro);
            }
            do {
                byte[] v10_1 = this.channelPcmQueue;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v10_1);
                if (v10_1.size() < this.capacity) {
                    java.util.concurrent.LinkedBlockingDeque v8_1 = this.channelPcmQueue;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v8_1);
                    v8_1.put(p9);
                    return;
                } else {
                    byte[] v10_3 = this.channelPcmQueue;
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v10_3);
                    byte[] v10_5 = ((byte[]) v10_3.poll());
                }
            } while(v10_5 == null);
            com.yunke.live.business.hook.audio.PcmByteArrayPool.INSTANCE.recycle(v10_5);
        } else {
            return;
        }
    }

    public final void setSampleRate(int p1, int p2)
    {
        this.channelOriginalSampleRate = p1;
        this.channelCount = p2;
        return;
    }
}
