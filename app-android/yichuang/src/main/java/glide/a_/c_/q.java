package glide.a_.c_;

import android.content.Context;
import android.graphics.Bitmap;
import com.LanSongSDK.box.LSOColorNative;
import com.LanSongSDK.box.LSOGreenMattingType;
import com.LanSongSDK.box.decoder.LSONativeShaderLib;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class q {
    public long a;

    /* renamed from: c, reason: collision with root package name */
    public int f526c;

    /* renamed from: d, reason: collision with root package name */
    public int f527d;

    /* renamed from: e, reason: collision with root package name */
    public s4 f528e;

    /* renamed from: f, reason: collision with root package name */
    public glide.a_.c_.o1.a f529f;
    public boolean b = false;
    public byte[] g = null;
    public int h = LSOColorNative.a();
    public LSOGreenMattingType i = LSOGreenMattingType.GREEN_MATTING;
    public AtomicBoolean j = new AtomicBoolean(false);
    public AtomicBoolean k = new AtomicBoolean(false);
    public int l = -1;
    public int m = -1;
    public Bitmap n = null;
    public Bitmap o = null;

    public q() {
        this.a = 0L;
        this.a = LSOColorNative.setupModel();
    }

    public int a() {
        return this.h;
    }

    public LSOGreenMattingType b() {
        return this.i;
    }

    public void c() {
        long j = this.a;
        if (j != 0) {
            LSOColorNative.releaseModelOnGPU(j);
            this.a = 0L;
        }
        s4 s4Var = this.f528e;
        if (s4Var != null) {
            s4Var.a();
            throw null;
        }
        glide.a_.c_.o1.a aVar = this.f529f;
        if (aVar != null) {
            aVar.a = -1;
        }
        int i = this.l;
        if (i != -1) {
            d1.f(i);
            this.l = -1;
        }
        int i2 = this.m;
        if (i2 != -1) {
            d1.f(i2);
            this.m = -1;
        }
    }

    public int d(Context context, int i, int i2, int i3) {
        if (!this.b) {
            this.b = true;
            LSOColorNative.setupModel2(this.a);
            l(this.i);
            if (LSONativeShaderLib.isLowGPU()) {
                e(false);
            }
        }
        this.f526c = i2;
        this.f527d = i3;
        synchronized (this) {
            if (this.j.get()) {
                this.j.set(false);
                Bitmap bitmap = this.n;
                if (bitmap != null) {
                    int width = (bitmap.getWidth() * this.n.getHeight()) << 2;
                    byte[] bArr = this.g;
                    if (bArr == null || bArr.length != width) {
                        this.g = new byte[width];
                    }
                    this.n.copyPixelsToBuffer(ByteBuffer.wrap(this.g));
                    this.l = d1.d(ByteBuffer.wrap(this.g), this.f526c, this.f527d, this.l);
                } else {
                    d1.f(this.l);
                    this.l = -1;
                }
                LSOColorNative.setHoldAreaTexId(this.a, this.l);
            }
            if (this.k.get()) {
                this.k.set(false);
                Bitmap bitmap2 = this.o;
                if (bitmap2 != null) {
                    int width2 = (bitmap2.getWidth() * this.o.getHeight()) << 2;
                    byte[] bArr2 = this.g;
                    if (bArr2 == null || bArr2.length != width2) {
                        this.g = new byte[width2];
                    }
                    this.o.copyPixelsToBuffer(ByteBuffer.wrap(this.g));
                    this.m = d1.d(ByteBuffer.wrap(this.g), this.f526c, this.f527d, this.l);
                } else {
                    d1.f(this.m);
                    this.m = -1;
                }
                LSOColorNative.setForceMattingAreaTexId(this.a, this.m);
            }
        }
        return LSOColorNative.mattingOneFrame(this.a, i2, i3, i);
    }

    public void e(boolean z) {
        LSOColorNative.setEdgeClipEnable(this.a, z);
    }

    public void f(float f2, float f3, float f4, float f5) {
        LSOColorNative.setMattingHoldRectPercent(this.a, f2, f3, f4, f5);
    }

    public void finalize() {
        super.finalize();
        s.f(q.class.getName() + " finalize...");
    }

    public void g(int i) {
        LSOColorNative.setMattingLevel(this.a, i);
        this.h = i;
    }

    public void h(float f2) {
        LSOColorNative.setBlueMinThreshold(this.a, f2);
    }

    public void i(float f2) {
        LSOColorNative.setGreenMaxThreshold(this.a, f2);
    }

    public void j(float f2) {
        LSOColorNative.setGreenMinThreshold(this.a, f2);
    }

    public void k(float f2) {
        LSOColorNative.setRedMinThreshold(this.a, f2);
    }

    public void l(LSOGreenMattingType lSOGreenMattingType) {
        this.i = lSOGreenMattingType;
        LSOColorNative.setGreenMattingType(this.a, lSOGreenMattingType.value());
        g(this.h);
    }

    public void m(int i, float f2) {
        LSOColorNative.setParam(this.a, i, f2);
    }
}
