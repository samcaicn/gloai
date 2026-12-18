package glide.a_.c_;

import android.opengl.GLES20;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e1 extends glide.a_.b_.c {

    /* renamed from: k, reason: collision with root package name */
    public boolean f75198k;

    /* renamed from: l, reason: collision with root package name */
    public String f75199l;

    /* renamed from: m, reason: collision with root package name */
    public String f75200m;

    /* renamed from: n, reason: collision with root package name */
    public float f75201n;

    /* renamed from: o, reason: collision with root package name */
    public AtomicBoolean f75202o;

    public e1(boolean z) {
        super(c5.f(16L, 8.0f), c5.e(16, 8.0f));
        this.f75198k = false;
        this.f75199l = null;
        this.f75200m = null;
        this.f75202o = new AtomicBoolean(false);
        this.f75199l = c5.f(16L, 8.0f);
        this.f75200m = c5.e(16, 8.0f);
        this.f75201n = 8.0f;
        this.f75198k = z;
    }

    @Override // glide.a_.b_.c
    public final void n(int i2, int i3) {
        super.n(i2, i3);
        int glGetUniformLocation = GLES20.glGetUniformLocation(c(), "texelWidthOffset");
        int glGetUniformLocation2 = GLES20.glGetUniformLocation(c(), "texelHeightOffset");
        if (this.f75198k) {
            q(glGetUniformLocation, 0.0f);
            q(glGetUniformLocation2, 1.0f / this.f75010f);
        } else {
            q(glGetUniformLocation, 1.0f / this.f75009e);
            q(glGetUniformLocation2, 0.0f);
        }
    }

    public final String t() {
        String str;
        synchronized (this) {
            str = this.f75199l;
        }
        return str;
    }

    public final void u(float f2) {
        synchronized (this) {
            if (Math.round(f2) != this.f75201n) {
                float round = Math.round(f2);
                this.f75201n = round;
                long b2 = c5.b(round);
                String f3 = c5.f(b2, this.f75201n);
                if (f3 != null) {
                    this.f75199l = f3;
                }
                String e2 = c5.e((int) b2, this.f75201n);
                if (e2 != null) {
                    this.f75200m = e2;
                }
                this.f75202o.set(true);
            }
        }
    }

    public final String v() {
        String str;
        synchronized (this) {
            str = this.f75200m;
        }
        return str;
    }
}
