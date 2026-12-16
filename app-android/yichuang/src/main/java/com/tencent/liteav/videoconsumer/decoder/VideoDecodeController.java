package com.tencent.liteav.videoconsumer.decoder;

import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.common.EncodedVideoFrame;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoconsumer.consumer.ServerVideoConsumerConfig;
import com.tencent.liteav.videoconsumer.decoder.VideoDecoderDef;
import com.tencent.liteav.videoconsumer.decoder.aw;
import com.tencent.liteav.videoconsumer.decoder.b;
import com.tencent.liteav.videoconsumer.decoder.d;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class VideoDecodeController implements ax {

    @NonNull
    public final IVideoReporter b;

    @NonNull
    public final d c;

    @NonNull
    public final au d;
    public final boolean e;
    public CustomHandler f;
    public com.tencent.liteav.base.util.s g;
    public a h;
    public Object i;
    public com.tencent.liteav.videobase.b.e j;
    public aw l;
    public JSONArray m;
    public ServerVideoConsumerConfig q;
    public final com.tencent.liteav.videobase.utils.l r;
    private final d.InterfaceC0021d t;
    public String a = "VideoDecodeController";
    public boolean k = false;
    private VideoDecoderDef.ConsumerScene s = VideoDecoderDef.ConsumerScene.UNKNOWN;
    public final Deque<EncodedVideoFrame> n = new LinkedList();
    public final AtomicInteger o = new AtomicInteger(0);
    public final com.tencent.liteav.videobase.utils.k p = new com.tencent.liteav.videobase.utils.k(1);

    /* renamed from: com.tencent.liteav.videoconsumer.decoder.VideoDecodeController$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[d.c.values().length];
            a = iArr;
            try {
                iArr[d.c.DROP_FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[d.c.CONTINUE_DECODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[d.c.SWITCH_TO_HARDWARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[d.c.SWITCH_TO_SOFTWARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[d.c.RESTART_DECODER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[d.c.REQUEST_KEY_FRAME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[d.c.REPORT_DECODE_ERROR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public enum DecodeStrategy {
        PREFER_HARDWARE(0),
        PREFER_SOFTWARE(1),
        USE_HARDWARE_ONLY(2),
        USE_SOFTWARE_ONLY(3);

        private static final DecodeStrategy[] e = values();
        private final int mValue;

        DecodeStrategy(int i) {
            this.mValue = i;
        }

        public static DecodeStrategy a(int i) {
            for (DecodeStrategy decodeStrategy : e) {
                if (decodeStrategy.mValue == i) {
                    return decodeStrategy;
                }
            }
            return PREFER_HARDWARE;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface a extends ax {
    }

    public VideoDecodeController(@NonNull IVideoReporter iVideoReporter) {
        b unused;
        b unused2;
        d.InterfaceC0021d a2 = aa.a();
        this.t = a2;
        this.b = iVideoReporter;
        this.e = false;
        unused = b.a.a;
        boolean a3 = ExternalDecodeFactoryManager.a();
        unused2 = b.a.a;
        this.c = new d(a2, iVideoReporter, a3, b.b());
        this.d = new au(iVideoReporter);
        this.a += "_" + hashCode();
        this.r = new com.tencent.liteav.videobase.utils.l("decoder" + hashCode());
        LiteavLog.i(this.a, "mIsTranscodingMode=false");
    }

    private void b(EncodedVideoFrame encodedVideoFrame) {
        synchronized (this) {
            this.n.remove(encodedVideoFrame);
        }
    }

    public final void a(Object obj) {
        a(ao.a(this, obj));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.ax
    public final void c() {
        a(ak.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.ax
    public final void d() {
        a(al.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.ax
    public final void e() {
        a(am.a(this));
    }

    public final void f() {
        LiteavLog.i(this.a, "initializeEGLCoreInternal()");
        com.tencent.liteav.videobase.b.e eVar = new com.tencent.liteav.videobase.b.e();
        this.j = eVar;
        try {
            eVar.a(this.i, null, 128, 128);
            this.r.a((com.tencent.liteav.videobase.frame.e) null);
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e(this.a, "create egl core failed.", e);
            this.b.notifyWarning(i.c.WARNING_VIDEO_DECODE_EGL_CORE_CREATE_FAILED, "VideoDecode: create EGLCore failed", new Object[0]);
            this.j = null;
        }
    }

    public final void g() {
        LiteavLog.i(this.a, "uninitializeEGLCoreInternal()");
        if (this.j == null) {
            return;
        }
        this.r.a();
        com.tencent.liteav.videobase.b.e.a(this.j);
        this.j = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00f4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h() {
        /*
            Method dump skipped, instructions count: 822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.liteav.videoconsumer.decoder.VideoDecodeController.h():void");
    }

    public final int i() {
        int size;
        synchronized (this) {
            size = this.n.size();
        }
        return size;
    }

    public final aw.a j() {
        aw awVar = this.l;
        if (awVar == null) {
            return null;
        }
        return awVar.getDecoderType();
    }

    public final void k() {
        aw awVar = this.l;
        if (awVar != null) {
            awVar.stop();
            this.l.uninitialize();
            this.l = null;
        }
        this.p.b();
    }

    public final boolean l() {
        try {
            this.j.a();
            return true;
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e(this.a, "make current failed.", e);
            return false;
        }
    }

    public final void a(VideoDecoderDef.ConsumerScene consumerScene) {
        this.s = consumerScene;
        this.c.y = consumerScene;
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.ax
    public final void b() {
        a(aj.a(this));
    }

    private void a(EncodedVideoFrame encodedVideoFrame, aw.a aVar) {
        if (this.j == null) {
            LiteavLog.e(this.a, "updateDecoderType mEGLCore is null");
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        k();
        SpsInfo a2 = this.t.a(encodedVideoFrame.isH265(), encodedVideoFrame.data);
        if (aVar == aw.a.SOFTWARE) {
            this.l = new SoftwareVideoDecoder(this.b);
        } else {
            boolean z = this.c.w;
            MediaFormat mediaFormat = encodedVideoFrame.videoFormat;
            if (mediaFormat != null) {
                this.l = new s(mediaFormat, z, this.m, this.b);
            } else {
                this.l = new s(new com.tencent.liteav.base.util.n(a2.width, a2.height), encodedVideoFrame.isH265(), z, this.m, this.b);
            }
        }
        this.l.initialize();
        this.l.setServerConfig(this.q);
        this.l.setScene(this.s);
        this.l.start(this.j.c(), this);
        this.o.set(0);
        LiteavLog.i(this.a, "open decoder cost time: " + (SystemClock.elapsedRealtime() - elapsedRealtime) + ",update decoder type to " + aVar + ", video " + a2);
        this.d.a(this.l.getDecoderType(), encodedVideoFrame.codecType);
    }

    private void a(EncodedVideoFrame encodedVideoFrame) {
        aw awVar = this.l;
        if (awVar == null) {
            LiteavLog.e(this.a, "video decoder is null!");
            return;
        }
        if (awVar.decode(encodedVideoFrame)) {
            b(encodedVideoFrame);
            if (encodedVideoFrame.isEosFrame) {
                return;
            }
            this.d.a(encodedVideoFrame);
            this.o.incrementAndGet();
            this.b.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_DECODER_CACHE, Integer.valueOf(this.o.get() + i()));
        }
    }

    public final boolean a(Runnable runnable) {
        boolean z;
        CustomHandler customHandler = this.f;
        if (customHandler == null || !customHandler.getLooper().getThread().isAlive()) {
            z = false;
        } else if (Looper.myLooper() == customHandler.getLooper()) {
            runnable.run();
            z = true;
        } else {
            z = customHandler.post(runnable);
        }
        if (!z) {
            LiteavLog.w(this.a, "runnable:" + runnable + " is failed to post, handler:" + customHandler);
        }
        return z;
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.ax
    public final void a(PixelFrame pixelFrame, long j) {
        long timestamp = pixelFrame.getTimestamp();
        this.p.a(pixelFrame);
        if (a(ag.a(this, timestamp, j))) {
            return;
        }
        this.p.b(pixelFrame);
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.ax
    public final void a() {
        a(ah.a(this));
    }

    @Override // com.tencent.liteav.videoconsumer.decoder.ax
    public final void a(boolean z) {
        a(an.a(this, z));
    }
}
