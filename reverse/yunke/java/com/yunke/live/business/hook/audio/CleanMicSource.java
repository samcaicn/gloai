package com.yunke.live.business.hook.audio;
public final class CleanMicSource {
    private static final int BUFFER_MS = 2000;
    public static final com.yunke.live.business.hook.audio.CleanMicSource$Companion Companion = None;
    private static final String TAG = "CleanMicSource";
    private final int channels;
    private final int maxBufferBytes;
    private final java.util.concurrent.ConcurrentLinkedQueue queue;
    private android.media.AudioRecord record;
    private final java.util.concurrent.atomic.AtomicBoolean running;
    private final int sampleRate;
    private Thread thread;
    private final java.util.concurrent.atomic.AtomicLong totalDequeued;
    private final java.util.concurrent.atomic.AtomicLong totalQueued;

    static CleanMicSource()
    {
        com.yunke.live.business.hook.audio.CleanMicSource.Companion = new com.yunke.live.business.hook.audio.CleanMicSource$Companion(0);
        return;
    }

    public CleanMicSource()
    {
        this(0, 0, 3, 0);
        return;
    }

    public CleanMicSource(int p4, int p5)
    {
        this.sampleRate = p4;
        this.channels = p5;
        this.running = new java.util.concurrent.atomic.AtomicBoolean(0);
        this.queue = new java.util.concurrent.ConcurrentLinkedQueue();
        this.totalQueued = new java.util.concurrent.atomic.AtomicLong(0);
        this.totalDequeued = new java.util.concurrent.atomic.AtomicLong(0);
        this.maxBufferBytes = (((p4 * p5) * 4000) / 1000);
        return;
    }

    public synthetic CleanMicSource(int p1, int p2, int p3, kotlin.jvm.internal.DefaultConstructorMarker p4)
    {
        if ((p3 & 1) != 0) {
            p1 = 48000;
        }
        if ((p3 & 2) != 0) {
            p2 = 2;
        }
        this(p1, p2);
        return;
    }

    public static synthetic void a(com.yunke.live.business.hook.audio.CleanMicSource p0)
    {
        com.yunke.live.business.hook.audio.CleanMicSource.start$lambda$1(p0);
        return;
    }

    private static final void start$lambda$1(com.yunke.live.business.hook.audio.CleanMicSource p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "this$0");
        String v0_6 = (p8.channels * 2048);
        Object[] v1_2 = new short[v0_6];
        while (p8.running.get()) {
            int v2_0;
            int v2_13 = p8.record;
            if (v2_13 == 0) {
                v2_0 = -1;
            } else {
                v2_0 = v2_13.read(v1_2, 0, v0_6);
            }
            if (v2_0 <= 0) {
                if (v2_0 < 0) {
                    timber.log.Timber$b v8_2 = timber.log.Timber.a.v("CleanMicSource");
                    String v0_4 = new StringBuilder();
                    v0_4.append("AudioRecord read error: ");
                    v0_4.append(v2_0);
                    Object[] v1_1 = new Object[0];
                    v8_2.r(v0_4.toString(), v1_1);
                    break;
                }
            } else {
                long v4_0 = (v2_0 * 2);
                byte[] v5 = new byte[v4_0];
                java.nio.ByteBuffer.wrap(v5).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(v1_2, 0, v2_0);
                p8.queue.offer(v5);
                p8.totalQueued.addAndGet(((long) v4_0));
                while ((p8.totalQueued.get() - p8.totalDequeued.get()) > ((long) p8.maxBufferBytes)) {
                    int v2_10 = ((byte[]) p8.queue.poll());
                    if (v2_10 == 0) {
                        break;
                    }
                    p8.totalDequeued.addAndGet(((long) v2_10.length));
                }
            }
        }
        return;
    }

    public final long bufferedBytes()
    {
        return (this.totalQueued.get() - this.totalDequeued.get());
    }

    public final boolean isRunning()
    {
        return this.running.get();
    }

    public final byte[] readPcm(int p11)
    {
        java.nio.ShortBuffer v10_1 = this.record;
        if (v10_1 != null) {
            if (v10_1.getRecordingState() == 3) {
                byte[] v1_1 = new byte[p11];
                int v3 = (p11 / 2);
                short[] v4 = new short[v3];
                int v6 = 0;
                int v7 = 0;
                while ((v6 < p11) && (v7 < 3)) {
                    int v8_1 = v10_1.read(v4, (v6 / 2), ((p11 - v6) / 2));
                    if (v8_1 <= 0) {
                        v7++;
                    } else {
                        v6 += (v8_1 * 2);
                    }
                }
                if (v6 < p11) {
                    return 0;
                } else {
                    java.nio.ByteBuffer.wrap(v1_1).order(java.nio.ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(v4, 0, v3);
                    return v1_1;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public final boolean start()
    {
        if (this.running.compareAndSet(0, 1)) {
            String v4_0;
            Object[] v5_0 = 16;
            if (this.channels != 2) {
                v4_0 = 16;
            } else {
                v4_0 = 12;
            }
            timber.log.Timber$b v0_1 = android.media.AudioRecord.getMinBufferSize(this.sampleRate, v4_0, 2);
            if (v0_1 > null) {
                StringBuilder v6_1 = this.sampleRate;
                int v9_0 = this.channels;
                if (v9_0 == 2) {
                    v5_0 = 12;
                }
                String v4_2 = new android.media.AudioRecord(1, v6_1, v5_0, 2, Math.max(v0_1, ((v9_0 * v6_1) * 2)));
                v4_2.startRecording();
                this.record = v4_2;
                timber.log.Timber$b v0_3 = new Thread(new com.yunke.live.business.hook.audio.b(this));
                v0_3.start();
                this.thread = v0_3;
                timber.log.Timber$b v0_5 = timber.log.Timber.a.v("CleanMicSource");
                String v4_5 = this.sampleRate;
                Object[] v5_2 = this.channels;
                StringBuilder v6_3 = new StringBuilder();
                v6_3.append("started: ");
                v6_3.append(v4_5);
                v6_3.append("Hz ch=");
                v6_3.append(v5_2);
                v6_3.append(" (MIC)");
                Object[] v5_3 = new Object[0];
                v0_5.k(v6_3.toString(), v5_3);
                return 1;
            } else {
                timber.log.Timber$b v3_2 = timber.log.Timber.a.v("CleanMicSource");
                String v4_10 = new StringBuilder();
                v4_10.append("getMinBufferSize failed: ");
                v4_10.append(v0_1);
                String v4_11 = new Object[0];
                v3_2.r(v4_10.toString(), v4_11);
                this.running.set(0);
                return 0;
            }
        } else {
            return 1;
        }
    }

    public final void stop()
    {
        this.running.set(0);
        try {
            Object[] v0_5 = this.thread;
        } catch (InterruptedException) {
            this.thread = 0;
            long v2_3 = this.record;
        }
        if (v0_5 == null) {
        } else {
            v0_5.join(300);
        }
    }
}
