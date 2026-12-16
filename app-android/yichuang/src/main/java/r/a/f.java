package r.a;

import android.content.Context;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import r.a.b;
import razerdp.basepopup.BasePopupHelper;
import razerdp.blur.BlurImageView;
import razerdp.library.R;

/* compiled from: PopupMaskLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class f extends FrameLayout implements b.a {
    public BlurImageView a;
    public b b;
    public BasePopupHelper c;

    /* compiled from: PopupMaskLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (f.this.c.P()) {
                f.this.c.b0();
            }
        }
    }

    /* compiled from: PopupMaskLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public final class b {
        public View a;
        public BasePopupHelper b;

        public b(View view, BasePopupHelper basePopupHelper) {
            Animation loadAnimation;
            this.a = view;
            this.b = basePopupHelper;
            if ((view instanceof d) || !basePopupHelper.S() || (loadAnimation = AnimationUtils.loadAnimation(f.this.getContext(), R.anim.basepopup_fade_in)) == null) {
                return;
            }
            loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), this.b.f628h - 200));
            loadAnimation.setFillAfter(true);
            this.a.startAnimation(loadAnimation);
        }

        public void a() {
            View view = this.a;
            if (view != null) {
                f fVar = f.this;
                fVar.addViewInLayout(view, -1, fVar.generateDefaultLayoutParams());
            }
        }

        public void b(boolean z) {
            if (z) {
                this.a = null;
                this.b = null;
            }
        }

        public void c() {
            View view = this.a;
            if (view instanceof d) {
                ((d) view).b();
                this.a = null;
            } else {
                this.a = null;
            }
        }

        public void d() {
            BasePopupHelper basePopupHelper;
            Animation loadAnimation;
            View view = this.a;
            if (view instanceof d) {
                ((d) view).c();
                return;
            }
            if (view == null || (basePopupHelper = this.b) == null || !basePopupHelper.S() || (loadAnimation = AnimationUtils.loadAnimation(f.this.getContext(), R.anim.basepopup_fade_out)) == null) {
                return;
            }
            loadAnimation.setDuration(Math.max(loadAnimation.getDuration(), this.b.f629i - 200));
            loadAnimation.setFillAfter(true);
            this.a.startAnimation(loadAnimation);
        }

        public void e(int i2, int i3, int i4, int i5) {
            View view = this.a;
            if (view == null) {
                return;
            }
            view.layout(i2, i3, i4, i5);
        }

        public void f() {
            View view = this.a;
            if (view instanceof d) {
                ((d) view).e();
            }
        }
    }

    public f(Context context) {
        super(context);
    }

    @Override // r.a.b.a
    public void a(Message message) {
        if (message.what == 2) {
            f(message.arg1 == 1 ? -2L : 0L);
        }
    }

    public void d(boolean z) {
        BlurImageView blurImageView = this.a;
        if (blurImageView != null) {
            blurImageView.i();
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.b(z);
        }
        if (z) {
            this.c = null;
            this.b = null;
            this.a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.c;
        if (basePopupHelper != null && basePopupHelper.Q()) {
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            if (!this.c.R()) {
                obtain.offsetLocation(0.0f, r.c.b.c());
            }
            this.c.h(obtain);
            obtain.recycle();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void e(int r7, int r8, int r9, int r10, int r11) {
        /*
            r6 = this;
            int r0 = r6.getLeft()
            int r1 = r6.getTop()
            int r2 = r6.getRight()
            int r3 = r6.getBottom()
            r4 = r7 & 7
            r5 = 3
            if (r4 == r5) goto L23
            r5 = 5
            if (r4 == r5) goto L25
            r5 = 8388611(0x800003, float:1.1754948E-38)
            if (r4 == r5) goto L23
            r8 = 8388613(0x800005, float:1.175495E-38)
            if (r4 == r8) goto L25
            r8 = r0
        L23:
            r10 = r2
            goto L26
        L25:
            r8 = r0
        L26:
            r7 = r7 & 112(0x70, float:1.57E-43)
            r0 = 48
            if (r7 == r0) goto L31
            r9 = 80
            if (r7 == r9) goto L33
            r9 = r1
        L31:
            r11 = r3
            goto L34
        L33:
            r9 = r1
        L34:
            r.a.f$b r7 = r6.b
            if (r7 == 0) goto L3b
            r7.e(r8, r9, r10, r11)
        L3b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: r.a.f.e(int, int, int, int, int):void");
    }

    public void f(long j2) {
        BlurImageView blurImageView = this.a;
        if (blurImageView != null) {
            blurImageView.j(j2);
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.d();
        }
    }

    public void g(long j2) {
        BlurImageView blurImageView = this.a;
        if (blurImageView != null) {
            blurImageView.o(j2);
        }
    }

    public final void h(Context context, BasePopupHelper basePopupHelper) {
        this.c = basePopupHelper;
        setLayoutAnimation(null);
        if (basePopupHelper == null) {
            setBackgroundColor(0);
            return;
        }
        basePopupHelper.U(this, this);
        if (basePopupHelper.J()) {
            BlurImageView blurImageView = new BlurImageView(context);
            this.a = blurImageView;
            blurImageView.g(basePopupHelper.q());
            addViewInLayout(this.a, -1, generateDefaultLayoutParams());
        }
        if (basePopupHelper.p() != null) {
            this.b = new b(basePopupHelper.p(), basePopupHelper);
        } else if (!r.c.c.e(basePopupHelper.B())) {
            this.b = new b(d.a(context, basePopupHelper), basePopupHelper);
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.a();
        }
    }

    public void i() {
        BlurImageView blurImageView = this.a;
        if (blurImageView != null) {
            blurImageView.s();
        }
        b bVar = this.b;
        if (bVar != null) {
            bVar.f();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeAllViews();
        b bVar = this.b;
        if (bVar != null) {
            bVar.c();
            this.b = null;
        }
        BlurImageView blurImageView = this.a;
        if (blurImageView != null) {
            blurImageView.i();
            this.a = null;
        }
        BasePopupHelper basePopupHelper = this.c;
        if (basePopupHelper != null) {
            basePopupHelper.k0(this);
            this.c = null;
        }
    }

    public f(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        h(context, basePopupHelper);
        setOnClickListener(new a());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new FrameLayout.LayoutParams(-1, -1);
    }
}
