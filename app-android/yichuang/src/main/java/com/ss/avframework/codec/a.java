package com.ss.avframework.codec;

import android.media.MediaCodec;
import android.os.Handler;
import android.util.Log;
import com.ss.avframework.engine.AudioEncoder;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.f;
import com.ss.avframework.utils.g;
import com.ss.ttm.player.C;
import com.ttnet.org.chromium.net.NetError;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: AACHWAudioEncoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class a extends AudioEncoder {
    private static final String a = "a";
    private f b;
    private Handler c;

    /* renamed from: d, reason: collision with root package name */
    private Runnable f491d;

    /* renamed from: f, reason: collision with root package name */
    private MediaCodec f493f;

    /* renamed from: e, reason: collision with root package name */
    private final String f492e = "audio/mp4a-latm";

    /* renamed from: g, reason: collision with root package name */
    private final Queue<Object> f494g = new LinkedList();
    private final MediaCodec.BufferInfo i = new MediaCodec.BufferInfo();
    private final int j = 50;
    private final int k = NetError.ERR_CONNECTION_RESET;
    private final int l = NetError.ERR_CONNECTION_REFUSED;
    private final int m = NetError.ERR_CONNECTION_ABORTED;
    private final int n = NetError.ERR_CONNECTION_FAILED;
    private final int o = NetError.ERR_NAME_NOT_RESOLVED;

    public static String b() {
        return "audio_type=audio/mp4a-latm";
    }

    a() {
        f a2 = g.a("AACHardwareEncodeThread");
        this.b = a2;
        a2.start();
        this.c = this.b.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[LOOP:0: B:6:0x000f->B:13:0x0042, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004d A[EDGE_INSN: B:14:0x004d->B:15:0x004d BREAK  A[LOOP:0: B:6:0x000f->B:13:0x0042], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(boolean r13) {
        /*
            r12 = this;
            android.media.MediaCodec r0 = r12.f493f
            if (r0 != 0) goto L5
            return
        L5:
            android.media.MediaCodec$BufferInfo r1 = r12.i
            r2 = 0
            int r0 = r0.dequeueOutputBuffer(r1, r2)
            r1 = 0
            r4 = 0
        Lf:
            if (r13 == 0) goto L16
            r5 = 20
            if (r4 >= r5) goto L4d
            goto L18
        L16:
            if (r0 < 0) goto L4d
        L18:
            if (r0 < 0) goto L39
            android.media.MediaCodec r5 = r12.f493f
            java.nio.ByteBuffer r5 = r5.getOutputBuffer(r0)
            java.nio.ByteBuffer r7 = r5.slice()
            android.media.MediaCodec$BufferInfo r5 = r12.i
            int r8 = r5.size
            android.media.MediaCodec$BufferInfo r5 = r12.i
            int r9 = r5.flags
            android.media.MediaCodec$BufferInfo r5 = r12.i
            long r10 = r5.presentationTimeUs
            r6 = r12
            r6.nativeEncoded(r7, r8, r9, r10)
            android.media.MediaCodec r5 = r12.f493f
            r5.releaseOutputBuffer(r0, r1)
        L39:
            android.media.MediaCodec$BufferInfo r5 = r12.i
            int r5 = r5.flags
            r5 = r5 & 4
            if (r5 == 0) goto L42
            goto L4d
        L42:
            android.media.MediaCodec r0 = r12.f493f
            android.media.MediaCodec$BufferInfo r5 = r12.i
            int r0 = r0.dequeueOutputBuffer(r5, r2)
            int r4 = r4 + 1
            goto Lf
        L4d:
            if (r0 >= 0) goto L80
            r13 = -1
            if (r0 == r13) goto L80
            r13 = -2
            if (r0 == r13) goto L80
            r1 = 6
            java.lang.String r2 = com.ss.avframework.codec.a.a
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r3 = "dequeueOutputBuffer failed: outputIndex "
            r13.append(r3)
            r13.append(r0)
            java.lang.String r3 = r13.toString()
            r4 = 0
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            r13.<init>()
            java.lang.String r5 = "AACHWAudioEncoder.tryFetchEncodedFrame"
            r13.append(r5)
            r13.append(r0)
            java.lang.String r5 = r13.toString()
            r6 = 10000(0x2710, float:1.4013E-41)
            com.ss.avframework.utils.AVLog.a(r1, r2, r3, r4, r5, r6)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.codec.a.a(boolean):void");
    }

    @Override // com.ss.avframework.engine.AudioEncoder, com.ss.avframework.engine.NativeObject, com.ss.avframework.a.a
    public void a() {
        Thread thread;
        Handler handler = this.c;
        if (handler == null) {
            return;
        }
        handler.removeCallbacks(this.f491d);
        final Object obj = new Object();
        final boolean[] zArr = {true};
        this.c.post(new Runnable() { // from class: com.ss.avframework.codec.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.c();
                synchronized (obj) {
                    zArr[0] = false;
                    obj.notifyAll();
                }
            }
        });
        synchronized (obj) {
            try {
                obj.wait(1000L);
                if (zArr[0] && (thread = this.c.getLooper().getThread()) != null) {
                    AVLog.b(6, a, "Thread \"" + thread.getName() + "\" id: " + thread.getId() + ", status: " + thread.getState() + ", stack: " + Arrays.toString(thread.getStackTrace()), null);
                }
            } catch (InterruptedException unused) {
            }
        }
        g.a(this.b);
        this.b = null;
        this.c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        MediaCodec mediaCodec = this.f493f;
        if (mediaCodec == null) {
            return;
        }
        try {
            int dequeueInputBuffer = mediaCodec.dequeueInputBuffer(C.MICROS_PER_SECOND);
            if (dequeueInputBuffer >= 0) {
                ByteBuffer byteBuffer = this.f493f.getInputBuffers()[dequeueInputBuffer];
                if (byteBuffer != null) {
                    byteBuffer.position(0);
                    byteBuffer.limit(0);
                }
                this.f493f.queueInputBuffer(dequeueInputBuffer, 0, 0, 0L, 4);
            } else {
                AVLog.h(a, "Failed to get an available input buffer in 1 second.");
            }
            a(true);
        } catch (Exception e2) {
            AVLog.h(a, "signalEndOfInputStream failed\n" + e2.getMessage());
        }
        try {
            MediaCodec mediaCodec2 = this.f493f;
            if (mediaCodec2 != null) {
                mediaCodec2.stop();
            }
        } catch (Exception e3) {
            AVLog.b(6, a, "Encoder stop failed. message: " + e3.getMessage() + ", cause: " + e3.getCause() + ", stack: " + Log.getStackTraceString(e3), null);
        }
        try {
            MediaCodec mediaCodec3 = this.f493f;
            this.f493f = null;
            if (mediaCodec3 != null) {
                mediaCodec3.release();
            }
        } catch (Exception e4) {
            AVLog.b(6, a, "Encoder release failed. message: " + e4.getMessage() + ", cause: " + e4.getCause() + ", stack: " + Log.getStackTraceString(e4), null);
        }
    }

    @Override // com.ss.avframework.engine.NativeObject
    public void a_(long j) {
        if (j == 0) {
            a();
        }
        super.a_(j);
    }
}
