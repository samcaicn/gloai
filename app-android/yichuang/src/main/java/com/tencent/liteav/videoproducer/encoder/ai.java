package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.ss.android.socialbase.downloader.constants.DownloadErrorCode;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.s;
import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import com.tencent.liteav.videobase.common.CodecType;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.utils.g;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoproducer.encoder.VideoEncoderDef;
import com.tencent.liteav.videoproducer.encoder.a;
import com.tencent.liteav.videoproducer.encoder.bf;
import com.tencent.liteav.videoproducer.encoder.c;
import com.tencent.liteav.videoproducer.encoder.w;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;
import com.tencent.liteav.videoproducer.producer.VideoProducerDef;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class ai implements s.a, bf.a {
    private static final PixelFrame f = new PixelFrame();
    public final String a;
    public final com.tencent.liteav.videobase.utils.i b;
    public CustomHandler d;
    public boolean e;
    private com.tencent.liteav.base.util.s h;
    private bf i;
    private VideoEncoderDef.VideoEncoderDataListener j;
    private Rotation k;
    private Rotation l;
    private boolean m;
    private ServerVideoProducerConfig n;
    private long o;
    private long p;
    private long q;
    private long r;
    private boolean s;
    private boolean t;

    @NonNull
    private final IVideoReporter u;

    @NonNull
    private final c v;

    @NonNull
    private final com.tencent.liteav.videobase.utils.g w;

    @NonNull
    private final be x;

    @NonNull
    private final VideoProducerDef.StreamType y;
    private final boolean z;
    private final Bundle g = new Bundle();
    public boolean c = false;

    /* renamed from: com.tencent.liteav.videoproducer.encoder.ai$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass2 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.d.values().length];
            a = iArr;
            try {
                iArr[c.d.CONTINUE_ENCODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.d.RESTART_ENCODER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.d.USE_HARDWARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[c.d.USE_SOFTWARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[c.d.REPORT_ENCODE_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public ai(@NonNull IVideoReporter iVideoReporter, @NonNull VideoProducerDef.StreamType streamType, boolean z) {
        a unused;
        a unused2;
        Rotation rotation = Rotation.NORMAL;
        this.k = rotation;
        this.l = rotation;
        this.m = false;
        this.r = 0L;
        this.s = false;
        this.t = false;
        this.e = false;
        this.a = "VideoEncodeController_" + streamType + "_" + hashCode();
        this.u = iVideoReporter;
        unused = a.C0024a.a;
        boolean a = a.a();
        unused2 = a.C0024a.a;
        this.v = new c(a, iVideoReporter, streamType);
        this.w = new com.tencent.liteav.videobase.utils.g("VideoEncodeController", DownloadErrorCode.ERROR_CRONET_ERROR_BASE, new g.a(this) { // from class: com.tencent.liteav.videoproducer.encoder.aj
            private final ai a;

            {
                this.a = this;
            }

            @Override // com.tencent.liteav.videobase.utils.g.a
            public final void a(double d) {
                LiteavLog.i(this.a.a, "encoder input fps: ".concat(String.valueOf(d)));
            }
        });
        this.x = new be(iVideoReporter, streamType);
        this.y = streamType;
        this.z = z;
        this.b = z ? new com.tencent.liteav.videobase.utils.c() : new com.tencent.liteav.videobase.utils.k(2);
    }

    public static /* synthetic */ void f(ai aiVar) {
        if (!aiVar.s) {
            LiteavLog.i(aiVar.a, "encoder receive first frame");
            aiVar.r = SystemClock.elapsedRealtime();
            if (aiVar.b()) {
                aiVar.l();
            }
            aiVar.s = true;
        }
        aiVar.w.a();
    }

    public static /* synthetic */ boolean j(ai aiVar) {
        aiVar.e = false;
        return false;
    }

    public static /* synthetic */ CustomHandler k(ai aiVar) {
        aiVar.d = null;
        return null;
    }

    private void l() {
        CustomHandler customHandler;
        if (this.h != null) {
            LiteavLog.i(this.a, "timer is not null before start.");
            return;
        }
        synchronized (this) {
            customHandler = this.d;
        }
        if (customHandler == null) {
            LiteavLog.i(this.a, "startInternal handler is null.");
            return;
        }
        com.tencent.liteav.base.util.s sVar = new com.tencent.liteav.base.util.s(customHandler.getLooper(), this);
        this.h = sVar;
        sVar.a(0, 15);
        if (this.v.a().fps != 0) {
            this.o = SystemClock.elapsedRealtime() + (TimeUnit.SECONDS.toMillis(1L) / r0.fps);
        } else {
            this.o = SystemClock.elapsedRealtime() + (TimeUnit.SECONDS.toMillis(1L) / 20);
        }
    }

    private void m() {
        com.tencent.liteav.base.util.s sVar = this.h;
        if (sVar != null) {
            sVar.a();
            this.h = null;
        }
    }

    public final boolean b() {
        return !this.z;
    }

    public final void c() {
        this.c = true;
        this.b.a(f);
    }

    public final void d() {
        a(bb.a(this), "Stop");
    }

    @Override // com.tencent.liteav.videoproducer.encoder.bf.a
    public final void onEncodeError(String str) {
        a(as.a(this, str), "onEncodeError");
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public final void onEncodedFail(i.a aVar) {
        a(aw.a(this, aVar), "onEncodedFail");
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public final void onEncodedNAL(EncodedVideoFrame encodedVideoFrame, boolean z) {
        if (encodedVideoFrame == null) {
            LiteavLog.d(this.a, "onEncodedNAL encoded frame is null.");
            return;
        }
        synchronized (this) {
            if (!this.e) {
                LiteavLog.d(this.a, "onEncodedNAL called when uninitialized!");
            } else {
                a(av.a(this, z, encodedVideoFrame), "");
            }
        }
    }

    @Override // com.tencent.liteav.videoproducer.encoder.VideoEncoderDef.VideoEncoderDataListener
    public final void onOutputFormatChanged(MediaFormat mediaFormat) {
        LiteavLog.i(this.a, "onOutputFormatChanged: ".concat(String.valueOf(mediaFormat)));
        VideoEncoderDef.VideoEncoderDataListener videoEncoderDataListener = this.j;
        if (videoEncoderDataListener != null) {
            videoEncoderDataListener.onOutputFormatChanged(mediaFormat);
        }
    }

    @Override // com.tencent.liteav.videoproducer.encoder.bf.a
    public final void onRequestRestart() {
        LiteavLog.i(this.a, "onRequestRestart");
        a(ar.a(this), "restartEncoder");
    }

    @Override // com.tencent.liteav.videoproducer.encoder.bf.a
    public final void onRpsFrameRateChanged(boolean z, int i) {
        a(au.a(this, z, i), "onRpsFrameRateChanged");
    }

    @Override // com.tencent.liteav.base.util.s.a
    public final void onTimeout() {
        if (SystemClock.elapsedRealtime() < this.o) {
            return;
        }
        if (this.v.a().fps != 0) {
            this.o += TimeUnit.SECONDS.toMillis(1L) / r0.fps;
            f();
        } else {
            LiteavLog.w(this.a, "onTimeout: encode param is null.");
        }
    }

    public static /* synthetic */ void b(ai aiVar, Rotation rotation) {
        LiteavLog.i(aiVar.a, "setCaptureRotation: ".concat(String.valueOf(rotation)));
        if (rotation == null) {
            return;
        }
        aiVar.k = rotation;
    }

    public static /* synthetic */ void d(ai aiVar) {
        LiteavLog.d(aiVar.a, "stop");
        aiVar.m();
        aiVar.h();
        aiVar.b.b();
        aiVar.s = false;
        aiVar.t = false;
        aiVar.w.b();
        c cVar = aiVar.v;
        cVar.b();
        cVar.o = null;
        cVar.p = null;
        cVar.c = 0L;
        cVar.d = 0.0f;
        cVar.e = 0.0f;
        cVar.f = 0.0f;
        cVar.g = 0.0d;
        cVar.h = false;
        cVar.j = VideoEncoderDef.EncodeStrategy.PREFER_HARDWARE;
        cVar.i = false;
        cVar.k = null;
        cVar.l = c.e.NONE;
        cVar.m = 0;
        cVar.n = 0;
        cVar.q = false;
        cVar.r = 0;
        be beVar = aiVar.x;
        beVar.c.clear();
        beVar.e = 0L;
        beVar.d = 0L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        VideoEncoderDef.a i = i();
        if (i != null) {
            a(i);
        }
    }

    private void h() {
        bf bfVar = this.i;
        if (bfVar != null) {
            bfVar.stop();
            this.i.uninitialize();
            this.i = null;
            this.u.notifyEvent(i.b.EVT_VIDEO_ENCODE_STOP_SUCCESS, "stop encoder success", new Object[0]);
        }
    }

    private VideoEncoderDef.a i() {
        bf bfVar = this.i;
        if (bfVar == null) {
            return null;
        }
        return bfVar.getEncoderType();
    }

    private CodecType j() {
        bf bfVar = this.i;
        if (bfVar == null) {
            return null;
        }
        return bfVar.getEncodeParams().codecType;
    }

    private VideoEncoderDef.ReferenceStrategy k() {
        bf bfVar = this.i;
        if (bfVar == null) {
            return null;
        }
        return bfVar.getEncodeParams().referenceStrategy;
    }

    public final void a() {
        a(new Runnable() { // from class: com.tencent.liteav.videoproducer.encoder.ai.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (this) {
                    if (!ai.this.e) {
                        LiteavLog.i(ai.this.a, "not initialized.");
                        return;
                    }
                    LiteavLog.d(ai.this.a, "uninitialize");
                    CustomHandler customHandler = ai.this.d;
                    ai.j(ai.this);
                    ai.k(ai.this);
                    if (customHandler != null) {
                        customHandler.a();
                    }
                }
            }
        }, "uninitialize");
    }

    public final VideoEncodeParams e() {
        VideoEncodeParams a;
        FutureTask futureTask = new FutureTask(aq.a(this));
        a(futureTask, "getEncodeParams");
        try {
            a = (VideoEncodeParams) futureTask.get(500L, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            if (e instanceof TimeoutException) {
                LiteavLog.w(this.a, "getEncodeParams future task timeout:".concat(String.valueOf(e)));
            } else {
                LiteavLog.w(this.a, "getEncodeParams future task error: ".concat(String.valueOf(e)));
            }
            synchronized (this) {
                a = this.v.a();
            }
        }
        if (a != null) {
            return new VideoEncodeParams(a);
        }
        return null;
    }

    public static /* synthetic */ void a(ai aiVar, TakeSnapshotListener takeSnapshotListener) {
        bf bfVar = aiVar.i;
        if (bfVar != null) {
            bfVar.takeSnapshot(takeSnapshotListener);
        }
    }

    public static /* synthetic */ void c(ai aiVar) {
        bf bfVar = aiVar.i;
        if (bfVar != null) {
            bfVar.restartIDRFrame();
        }
    }

    public final void b(Rotation rotation) {
        a(ak.a(this, rotation), "setEncodeRotation");
    }

    public static /* synthetic */ void b(ai aiVar, int i) {
        bf bfVar = aiVar.i;
        if (bfVar != null) {
            bfVar.setRPSIFrameFPS(i);
        }
    }

    public final void a(ServerVideoProducerConfig serverVideoProducerConfig) {
        a(ax.a(this, serverVideoProducerConfig), "setServerConfig");
    }

    private void a(PixelFrame pixelFrame) {
        if (pixelFrame == f) {
            bf bfVar = this.i;
            if (bfVar != null) {
                bfVar.signalEndOfStream();
                return;
            }
            return;
        }
        bf bfVar2 = this.i;
        if (bfVar2 != null) {
            bfVar2.encodeFrame(b(pixelFrame));
        }
        if (pixelFrame != null) {
            pixelFrame.release();
        }
    }

    private PixelFrame b(PixelFrame pixelFrame) {
        PixelFrame pixelFrame2 = new PixelFrame(pixelFrame);
        pixelFrame2.postRotate(this.k);
        pixelFrame2.postRotate(this.l);
        if (!this.m) {
            return pixelFrame2;
        }
        Rotation rotation = this.k;
        if (rotation != Rotation.ROTATION_90 && rotation != Rotation.ROTATION_270) {
            pixelFrame2.setMirrorHorizontal(!pixelFrame2.isMirrorHorizontal());
        } else {
            pixelFrame2.setMirrorVertical(!pixelFrame2.isMirrorVertical());
        }
        return pixelFrame2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        PixelFrame a = this.b.a();
        if (a == null) {
            return;
        }
        be beVar = this.x;
        if (beVar.f == null) {
            com.tencent.liteav.base.util.s sVar = new com.tencent.liteav.base.util.s(Looper.myLooper(), beVar);
            beVar.f = sVar;
            sVar.a(0, 1000);
        }
        if (beVar.c.containsKey(Long.valueOf(a.getTimestamp()))) {
            LiteavLog.i(beVar.a, "Duplicate timestamp!" + a.getTimestamp());
        }
        beVar.c.put(Long.valueOf(a.getTimestamp()), Long.valueOf(SystemClock.elapsedRealtime()));
        int i = AnonymousClass2.a[this.v.a(a).ordinal()];
        if (i == 1) {
            a(a);
            return;
        }
        if (i == 2) {
            g();
            a(a);
            return;
        }
        if (i == 3) {
            a(VideoEncoderDef.a.HARDWARE);
            a(a);
            return;
        }
        if (i == 4) {
            a(VideoEncoderDef.a.SOFTWARE);
            a(a);
            return;
        }
        if (i != 5) {
            if (a != f) {
                a.release();
            }
            LiteavLog.i(this.a, "encode ask instruction return default.");
            return;
        }
        if (a != f) {
            be beVar2 = this.x;
            if (a != null && beVar2.c.containsKey(Long.valueOf(a.getTimestamp()))) {
                beVar2.c.remove(Long.valueOf(a.getTimestamp()));
            }
            a.release();
        }
        onEncodedFail(i.a.ERR_VIDEO_ENCODE_FAIL);
    }

    private void a(@NonNull VideoEncoderDef.a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        VideoEncoderDef.a i = i();
        CodecType j = j();
        VideoEncoderDef.ReferenceStrategy k = k();
        h();
        ServerVideoProducerConfig serverVideoProducerConfig = this.n;
        if ((serverVideoProducerConfig == null || serverVideoProducerConfig.isHardwareEncoderAllowed()) && VideoEncoderDef.a.HARDWARE == aVar) {
            this.i = new p(this.g, this.u, this.y);
            LiteavLog.i(this.a, "create HardwareVideoEncoder");
        } else {
            this.i = new SoftwareVideoEncoder(this.u, this.y);
            LiteavLog.i(this.a, "create SoftwareVideoEncoder");
        }
        this.i.initialize();
        this.i.setServerConfig(this.n);
        VideoEncodeParams a = this.v.a();
        a.baseGopIndex = this.q + 1;
        a.baseFrameIndex = this.p + 20;
        if (this.i.start(a, this)) {
            this.u.notifyEvent(i.b.EVT_VIDEO_ENCODE_START_SUCCESS, "start encoder success.", new Object[0]);
        } else {
            this.v.h = true;
        }
        if (aVar != i || a.codecType != j || a.referenceStrategy != k) {
            this.u.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_ENCODER_TYPE, this.y.mValue, new VideoEncoderDef.EncoderProperty(aVar, a.isEnablesRps() ? VideoEncoderDef.ReferenceStrategy.RPS : VideoEncoderDef.ReferenceStrategy.FIX_GOP, a.codecType));
        }
        LiteavLog.i(this.a, "open encoder cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime));
    }

    public static /* synthetic */ VideoEncodeParams b(ai aiVar) {
        return new VideoEncodeParams(aiVar.v.a());
    }

    public final void a(VideoEncoderDef.EncodeStrategy encodeStrategy) {
        a(bc.a(this, encodeStrategy), "setEncodeStrategy");
    }

    public static /* synthetic */ void a(ai aiVar, VideoEncoderDef.EncodeStrategy encodeStrategy) {
        LiteavLog.i(aiVar.a, "setEncodeStrategy ".concat(String.valueOf(encodeStrategy)));
        if (encodeStrategy == null) {
            return;
        }
        c cVar = aiVar.v;
        LiteavLog.i(cVar.a, "strategy = ".concat(String.valueOf(encodeStrategy)));
        if (cVar.j != encodeStrategy) {
            cVar.j = encodeStrategy;
            cVar.k = null;
        }
    }

    public final void a(Rotation rotation) {
        a(bd.a(this, rotation), "setCameraRotation");
    }

    public static /* synthetic */ void a(ai aiVar, Rotation rotation) {
        LiteavLog.i(aiVar.a, "setEncodeRotation: ".concat(String.valueOf(rotation)));
        if (rotation == null) {
            return;
        }
        aiVar.l = rotation;
    }

    public static /* synthetic */ void a(ai aiVar, int i) {
        bf bfVar = aiVar.i;
        if (bfVar != null) {
            bfVar.setRPSNearestREFSize(i);
        }
    }

    public static /* synthetic */ void a(ai aiVar, int i, int i2) {
        bf bfVar = aiVar.i;
        if (bfVar != null) {
            bfVar.ackRPSRecvFrameIndex(i, i2);
        }
    }

    private void a(long j, long j2) {
        this.p = j;
        this.q = j2;
    }

    public final void a(VideoEncodeParams videoEncodeParams) {
        a(ap.a(this, videoEncodeParams), "reconfig");
    }

    public final void a(Runnable runnable, String str) {
        synchronized (this) {
            if (!this.e) {
                LiteavLog.w(this.a, "runOnEncodeThread before initialize! ".concat(String.valueOf(str)));
                return;
            }
            CustomHandler customHandler = this.d;
            if (customHandler == null) {
                LiteavLog.w(this.a, "ignore runnable: ".concat(String.valueOf(str)));
            } else if (Looper.myLooper() == customHandler.getLooper()) {
                runnable.run();
            } else {
                customHandler.post(runnable);
            }
        }
    }

    public static /* synthetic */ void a(ai aiVar, String str) {
        LiteavLog.i(aiVar.a, "onEncodeError: ".concat(String.valueOf(str)));
        aiVar.v.h = true;
    }

    public static /* synthetic */ void a(ai aiVar, boolean z, int i) {
        c cVar = aiVar.v;
        cVar.q = z;
        cVar.r = i;
    }

    public static /* synthetic */ void a(ai aiVar, boolean z, EncodedVideoFrame encodedVideoFrame) {
        if (!aiVar.t) {
            aiVar.t = true;
            LiteavLog.i(aiVar.a, "encode first frame cost time: " + (SystemClock.elapsedRealtime() - aiVar.r));
        }
        if (!z) {
            aiVar.a(encodedVideoFrame.frameIndex, encodedVideoFrame.gopIndex);
            c cVar = aiVar.v;
            if (encodedVideoFrame != null) {
                cVar.b++;
            }
            w wVar = cVar.s;
            if (encodedVideoFrame != null && encodedVideoFrame.data != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime <= wVar.i + wVar.c) {
                    wVar.d++;
                } else {
                    double d = (wVar.d * 1000.0d) / (elapsedRealtime - r9);
                    wVar.b = d;
                    wVar.d = 1L;
                    wVar.c = elapsedRealtime;
                    w.a aVar = wVar.h;
                    if (aVar != null) {
                        aVar.a(d);
                    }
                }
                boolean z2 = encodedVideoFrame.nalType == com.tencent.liteav.videobase.common.a.IDR;
                long remaining = encodedVideoFrame.data.remaining();
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (z2) {
                    if (elapsedRealtime2 > wVar.j + wVar.f) {
                        long j = (long) (((wVar.g * 8000.0d) / (elapsedRealtime2 - r11)) / 1024.0d);
                        wVar.e = j;
                        wVar.g = 0L;
                        wVar.f = elapsedRealtime2;
                        w.a aVar2 = wVar.h;
                        if (aVar2 != null) {
                            aVar2.a(j);
                        }
                    }
                }
                wVar.g += remaining;
            } else {
                LiteavLog.w(wVar.a, "encodedVideoFrame is null.");
            }
            be beVar = aiVar.x;
            if (encodedVideoFrame != null && beVar.c.containsKey(Long.valueOf(encodedVideoFrame.dts))) {
                long elapsedRealtime3 = SystemClock.elapsedRealtime() - beVar.c.remove(Long.valueOf(encodedVideoFrame.dts)).longValue();
                beVar.e++;
                beVar.d += elapsedRealtime3;
                beVar.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_ENCODER_COST, Long.valueOf(elapsedRealtime3));
            }
        } else {
            LiteavLog.i(aiVar.a, "got eos");
        }
        VideoEncoderDef.VideoEncoderDataListener videoEncoderDataListener = aiVar.j;
        if (videoEncoderDataListener != null) {
            videoEncoderDataListener.onEncodedNAL(encodedVideoFrame, z);
        }
    }

    public static /* synthetic */ void a(ai aiVar, i.a aVar) {
        LiteavLog.i(aiVar.a, "onEncodedFail: ".concat(String.valueOf(aVar)));
        aiVar.u.notifyError(i.a.ERR_VIDEO_ENCODE_FATALERROR, "encode fail:".concat(String.valueOf(aVar)), new Object[0]);
        VideoEncoderDef.VideoEncoderDataListener videoEncoderDataListener = aiVar.j;
        if (videoEncoderDataListener != null) {
            videoEncoderDataListener.onEncodedFail(aVar);
        }
    }

    public static /* synthetic */ void a(ai aiVar, VideoEncodeParams videoEncodeParams) {
        LiteavLog.i(aiVar.a, "reconfig: ".concat(String.valueOf(videoEncodeParams)));
        if (videoEncodeParams != null) {
            VideoEncodeParams a = aiVar.v.a();
            aiVar.v.a(videoEncodeParams);
            VideoEncodeParams a2 = aiVar.v.a();
            bf bfVar = aiVar.i;
            if (bfVar != null) {
                bfVar.setFps(a2.fps);
                aiVar.i.setBitrate(a2.bitrate);
                if (!aiVar.b() || a2.fps == a.fps) {
                    return;
                }
                aiVar.m();
                aiVar.l();
            }
        }
    }

    public static /* synthetic */ void a(ai aiVar, VideoEncodeParams videoEncodeParams, VideoEncoderDef.VideoEncoderDataListener videoEncoderDataListener) {
        if (videoEncodeParams != null && videoEncodeParams.width != 0 && videoEncodeParams.height != 0 && videoEncodeParams.fps != 0 && videoEncodeParams.gop != 0 && videoEncodeParams.bitrate != 0) {
            aiVar.j = videoEncoderDataListener;
            aiVar.v.a(videoEncodeParams);
            aiVar.a(videoEncodeParams.baseFrameIndex, videoEncodeParams.baseGopIndex);
            if (aiVar.b()) {
                aiVar.l();
                return;
            } else {
                aiVar.m();
                return;
            }
        }
        LiteavLog.e(aiVar.a, "invalid params, Start failed.");
    }
}
