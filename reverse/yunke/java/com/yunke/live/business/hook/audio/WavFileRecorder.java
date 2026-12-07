package com.yunke.live.business.hook.audio;
public final class WavFileRecorder {
    private final int bitsPerSample;
    private final int channelCount;
    private final java.io.File file;
    private android.os.Handler handler;
    private java.io.RandomAccessFile randomAccessFile;
    private final int sampleRate;
    private volatile boolean started;
    private android.os.HandlerThread thread;
    private long totalAudioLen;

    public WavFileRecorder(java.io.File p2, int p3, int p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "file");
        this.file = p2;
        this.sampleRate = p3;
        this.channelCount = p4;
        this.bitsPerSample = p5;
        return;
    }

    public synthetic WavFileRecorder(java.io.File p1, int p2, int p3, int p4, int p5, kotlin.jvm.internal.DefaultConstructorMarker p6)
    {
        if ((p5 & 8) != 0) {
            p4 = 16;
        }
        this(p1, p2, p3, p4);
        return;
    }

    public static synthetic void a(com.yunke.live.business.hook.audio.WavFileRecorder p0)
    {
        com.yunke.live.business.hook.audio.WavFileRecorder.start$lambda$3(p0);
        return;
    }

    public static synthetic void b(com.yunke.live.business.hook.audio.WavFileRecorder p0, android.os.HandlerThread p1)
    {
        com.yunke.live.business.hook.audio.WavFileRecorder.stop$lambda$7(p0, p1);
        return;
    }

    private final byte[] buildWavHeader(long p12)
    {
        int v1_0 = this.channelCount;
        int v2_0 = this.bitsPerSample;
        int v0_3 = (((this.sampleRate * v1_0) * v2_0) / 8);
        int v1_3 = ((v1_0 * v2_0) / 8);
        int v4_1 = (((long) 36) + p12);
        byte[] v6_1 = new byte[44];
        v6_1[0] = 82;
        v6_1[1] = 73;
        v6_1[2] = 70;
        v6_1[3] = 70;
        this.writeIntLE(v6_1, 4, ((int) v4_1));
        v6_1[8] = 87;
        v6_1[9] = 65;
        v6_1[10] = 86;
        v6_1[11] = 69;
        v6_1[12] = 102;
        v6_1[13] = 109;
        v6_1[14] = 116;
        v6_1[15] = 32;
        this.writeIntLE(v6_1, 16, 16);
        v6_1[20] = 1;
        v6_1[21] = 0;
        v6_1[22] = ((byte) this.channelCount);
        v6_1[23] = 0;
        this.writeIntLE(v6_1, 24, this.sampleRate);
        this.writeIntLE(v6_1, 28, v0_3);
        v6_1[32] = ((byte) v1_3);
        v6_1[33] = 0;
        v6_1[34] = ((byte) this.bitsPerSample);
        v6_1[35] = 0;
        v6_1[36] = 100;
        v6_1[37] = 97;
        v6_1[38] = 116;
        v6_1[39] = 97;
        this.writeIntLE(v6_1, 40, ((int) p12));
        return v6_1;
    }

    public static synthetic void c(com.yunke.live.business.hook.audio.WavFileRecorder p0, byte[] p1)
    {
        com.yunke.live.business.hook.audio.WavFileRecorder.write$lambda$5(p0, p1);
        return;
    }

    private static final void start$lambda$3(com.yunke.live.business.hook.audio.WavFileRecorder p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        timber.log.Timber$b v2_0 = p6.file.getParentFile();
        if (v2_0 != null) {
            if (v2_0.exists()) {
                v2_0 = 0;
            } else {
            }
            if (v2_0 != null) {
                v2_0.mkdirs();
            }
        }
        if (p6.file.exists()) {
            p6.file.delete();
        }
        timber.log.Timber$b v2_7 = new java.io.RandomAccessFile(p6.file, "rw");
        v2_7.write(p6.buildWavHeader(0));
        p6.randomAccessFile = v2_7;
        p6.totalAudioLen = 0;
        timber.log.Timber$b v2_10 = timber.log.Timber.a.v("WavRecorder");
        String v6_3 = p6.file.getAbsolutePath();
        Object[] v3_3 = new StringBuilder();
        v3_3.append("开始录制: ");
        v3_3.append(v6_3);
        Object[] v3_4 = new Object[0];
        v2_10.k(v3_3.toString(), v3_4);
        return;
    }

    private static final void stop$lambda$7(com.yunke.live.business.hook.audio.WavFileRecorder p9, android.os.HandlerThread p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "this$0");
        try {
            timber.log.Timber$b v3_2 = p9.randomAccessFile;
        } catch (timber.log.Timber$b v3_3) {
            Object[] v1_1 = new Object[0];
            timber.log.Timber.a.v("WavRecorder").t(v3_3, "关闭 WAV 文件失败", v1_1);
            p9.randomAccessFile = 0;
            if (p10 == null) {
                return;
            } else {
                p10.quitSafely();
                return;
            }
        } catch (timber.log.Timber$b v0_2) {
            p9.randomAccessFile = 0;
            if (p10 != null) {
                p10.quitSafely();
            }
            throw v0_2;
        }
        if (v3_2 != null) {
            v3_2.seek(0);
            v3_2.write(p9.buildWavHeader(p9.totalAudioLen));
            v3_2.close();
            timber.log.Timber$b v3_1 = timber.log.Timber.a.v("WavRecorder");
            String v4_5 = p9.file.getAbsolutePath();
            Object[] v5_0 = p9.totalAudioLen;
            StringBuilder v7_1 = new StringBuilder();
            v7_1.append("结束录制: ");
            v7_1.append(v4_5);
            v7_1.append(", 数据长度=");
            v7_1.append(v5_0);
            Object[] v5_1 = new Object[0];
            v3_1.k(v7_1.toString(), v5_1);
        }
        p9.randomAccessFile = 0;
        if (p10 == null) {
            return;
        } else {
            p10.quitSafely();
            return;
        }
    }

    private static final void write$lambda$5(com.yunke.live.business.hook.audio.WavFileRecorder p4, byte[] p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "$copy");
        try {
            long v0_6 = p4.randomAccessFile;
        } catch (Exception v4_1) {
            long v0_4 = new Object[0];
            timber.log.Timber.a.v("WavRecorder").t(v4_1, "写入 PCM 数据失败", v0_4);
            return;
        }
        if (v0_6 != 0) {
            v0_6.write(p5);
            p4.totalAudioLen = (p4.totalAudioLen + ((long) p5.length));
        }
        return;
    }

    private final void writeIntLE(byte[] p2, int p3, int p4)
    {
        p2[p3] = ((byte) (p4 & 255));
        p2[(p3 + 1)] = ((byte) ((p4 >> 8) & 255));
        p2[(p3 + 2)] = ((byte) ((p4 >> 16) & 255));
        p2[(p3 + 3)] = ((byte) ((p4 >> 24) & 255));
        return;
    }

    public final void start()
    {
        if (!this.started) {
            this.started = 1;
            android.os.Handler v0_4 = new android.os.HandlerThread("wav-recorder-thread");
            v0_4.start();
            this.thread = v0_4;
            com.yunke.live.business.hook.audio.e v1_0 = this.thread;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_0);
            android.os.Handler v0_1 = new android.os.Handler(v1_0.getLooper());
            this.handler = v0_1;
            v0_1.post(new com.yunke.live.business.hook.audio.e(this));
            return;
        } else {
            return;
        }
    }

    public final void stop()
    {
        if (this.started) {
            this.started = 0;
            android.os.Handler v0_2 = this.handler;
            this.handler = 0;
            android.os.HandlerThread v2 = this.thread;
            this.thread = 0;
            if (v0_2 != null) {
                v0_2.post(new com.yunke.live.business.hook.audio.c(this, v2));
            }
        }
        return;
    }

    public final void write(byte[] p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "data");
        if ((this.started) && (p3 > null)) {
            byte[] v2_1 = java.util.Arrays.copyOf(p2, p3);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "copyOf(...)");
            android.os.Handler v3_2 = this.handler;
            if (v3_2 != null) {
                v3_2.post(new com.yunke.live.business.hook.audio.d(this, v2_1));
            }
        }
        return;
    }
}
