package com.tencent.liteav.videoproducer.encoder;

import android.annotation.SuppressLint;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tencent.liteav.base.storage.PersistStorage;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videoconsumer.decoder.SpsInfo;
import com.tencent.liteav.videoproducer.encoder.bf;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

@RequiresApi(api = 18)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class x {
    public String a;
    public final Bundle b;
    public CustomHandler c;
    public MediaCodec d;
    public bf.a e;
    public VideoEncodeParams f;
    public ServerVideoProducerConfig i;

    @NonNull
    private final IVideoReporter o;
    private final VideoProducerDef.StreamType p;
    private byte[] q = null;
    private boolean r = true;
    public long g = 0;
    public com.tencent.liteav.base.util.s h = null;
    private long s = 0;
    private long t = 0;
    private long u = 0;
    private int v = -1;
    private final Deque<Long> w = new LinkedList();
    private long x = 0;
    private long y = 0;
    private long z = 0;
    private long A = Long.MIN_VALUE;
    private boolean B = false;
    private double C = 0.0d;
    private long D = 0;
    private long E = 0;
    private long F = 0;
    private long G = 0;
    private long H = 0;
    public boolean j = true;
    public final Deque<Long> k = new LinkedList();
    public int l = 0;
    private final AtomicLong I = new AtomicLong(0);
    private final List<Long> J = new ArrayList();
    private final AtomicLong K = new AtomicLong(0);
    public final Runnable m = y.a(this);
    public final Runnable n = aa.a(this);

    public x(Bundle bundle, @NonNull IVideoReporter iVideoReporter, VideoProducerDef.StreamType streamType) {
        this.o = iVideoReporter;
        this.b = bundle;
        this.p = streamType;
        this.a = "SurfaceInputVideoEncoder_" + streamType + "_" + hashCode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NewApi"})
    public void g() {
        ByteBuffer byteBuffer;
        int i;
        if (this.d == null) {
            return;
        }
        while (true) {
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            try {
                int dequeueOutputBuffer = this.d.dequeueOutputBuffer(bufferInfo, TimeUnit.MILLISECONDS.toMicros(4L));
                if (dequeueOutputBuffer == -1) {
                    break;
                }
                if (dequeueOutputBuffer == -3) {
                    LiteavLog.i(this.a, "encoder output buffers changed");
                } else {
                    boolean z = true;
                    if (dequeueOutputBuffer == -2) {
                        try {
                            MediaFormat outputFormat = this.d.getOutputFormat();
                            bf.a aVar = this.e;
                            if (aVar != null) {
                                aVar.onOutputFormatChanged(outputFormat);
                            }
                            LiteavLog.i(this.a, "encoder output format changed: %s", outputFormat);
                        } catch (Throwable th) {
                            a(th.getMessage());
                            LiteavLog.e(this.a, "getOutputFormat failed.", th);
                        }
                    } else {
                        if (dequeueOutputBuffer < 0) {
                            a("dequeueOutputBuffer return ".concat(String.valueOf(dequeueOutputBuffer)));
                            break;
                        }
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        this.J.add(Long.valueOf(elapsedRealtime - this.I.getAndSet(elapsedRealtime)));
                        try {
                            if (LiteavSystemInfo.getSystemOSVersionInt() >= 21) {
                                byteBuffer = this.d.getOutputBuffer(dequeueOutputBuffer);
                            } else {
                                byteBuffer = this.d.getOutputBuffers()[dequeueOutputBuffer];
                            }
                            if (byteBuffer != null && ((i = bufferInfo.size) != 0 || (bufferInfo.flags & 4) != 0)) {
                                byte[] bArr = new byte[i];
                                byteBuffer.position(bufferInfo.offset);
                                byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
                                byteBuffer.get(bArr);
                                byte[] a = a(bArr);
                                VideoEncodeParams videoEncodeParams = this.f;
                                if (videoEncodeParams != null && !videoEncodeParams.annexb) {
                                    a = b(a);
                                }
                                int i2 = bufferInfo.flags;
                                boolean z2 = (i2 & 2) > 0;
                                boolean z3 = (i2 & 1) > 0;
                                if (z2 && z3) {
                                    VideoEncodeParams videoEncodeParams2 = this.f;
                                    boolean z4 = videoEncodeParams2 == null || videoEncodeParams2.codecType == CodecType.H264;
                                    if (videoEncodeParams2 != null && !videoEncodeParams2.annexb) {
                                        z = false;
                                    }
                                    this.q = SpsInfo.nativeGetSpsPps(a, z4, z);
                                    a(a, bufferInfo);
                                } else if (z2) {
                                    this.q = (byte[]) a.clone();
                                } else {
                                    if (this.r && z3) {
                                        byte[] bArr2 = this.q;
                                        if (bArr2 != null) {
                                            byte[] bArr3 = new byte[bArr2.length + a.length];
                                            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                                            System.arraycopy(a, 0, bArr3, this.q.length, a.length);
                                            a = bArr3;
                                        } else {
                                            a("mSpsPps is null.");
                                        }
                                    }
                                    a(a, bufferInfo);
                                }
                            } else {
                                a("size is zero, but it isn't end of stream");
                            }
                            try {
                                this.d.releaseOutputBuffer(dequeueOutputBuffer, false);
                            } catch (Throwable th2) {
                                a(th2.getMessage());
                                LiteavLog.e(this.a, "releaseOutputBuffer failed.", th2);
                            }
                        } catch (Throwable th3) {
                            a(th3.getMessage());
                            LiteavLog.e(this.a, "getOutputBuffer failed.", th3);
                        }
                    }
                }
            } catch (Throwable th4) {
                a(th4.getMessage());
                LiteavLog.e(this.a, "dequeueOutputBuffer failed.", th4);
            }
        }
        synchronized (this.w) {
            if (this.w.size() != 0) {
                int i3 = this.f.fps;
                int i4 = i3 != 0 ? 500 / i3 : 10;
                if (LiteavSystemInfo.getSystemOSVersionInt() >= 29) {
                    if (!this.c.hasCallbacks(this.n)) {
                        this.c.postDelayed(this.n, i4);
                    }
                } else {
                    this.c.postDelayed(this.n, i4);
                }
            }
        }
    }

    private void h() {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime <= this.D + TimeUnit.SECONDS.toMillis(2L)) {
            this.E++;
            return;
        }
        this.C = (this.E * 1000.0d) / (elapsedRealtime - this.D);
        this.E = 1L;
        this.D = elapsedRealtime;
        long j = -1;
        Iterator<Long> it = this.J.iterator();
        while (it.hasNext()) {
            long longValue = it.next().longValue();
            if (j < longValue) {
                j = longValue;
            }
        }
        this.K.set(j);
        this.J.clear();
    }

    private long i() {
        long longValue;
        synchronized (this.w) {
            Long pollFirst = this.w.pollFirst();
            longValue = pollFirst == null ? 0L : pollFirst.longValue();
        }
        return longValue;
    }

    private void j() {
        if (this.k.isEmpty()) {
            return;
        }
        int i = this.f.fps;
        if (i - ((int) this.C) <= Math.max(i / 2, 5) && SystemClock.elapsedRealtime() > this.k.peekFirst().longValue()) {
            this.k.removeFirst();
            if (this.l - this.F > Math.max(this.f.bitrate / 2, 100)) {
                this.b.putBoolean("need_restart_when_down_bitrate", true);
                this.m.run();
                this.k.clear();
            }
        }
    }

    public final void a() {
        LiteavLog.d(this.a, "initialize");
        HandlerThread handlerThread = new HandlerThread("hw-video-encoder");
        handlerThread.start();
        this.c = new CustomHandler(handlerThread.getLooper());
    }

    public final void b() {
        this.c.post(af.a(this));
    }

    public final void c() {
        LiteavLog.d(this.a, "stop");
        this.c.post(ah.a(this));
    }

    public final void d() {
        LiteavLog.d(this.a, "uninitialize");
        this.c.a();
    }

    public final void e() {
        if (this.h != null) {
            LiteavLog.i(this.a, "stopEosTimer");
            this.h.a();
            this.h = null;
        }
    }

    @SuppressLint({"NewApi"})
    public final void f() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 19 || this.d == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("request-sync", 0);
            this.d.setParameters(bundle);
        } catch (Throwable th) {
            LiteavLog.e(this.a, "requestSyncFrame failed.", th);
        }
    }

    private static byte[] b(byte[] bArr) {
        int i;
        int length = bArr.length;
        ArrayList<int[]> arrayList = new ArrayList(20);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i2 <= length) {
            int i5 = i2 + 2;
            if (i5 < length && bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i5] == 1) {
                i = 3;
            } else {
                int i6 = i2 + 3;
                i = (i6 < length && bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i5] == 0 && bArr[i6] == 1) ? 4 : 1;
            }
            if (i == 3 || i == 4 || i2 == length) {
                if (i4 != i2) {
                    arrayList.add(new int[]{i4, i2});
                    i3 += i2 - i4;
                }
                i4 = i2 + i;
            }
            i2 += i;
        }
        byte[] bArr2 = new byte[i3 + (arrayList.size() * 4)];
        int i7 = 0;
        for (int[] iArr : arrayList) {
            int i8 = iArr[1] - iArr[0];
            ByteBuffer order = ByteBuffer.wrap(new byte[4]).order(ByteOrder.BIG_ENDIAN);
            order.putInt(i8);
            System.arraycopy(order.array(), 0, bArr2, i7, 4);
            int i9 = i7 + 4;
            System.arraycopy(bArr, iArr[0], bArr2, i9, i8);
            i7 = i9 + i8;
        }
        return bArr2;
    }

    public final void a(ServerVideoProducerConfig serverVideoProducerConfig) {
        this.c.post(ab.a(this, serverVideoProducerConfig));
    }

    public final Pair<Surface, com.tencent.liteav.base.util.n> a(VideoEncodeParams videoEncodeParams, bf.a aVar) {
        LiteavLog.d(this.a, "start");
        Surface[] surfaceArr = new Surface[1];
        LiteavLog.i(this.a, "startCodecInternal success: ".concat(String.valueOf(this.c.a(ac.a(this, aVar, surfaceArr, videoEncodeParams), 5000L))));
        com.tencent.liteav.base.util.n nVar = new com.tencent.liteav.base.util.n(720, 1280);
        VideoEncodeParams videoEncodeParams2 = this.f;
        if (videoEncodeParams2 != null) {
            nVar.a(videoEncodeParams2.width, videoEncodeParams2.height);
        }
        return new Pair<>(surfaceArr[0], nVar);
    }

    public final void a(long j) {
        if (this.f.fullIFrame) {
            this.c.a(ad.a(this));
        }
        synchronized (this.w) {
            if (this.w.isEmpty()) {
                this.I.set(SystemClock.elapsedRealtime());
            }
            this.w.addLast(Long.valueOf(j));
            if (this.w.size() > 30) {
                LiteavLog.e(this.a, "too much unencoded frame, hw encoder error");
                this.c.post(this.m);
            }
        }
        this.c.postDelayed(this.n, 10L);
    }

    private MediaCodec b(String str) {
        String str2;
        MediaCodec createEncoderByType = MediaCodec.createEncoderByType(str);
        try {
            str2 = createEncoderByType.getName();
        } catch (Exception e) {
            LiteavLog.w(this.a, "mediaCodec getName failed.", e);
            str2 = null;
        }
        LiteavLog.d(this.a, "codecName=".concat(String.valueOf(str2)));
        if (str2 == null || !str2.equals("OMX.google.h264.encoder")) {
            return createEncoderByType;
        }
        LiteavLog.w(this.a, "will be destroyed codecName=".concat(String.valueOf(str2)));
        a(createEncoderByType);
        throw new IOException("this is a Google H264 soft encoder. cancel use MediaCodec.");
    }

    public final void a(int i) {
        this.c.post(ae.a(this, i));
    }

    public final void a(String str) {
        this.c.post(ag.a(this, str));
    }

    private void a(byte[] bArr, MediaCodec.BufferInfo bufferInfo) {
        boolean z = true;
        boolean z2 = (bufferInfo.flags & 1) > 0;
        a(z2);
        a(z2, bArr.length);
        h();
        if (z2) {
            this.t++;
            this.u = 0L;
        } else {
            this.u++;
        }
        this.s++;
        long i = i();
        long millis = TimeUnit.MICROSECONDS.toMillis(bufferInfo.presentationTimeUs);
        if (this.x == 0) {
            this.x = i;
        }
        if (this.y == 0) {
            this.y = millis;
        }
        long j = millis + (this.x - this.y);
        long j2 = this.z;
        if (i <= j2) {
            i = j2 + 1;
        }
        if (i > j) {
            i = j;
        }
        this.z = i;
        EncodedVideoFrame encodedVideoFrame = new EncodedVideoFrame();
        encodedVideoFrame.nalType = z2 ? com.tencent.liteav.videobase.common.a.IDR : com.tencent.liteav.videobase.common.a.P;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bArr.length);
        encodedVideoFrame.data = allocateDirect;
        allocateDirect.put(bArr);
        encodedVideoFrame.data.rewind();
        encodedVideoFrame.dts = i;
        encodedVideoFrame.pts = j;
        encodedVideoFrame.info = bufferInfo;
        encodedVideoFrame.gopIndex = this.t;
        long j3 = this.u;
        encodedVideoFrame.frameIndex = j3;
        encodedVideoFrame.gopFrameIndex = j3;
        if (!z2) {
            j3--;
        }
        encodedVideoFrame.refFrameIndex = j3;
        encodedVideoFrame.profileType = com.tencent.liteav.videobase.common.b.BASELINE;
        VideoEncodeParams videoEncodeParams = this.f;
        encodedVideoFrame.codecType = videoEncodeParams.codecType;
        encodedVideoFrame.width = videoEncodeParams.width;
        encodedVideoFrame.height = videoEncodeParams.height;
        if ((bufferInfo.flags & 4) > 0) {
            e();
        } else {
            a(encodedVideoFrame);
            z = false;
        }
        bf.a aVar = this.e;
        if (aVar != null) {
            aVar.onEncodedNAL(encodedVideoFrame, z);
        }
    }

    private void a(EncodedVideoFrame encodedVideoFrame) {
        boolean z = this.f.enableBFrame;
        if (!z && !this.B && encodedVideoFrame.pts < this.A) {
            LiteavLog.i(this.a, "has B frame,isEnablesBframe=%b,mLastPresentationTimestamp=%d,packet.pts=%d", Boolean.valueOf(z), Long.valueOf(this.A), Long.valueOf(encodedVideoFrame.pts));
            this.B = true;
            PersistStorage persistStorage = new PersistStorage(PersistStorage.GLOBAL_DOMAIN);
            persistStorage.put("Liteav.Video.android.local.rtc.enable.high.profile", 0);
            persistStorage.commit();
            bf.a aVar = this.e;
            if (aVar != null) {
                aVar.onRequestRestart();
            }
        }
        this.A = encodedVideoFrame.pts;
    }

    private void a(boolean z) {
        if (z) {
            this.v = -1;
        }
        VideoEncodeParams videoEncodeParams = this.f;
        if (videoEncodeParams == null || videoEncodeParams.fullIFrame) {
            return;
        }
        int i = this.v + 1;
        this.v = i;
        if (i == videoEncodeParams.fps * videoEncodeParams.gop) {
            f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00e3 A[Catch: Exception -> 0x0139, TRY_LEAVE, TryCatch #3 {Exception -> 0x0139, blocks: (B:24:0x00bc, B:26:0x00d1, B:31:0x00e3, B:56:0x0131, B:57:0x0138), top: B:23:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0131 A[Catch: Exception -> 0x0139, TRY_ENTER, TryCatch #3 {Exception -> 0x0139, blocks: (B:24:0x00bc, B:26:0x00d1, B:31:0x00e3, B:56:0x0131, B:57:0x0138), top: B:23:0x00bc }] */
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.Surface a(com.tencent.liteav.videoproducer.encoder.VideoEncodeParams r8) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoproducer.encoder.x.a(com.tencent.liteav.videoproducer.encoder.VideoEncodeParams):android.view.Surface");
    }

    private boolean a(MediaCodec mediaCodec, MediaFormat mediaFormat) {
        if (mediaFormat == null) {
            return false;
        }
        try {
            LiteavLog.i(this.a, "configure format: %s", mediaFormat);
            mediaCodec.configure(mediaFormat, (Surface) null, (MediaCrypto) null, 1);
            return true;
        } catch (Exception e) {
            LiteavLog.e(this.a, "configure failed.", e);
            return false;
        }
    }

    private void a(boolean z, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (z) {
            if (elapsedRealtime > 1000 + this.G) {
                this.F = (long) (((this.H * 8000.0d) / (elapsedRealtime - r2)) / 1024.0d);
                this.H = 0L;
                this.G = elapsedRealtime;
                j();
            }
        }
        this.H += j;
    }

    private static byte[] a(byte[] bArr) {
        if (bArr.length > 5 && bArr[0] == 0 && bArr[1] == 0 && bArr[2] == 0 && bArr[3] == 0 && bArr[4] == 0 && bArr[5] == 0) {
            int i = 0;
            while (true) {
                int i2 = i + 3;
                if (i2 >= bArr.length) {
                    i = 0;
                    break;
                }
                if ((bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 0 && bArr[i2] == 1) || (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 1)) {
                    break;
                }
                i++;
            }
            if (i != 0) {
                int length = bArr.length - i;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, i, bArr2, 0, length);
                return bArr2;
            }
        }
        return bArr;
    }

    public final void a(MediaCodec mediaCodec) {
        if (mediaCodec != null) {
            try {
                mediaCodec.stop();
            } catch (Exception e) {
                LiteavLog.e(this.a, "destroy mediaCodec stop failed.", e);
            }
            try {
                mediaCodec.release();
            } catch (Exception e2) {
                LiteavLog.e(this.a, "destroy mediaCodec release failed.", e2);
            }
        }
    }
}
