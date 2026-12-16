package org.webrtc;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SurfaceTextureHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class l {
    final Runnable a;
    final Runnable b;
    private final Handler c;

    /* renamed from: d, reason: collision with root package name */
    private final SurfaceTexture f1821d;

    /* renamed from: e, reason: collision with root package name */
    private n f1822e;

    /* renamed from: f, reason: collision with root package name */
    private int f1823f;

    /* renamed from: g, reason: collision with root package name */
    private int f1824g;
    private n h;
    private int i;

    public void a(n nVar) {
        n nVar2 = (n) ZeusTransformUtils.wrapperContextForParams(nVar, n.class, "com.byted.broadcast.lite");
        if (this.f1822e != null || this.h != null) {
            throw new IllegalStateException("SurfaceTextureHelper listener has already been set.");
        }
        this.h = nVar2;
        this.c.post(this.a);
        this.c.post(this.b);
    }

    public void a() {
        Logging.a("SurfaceTextureHelper", "stopListening()");
        this.c.removeCallbacks(this.a);
        m.a(this.c, new Runnable() { // from class: org.webrtc.-$$Lambda$l$EEPa-3nBNlr1O9EPdgC4heX0NWE
            @Override // java.lang.Runnable
            public final void run() {
                l.this.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.f1822e = null;
        this.h = null;
    }

    public void a(final int i, final int i2) {
        if (i <= 0) {
            throw new IllegalArgumentException("Texture width must be positive, but was " + i);
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("Texture height must be positive, but was " + i2);
        }
        this.f1821d.setDefaultBufferSize(i, i2);
        this.c.post(new Runnable() { // from class: org.webrtc.-$$Lambda$l$3oVySCflirsM08poZuYxFIsd1Zc
            @Override // java.lang.Runnable
            public final void run() {
                l.this.b(i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i, int i2) {
        this.f1823f = i;
        this.f1824g = i2;
    }

    public SurfaceTexture b() {
        return this.f1821d;
    }

    public Handler c() {
        return this.c;
    }

    public void a(int i) {
        if (i > 0) {
            this.i = (int) (1000.0f / i);
        } else {
            this.i = 0;
        }
    }
}
