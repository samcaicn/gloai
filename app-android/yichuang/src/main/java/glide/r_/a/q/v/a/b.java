package glide.r_.a.q.v.a;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.luxin.yichuang.view.langsong.tabView.ShootTabView;
import com.meicam.sdk.NvsMakeupEffectInfo;
import glide.w_.a.m.c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShootTabManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b {
    public float a;
    public ShootTabView d;
    public float e;
    public InterfaceC0208b g;
    public float b = 66.0f;
    public List<glide.r_.a.q.v.a.a> c = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public int f398f = 0;

    /* compiled from: ShootTabManager.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = b.this.e * ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b bVar = b.this;
            bVar.e -= floatValue;
            bVar.i(floatValue);
            b.this.d.invalidate();
        }
    }

    /* compiled from: ShootTabManager.java */
    /* renamed from: glide.r_.a.q.v.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface InterfaceC0208b {
        void a(int i, String str);
    }

    public b(float f2, float f3, ShootTabView shootTabView) {
        this.a = f2;
        this.d = shootTabView;
    }

    public void b(glide.r_.a.q.v.a.a aVar) {
        if (this.c.size() == 0) {
            aVar.d = true;
            this.c.add(aVar);
            return;
        }
        int i = 0;
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            i = (int) (i + this.c.get(i2).a.width() + this.b);
        }
        aVar.a.offset(i, c.i(1.0f));
        this.c.add(aVar);
    }

    public void c() {
        if (this.c.size() == 0) {
            return;
        }
        if (this.c.get(0).a.centerX() > this.a) {
            j(0);
            return;
        }
        if (this.c.get(r0.size() - 1).a.centerX() < this.a) {
            j(this.c.size() - 1);
            return;
        }
        if (this.c.get(0).a.centerX() < this.a) {
            if (this.c.get(r0.size() - 1).a.centerX() > this.a) {
                j(g());
                return;
            }
        }
        if (this.c.get(0).a.centerX() != this.a) {
            if (this.c.get(r0.size() - 1).a.centerX() == this.a) {
            }
        }
    }

    public void d() {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).d = false;
        }
    }

    public void e() {
        this.c.clear();
    }

    public int f(float f2, float f3) {
        for (int i = 0; i < this.c.size(); i++) {
            if (this.c.get(i).a.contains(f2, f3)) {
                return i;
            }
        }
        return -1;
    }

    public int g() {
        int i = -1;
        float f2 = Float.MAX_VALUE;
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            RectF rectF = this.c.get(i2).a;
            if (Math.abs(rectF.centerX() - this.a) < f2) {
                f2 = Math.abs(rectF.centerX() - this.a);
                i = i2;
            }
        }
        return i;
    }

    public List<glide.r_.a.q.v.a.a> h() {
        return this.c;
    }

    public void i(float f2) {
        for (int i = 0; i < this.c.size(); i++) {
            this.c.get(i).a.offset(f2, 0.0f);
        }
    }

    public void j(int i) {
        if (this.c.size() == 0) {
            return;
        }
        this.e = this.a - this.c.get(i).a.centerX();
        d();
        l(i);
        if (this.e == 0.0f) {
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(150L);
        ofFloat.addUpdateListener(new a());
        ofFloat.start();
    }

    public void k(InterfaceC0208b interfaceC0208b) {
        this.g = interfaceC0208b;
    }

    public void l(int i) {
        this.c.get(i).d = true;
        if (i != this.f398f) {
            InterfaceC0208b interfaceC0208b = this.g;
            if (interfaceC0208b != null) {
                interfaceC0208b.a(i, this.c.get(i).b);
            }
            this.f398f = i;
        }
    }

    public void m(Canvas canvas, Paint paint) {
        int i = c.i(3.0f);
        for (int i2 = 0; i2 < this.c.size(); i2++) {
            glide.r_.a.q.v.a.a aVar = this.c.get(i2);
            paint.setStrokeWidth(c.i(1.0f));
            if (aVar.d) {
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(1291845632);
                RectF rectF = aVar.a;
                float f2 = i;
                RectF rectF2 = new RectF(rectF.left - f2, rectF.top, rectF.right + f2, rectF.bottom);
                canvas.drawRoundRect(rectF2, c.i(14.0f), c.i(14.0f), paint);
                paint.setColor(-1);
                paint.setStyle(Paint.Style.STROKE);
                canvas.drawRoundRect(rectF2, c.i(14.0f), c.i(14.0f), paint);
                paint.setStyle(Paint.Style.FILL);
                paint.setColor(-1);
                canvas.drawText(aVar.b, aVar.a.left + c.i(10.0f), (aVar.a.bottom - aVar.c) - c.i(6.0f), paint);
            } else {
                paint.setStyle(Paint.Style.FILL);
                paint.setAlpha(NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL);
                paint.setColor(1291845632);
                RectF rectF3 = aVar.a;
                float f3 = i;
                canvas.drawRoundRect(new RectF(rectF3.left - f3, rectF3.top, rectF3.right + f3, rectF3.bottom), c.i(14.0f), c.i(14.0f), paint);
                paint.setColor(-1);
                paint.setAlpha(150);
                canvas.drawText(aVar.b, aVar.a.left + c.i(10.0f), (aVar.a.bottom - aVar.c) - c.i(6.0f), paint);
                paint.setAlpha(NvsMakeupEffectInfo.MAKEUP_EFFECT_CUSTOM_ENABLED_FLAG_ALL);
            }
        }
    }
}
