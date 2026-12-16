package f.r.a.p;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.luxin.yichuang.R;

/* compiled from: MySpringDraggable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class y extends f.o.b.e.a {
    public float d;
    public float e;

    /* renamed from: f, reason: collision with root package name */
    public View f394f;
    public int g;

    /* compiled from: MySpringDraggable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;

        public a(float f2) {
            this.a = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            y.this.f(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.a);
        }
    }

    /* compiled from: MySpringDraggable.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class b implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float a;

        public b(float f2) {
            this.a = f2;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            y.this.f(this.a, ((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public y() {
        this(0);
    }

    public final View j(ViewGroup viewGroup, int i, int i2) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            Rect rect = new Rect();
            childAt.getHitRect(rect);
            if (rect.contains(i, i2)) {
                return childAt;
            }
        }
        return null;
    }

    public final int k() {
        WindowManager c = c();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        c.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public final int l() {
        WindowManager c = c();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        c.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public final void m(float f2, float f3, float f4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f3);
        ofFloat.setDuration(500L);
        ofFloat.addUpdateListener(new a(f4));
        ofFloat.start();
    }

    public final void n(float f2, float f3, float f4) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f3, f4);
        ofFloat.setDuration(500L);
        ofFloat.addUpdateListener(new b(f2));
        ofFloat.start();
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View view2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.d = motionEvent.getX();
            this.e = motionEvent.getY();
            this.f394f = j((ViewGroup) view, (int) motionEvent.getX(), (int) motionEvent.getY());
        } else {
            if (action == 1) {
                float rawX = motionEvent.getRawX() - b();
                float rawY = motionEvent.getRawY() - a();
                int i = this.g;
                if (i == 0) {
                    float l = l();
                    float f2 = rawX >= l / 2.0f ? l : 0.0f;
                    float f3 = this.d;
                    m(rawX - f3, f2 - f3, rawY - this.e);
                } else if (i == 1) {
                    float k = k();
                    n(rawX - this.d, rawY - this.e, rawY >= k / 2.0f ? k : 0.0f);
                }
                boolean d = d(this.d, motionEvent.getX(), this.e, motionEvent.getY());
                f.w.a.m.a.b("aabt", "isTouchMove:" + d);
                StringBuilder sb = new StringBuilder();
                sb.append("(touchTarget == null):");
                sb.append(this.f394f == null);
                f.w.a.m.a.b("aabt", sb.toString());
                if (!d && (view2 = this.f394f) != null) {
                    switch (view2.getId()) {
                        case R.id.tv_clean /* 2131364608 */:
                            o.s().m();
                            break;
                        case R.id.tv_clean_hide /* 2131364610 */:
                            o.s().n();
                            break;
                        case R.id.tv_hide /* 2131364874 */:
                            o.s().u();
                            break;
                        case R.id.tv_jx /* 2131364932 */:
                            o.s().p();
                            break;
                    }
                }
                return d;
            }
            if (action == 2) {
                f((motionEvent.getRawX() - b()) - this.d, (motionEvent.getRawY() - a()) - this.e);
            }
        }
        return false;
    }

    public y(int i) {
        this.g = i;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("You cannot pass in directions other than horizontal or vertical");
        }
    }
}
