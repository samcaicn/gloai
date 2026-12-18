package glide.b_.a.v;

import android.view.Choreographer;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.faceunity.param.MakeupParamHelper;

/* compiled from: LottieValueAnimator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e extends a implements Choreographer.FrameCallback {

    @Nullable
    public glide.b_.a.d j;

    /* renamed from: c, reason: collision with root package name */
    public float f771c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public boolean f772d = false;

    /* renamed from: e, reason: collision with root package name */
    public long f773e = 0;

    /* renamed from: f, reason: collision with root package name */
    public float f774f = 0.0f;
    public int g = 0;
    public float h = -2.14748365E9f;
    public float i = 2.14748365E9f;

    @VisibleForTesting
    public boolean k = false;

    public void A(int i) {
        z(i, (int) this.i);
    }

    public void B(float f2) {
        this.f771c = f2;
    }

    public final void C() {
        if (this.j == null) {
            return;
        }
        float f2 = this.f774f;
        if (f2 < this.h || f2 > this.i) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.h), Float.valueOf(this.i), Float.valueOf(this.f774f)));
        }
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    @MainThread
    public void cancel() {
        b();
        s();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        r();
        if (this.j == null || !isRunning()) {
            return;
        }
        glide.b_.a.c.a("LottieValueAnimator#doFrame");
        long j2 = this.f773e;
        float k = ((float) (j2 != 0 ? j - j2 : 0L)) / k();
        float f2 = this.f774f;
        if (o()) {
            k = -k;
        }
        float f3 = f2 + k;
        this.f774f = f3;
        boolean z = !g.d(f3, m(), l());
        this.f774f = g.b(this.f774f, m(), l());
        this.f773e = j;
        f();
        if (z) {
            if (getRepeatCount() != -1 && this.g >= getRepeatCount()) {
                this.f774f = this.f771c < 0.0f ? m() : l();
                s();
                c(o());
            } else {
                d();
                this.g++;
                if (getRepeatMode() == 2) {
                    this.f772d = !this.f772d;
                    v();
                } else {
                    this.f774f = o() ? l() : m();
                }
                this.f773e = j;
            }
        }
        C();
        glide.b_.a.c.b("LottieValueAnimator#doFrame");
    }

    public void g() {
        this.j = null;
        this.h = -2.14748365E9f;
        this.i = 2.14748365E9f;
    }

    @Override // android.animation.ValueAnimator
    @FloatRange(from = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW, to = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_ONE_WORD)
    public float getAnimatedFraction() {
        float m;
        float l;
        float m2;
        if (this.j == null) {
            return 0.0f;
        }
        if (o()) {
            m = l() - this.f774f;
            l = l();
            m2 = m();
        } else {
            m = this.f774f - m();
            l = l();
            m2 = m();
        }
        return m / (l - m2);
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(i());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        if (this.j == null) {
            return 0L;
        }
        return r0.d();
    }

    @MainThread
    public void h() {
        s();
        c(o());
    }

    @FloatRange(from = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_WILLOW, to = MakeupParamHelper.MakeupParam.BROW_WARP_TYPE_ONE_WORD)
    public float i() {
        glide.b_.a.d dVar = this.j;
        if (dVar == null) {
            return 0.0f;
        }
        return (this.f774f - dVar.o()) / (this.j.f() - this.j.o());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.k;
    }

    public float j() {
        return this.f774f;
    }

    public final float k() {
        glide.b_.a.d dVar = this.j;
        if (dVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / dVar.h()) / Math.abs(this.f771c);
    }

    public float l() {
        glide.b_.a.d dVar = this.j;
        if (dVar == null) {
            return 0.0f;
        }
        float f2 = this.i;
        return f2 == 2.14748365E9f ? dVar.f() : f2;
    }

    public float m() {
        glide.b_.a.d dVar = this.j;
        if (dVar == null) {
            return 0.0f;
        }
        float f2 = this.h;
        return f2 == -2.14748365E9f ? dVar.o() : f2;
    }

    public float n() {
        return this.f771c;
    }

    public final boolean o() {
        return n() < 0.0f;
    }

    @MainThread
    public void p() {
        s();
    }

    @MainThread
    public void q() {
        this.k = true;
        e(o());
        x((int) (o() ? l() : m()));
        this.f773e = 0L;
        this.g = 0;
        r();
    }

    public void r() {
        if (isRunning()) {
            t(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @MainThread
    public void s() {
        t(true);
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i) {
        super.setRepeatMode(i);
        if (i == 2 || !this.f772d) {
            return;
        }
        this.f772d = false;
        v();
    }

    @MainThread
    public void t(boolean z) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z) {
            this.k = false;
        }
    }

    @MainThread
    public void u() {
        this.k = true;
        r();
        this.f773e = 0L;
        if (o() && j() == m()) {
            this.f774f = l();
        } else {
            if (o() || j() != l()) {
                return;
            }
            this.f774f = m();
        }
    }

    public void v() {
        B(-n());
    }

    public void w(glide.b_.a.d dVar) {
        boolean z = this.j == null;
        this.j = dVar;
        if (z) {
            z((int) Math.max(this.h, dVar.o()), (int) Math.min(this.i, dVar.f()));
        } else {
            z((int) dVar.o(), (int) dVar.f());
        }
        float f2 = this.f774f;
        this.f774f = 0.0f;
        x((int) f2);
    }

    public void x(float f2) {
        if (this.f774f == f2) {
            return;
        }
        this.f774f = g.b(f2, m(), l());
        this.f773e = 0L;
        f();
    }

    public void y(float f2) {
        z(this.h, f2);
    }

    public void z(float f2, float f3) {
        if (f2 <= f3) {
            glide.b_.a.d dVar = this.j;
            float o = dVar == null ? -3.4028235E38f : dVar.o();
            glide.b_.a.d dVar2 = this.j;
            float f4 = dVar2 == null ? Float.MAX_VALUE : dVar2.f();
            this.h = g.b(f2, o, f4);
            this.i = g.b(f3, o, f4);
            x((int) g.b(this.f774f, f2, f3));
            return;
        }
        throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f2), Float.valueOf(f3)));
    }
}
