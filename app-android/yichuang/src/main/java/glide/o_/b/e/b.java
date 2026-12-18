package glide.o_.b.e;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;

/* compiled from: SpringDraggable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class b extends glide.o_.b.e.a {
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public final int f343f;

    /* compiled from: SpringDraggable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;

        public a(float f2) {
            this.a = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.a);
        }
    }

    /* compiled from: SpringDraggable.java */
    /* renamed from: glide.o_.b.e.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class C0166b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;

        public C0166b(float f2) {
            this.a = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            b.this.f(this.a, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public b() {
        this(0);
    }

    public b(int i) {
        this.f343f = i;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("You cannot pass in directions other than horizontal or vertical");
        }
    }

    public final int h() {
        WindowManager c = c();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        c.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public final int i() {
        WindowManager c = c();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        c.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public final void j(float f2, float f3, float f4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f3);
        ofFloat.setDuration(500L);
        ofFloat.addUpdateListener(new a(f4));
        ofFloat.start();
    }

    public final void k(float f2, float f3, float f4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f4);
        ofFloat.setDuration(500L);
        ofFloat.addUpdateListener(new C0166b(f2));
        ofFloat.start();
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.d = motionEvent.getX();
            this.e = motionEvent.getY();
            return false;
        }
        if (action != 1) {
            if (action != 2) {
                return false;
            }
            f((motionEvent.getRawX() - b()) - this.d, (motionEvent.getRawY() - a()) - this.e);
            return false;
        }
        float rawX = motionEvent.getRawX() - b();
        float rawY = motionEvent.getRawY() - a();
        int i = this.f343f;
        if (i == 0) {
            float i2 = i();
            float f2 = rawX >= i2 / 2.0f ? i2 : 0.0f;
            float f3 = this.d;
            j(rawX - f3, f2 - f3, rawY - this.e);
        } else if (i == 1) {
            float h = h();
            k(rawX - this.d, rawY - this.e, rawY >= h / 2.0f ? h : 0.0f);
        }
        return d(this.d, motionEvent.getX(), this.e, motionEvent.getY());
    }
}
