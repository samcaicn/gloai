package org.webrtc;

import android.content.Intent;
import android.hardware.display.VirtualDisplay;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.util.Log;
import android.view.Display;
import android.view.Surface;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* compiled from: ScreenCaptureAndroidManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class k implements n {
    static final /* synthetic */ boolean a = true;
    private Intent b;
    private MediaProjection.Callback c;

    /* renamed from: d, reason: collision with root package name */
    private Map<Integer, CountDownLatch> f1817d;

    /* renamed from: e, reason: collision with root package name */
    private int f1818e;

    /* renamed from: f, reason: collision with root package name */
    private int f1819f;

    /* renamed from: g, reason: collision with root package name */
    private VirtualDisplay f1820g;
    private l h;
    private org.webrtc.a i;
    private long j;
    private MediaProjection k;
    private boolean l;
    private MediaProjectionManager m;
    private Display n;
    private a o;
    private Map<Integer, VideoFrame> p;
    private int q;

    /* compiled from: ScreenCaptureAndroidManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public enum a {
        PORTRAIT,
        LANDSCAPE;

        public static a valueOf(String str) {
            return (a) ZeusTransformUtils.preCheckCast(Enum.valueOf(a.class, str), a.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: ScreenCaptureAndroidManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private static final class b {
        private static final k a = new k();
    }

    public static k a() {
        return b.a;
    }

    private k() {
        this.q = 0;
        this.p = new HashMap();
        this.f1817d = new HashMap();
    }

    private void c() {
        if (this.l) {
            throw new RuntimeException("capturer is disposed.");
        }
    }

    public synchronized void a(int i, int i2, int i3, int i4) {
        c();
        if (i > 0 && i2 > 0) {
            this.f1818e = i;
            this.f1819f = i2;
        } else {
            this.f1818e = this.n.getWidth();
            this.f1819f = this.n.getHeight();
        }
        this.f1818e = ((this.f1818e + 7) / 8) * 8;
        this.f1819f = ((this.f1819f + 7) / 8) * 8;
        MediaProjection mediaProjection = this.m.getMediaProjection(-1, this.b);
        this.k = mediaProjection;
        if (mediaProjection == null) {
            return;
        }
        mediaProjection.registerCallback(this.c, this.h.c());
        d();
        this.i.a(true);
        l lVar = this.h;
        if (i4 <= 0) {
            i4 = 4;
        }
        lVar.a(i4);
        this.h.a(this);
    }

    public synchronized void a(final int i) {
        c();
        m.a(this.h.c(), new Runnable() { // from class: org.webrtc.k.1
            @Override // java.lang.Runnable
            public void run() {
                CountDownLatch countDownLatch = (CountDownLatch) ZeusTransformUtils.preCheckCast(k.this.f1817d.remove(Integer.valueOf(i)), CountDownLatch.class, "com.byted.broadcast.lite");
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    Log.i("ScreenCaptureAndroid", "stopCapture countDown finish");
                }
                k.this.h.a();
                k.this.i.a();
                if (k.this.f1820g != null) {
                    k.this.f1820g.release();
                    k.this.f1820g = null;
                }
                if (k.this.k != null) {
                    k.this.k.unregisterCallback(k.this.c);
                    k.this.k.stop();
                    k.this.k = null;
                }
            }
        });
    }

    public synchronized void b() {
        this.l = true;
    }

    public synchronized void a(int i, int i2, int i3) {
        c();
        if (i > 0 && i2 > 0) {
            this.f1818e = i;
            this.f1819f = i2;
        } else {
            this.f1818e = this.n.getWidth();
            this.f1819f = this.n.getHeight();
        }
        this.f1818e = ((this.f1818e + 7) / 8) * 8;
        this.f1819f = ((this.f1819f + 7) / 8) * 8;
        if (this.f1820g == null) {
            return;
        }
        m.a(this.h.c(), new Runnable() { // from class: org.webrtc.k.2
            @Override // java.lang.Runnable
            public void run() {
                k.this.f1820g.release();
                k.this.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        this.h.a(this.f1818e, this.f1819f);
        this.f1820g = this.k.createVirtualDisplay("RTCScreenCapture", this.f1818e, this.f1819f, 400, 3, new Surface(this.h.b()), null, null);
    }

    public void a(VideoFrame videoFrame) {
        if (f()) {
            VirtualDisplay virtualDisplay = this.f1820g;
            if (virtualDisplay != null) {
                virtualDisplay.release();
            }
            d();
            return;
        }
        this.j++;
        this.i.a(videoFrame);
    }

    public VideoFrame b(int i) {
        if (this.p.containsKey(Integer.valueOf(i))) {
            return (VideoFrame) ZeusTransformUtils.preCheckCast(this.p.remove(Integer.valueOf(i)), VideoFrame.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    private int e() {
        int rotation = this.n.getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return 180;
        }
        if (rotation == 3) {
            return 270;
        }
        if (a) {
            return 0;
        }
        throw new AssertionError();
    }

    private a c(int i) {
        if (i != 0) {
            if (i != 90) {
                if (i != 180) {
                    if (i != 270) {
                        if (!a) {
                            throw new AssertionError();
                        }
                        return a.LANDSCAPE;
                    }
                }
            }
            return a.LANDSCAPE;
        }
        return a.PORTRAIT;
    }

    private boolean f() {
        a c = c(e());
        if (c == this.o) {
            return false;
        }
        this.o = c;
        a(c);
        return true;
    }

    private void a(a aVar) {
        if ((aVar != a.LANDSCAPE || this.f1818e >= this.f1819f) && (aVar != a.PORTRAIT || this.f1819f >= this.f1818e)) {
            return;
        }
        int i = this.f1818e;
        int i2 = this.f1819f;
        this.f1819f = i;
        this.f1818e = i + (i2 - i);
    }
}
