package org.chromium.android_webview;

import J.N;
import WV.AI;
import WV.AbstractC1047fk;
import WV.BI;
import WV.C1403lG;
import WV.CI;
import WV.InterfaceC0982ek;
import WV.QY;
import WV.TY;
import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AnimationUtils;
import android.widget.PopupWindow;
import java.util.ArrayList;
import java.util.Collections;
import org.chromium.content.browser.GestureListenerManagerImpl;
import org.chromium.content_public.browser.WebContents;
import org.chromium.ui.base.WindowAndroid;
import org.chromium.ui.resources.HandleViewResources;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PopupTouchHandleDrawable extends View implements InterfaceC0982ek {
    public static final /* synthetic */ int G = 0;
    public boolean A;
    public final CI B;
    public boolean C;
    public BI D;
    public boolean E;
    public final C1403lG F;
    public final PopupWindow a;
    public final AI b;
    public WebContents c;
    public ViewGroup d;
    public QY e;
    public Drawable f;
    public final long g;
    public float h;
    public float i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public float n;
    public final int[] o;
    public int p;
    public float q;
    public BI r;
    public long s;
    public BI t;
    public long u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /* JADX WARN: Multi-variable type inference failed */
    public PopupTouchHandleDrawable(C1403lG c1403lG, WebContents webContents, ViewGroup viewGroup) {
        super(viewGroup.getContext());
        this.o = new int[2];
        this.p = 3;
        this.F = c1403lG;
        c1403lG.b(this);
        this.c = webContents;
        this.d = viewGroup;
        WindowAndroid O = webContents.O();
        this.q = O.c.f;
        PopupWindow popupWindow = new PopupWindow((Context) O.d.get(), (AttributeSet) null, R.attr.textSelectHandleWindowStyle);
        this.a = popupWindow;
        popupWindow.setSplitTouchEnabled(true);
        popupWindow.setClippingEnabled(false);
        popupWindow.setAnimationStyle(0);
        popupWindow.setWindowLayoutType(1002);
        popupWindow.setWidth(-2);
        popupWindow.setHeight(-2);
        this.n = 0.0f;
        this.v = false;
        setVisibility(4);
        this.x = viewGroup.hasWindowFocus();
        this.e = new QY(viewGroup);
        this.b = new AI(this);
        CI ci = new CI(this);
        this.B = ci;
        GestureListenerManagerImpl.c(this.c).a(ci, 2);
        this.g = N.JFO(0, 0.25f, this);
    }

    public static Drawable c(Context context, int i) {
        if (i != 0) {
            int[] iArr = HandleViewResources.b;
            if (i != 1) {
                if (i != 2) {
                    return HandleViewResources.b(context, iArr);
                }
                return HandleViewResources.b(context, HandleViewResources.c);
            }
            return HandleViewResources.b(context, iArr);
        }
        return HandleViewResources.b(context, HandleViewResources.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroy() {
        this.F.c(this);
        if (this.c == null) {
            return;
        }
        hide();
        GestureListenerManagerImpl c = GestureListenerManagerImpl.c(this.c);
        if (c != null) {
            C1403lG c1403lG = c.b;
            CI ci = this.B;
            boolean c2 = c1403lG.c(ci);
            if (c.j != 0 && c2) {
                c.d.remove(ci);
                c.i();
            }
        }
        this.c = null;
    }

    public final void b() {
        PopupWindow popupWindow = this.a;
        if (!popupWindow.isShowing()) {
            return;
        }
        m();
        if (getVisibility() == 0) {
            int i = this.j;
            float f = this.h;
            float f2 = this.q;
            popupWindow.update(i + ((int) (f * f2)), this.k + ((int) (this.i * f2)), getRight() - getLeft(), getBottom() - getTop());
        }
        invalidate();
    }

    public final boolean e() {
        if (this.z && this.v && this.x && !this.w && !this.y) {
            float f = this.h;
            float f2 = this.q;
            float[] fArr = {f * f2, this.i * f2};
            View view = this.d;
            while (view != null) {
                if (view != this.d) {
                    fArr[0] = fArr[0] - view.getScrollX();
                    fArr[1] = fArr[1] - view.getScrollY();
                }
                float intrinsicWidth = this.f.getIntrinsicWidth();
                float intrinsicHeight = this.f.getIntrinsicHeight();
                float f3 = fArr[0];
                if (intrinsicWidth + f3 >= 0.0f && fArr[1] + intrinsicHeight >= 0.0f && f3 <= view.getWidth() && fArr[1] <= view.getHeight()) {
                    if (!view.getMatrix().isIdentity()) {
                        view.getMatrix().mapPoints(fArr);
                    }
                    fArr[0] = fArr[0] + view.getLeft();
                    fArr[1] = fArr[1] + view.getTop();
                    Object parent = view.getParent();
                    if (parent instanceof View) {
                        view = (View) parent;
                    } else {
                        view = null;
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // WV.InterfaceC0982ek
    public final void f(float f) {
        if (this.q != f) {
            this.q = f;
            this.E = true;
        }
    }

    public final void g() {
        boolean z;
        if (this.a.isShowing()) {
            boolean e = e();
            if (getVisibility() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z == e) {
                return;
            }
            BI bi = this.r;
            if (bi != null) {
                removeCallbacks(bi);
            }
            if (e) {
                if (this.r == null) {
                    this.r = new BI(this, 1);
                }
                postOnAnimation(this.r);
                return;
            }
            m();
        }
    }

    public final float getOriginXDip() {
        return this.h;
    }

    public final float getOriginYDip() {
        return this.i;
    }

    public final float getVisibleHeightDip() {
        if (this.f == null) {
            return 0.0f;
        }
        return r0.getIntrinsicHeight() / this.q;
    }

    public final float getVisibleWidthDip() {
        if (this.f == null) {
            return 0.0f;
        }
        return r0.getIntrinsicWidth() / this.q;
    }

    public final void h() {
        if (this.D != null) {
            return;
        }
        BI bi = new BI(this, 0);
        this.D = bi;
        postOnAnimation(bi);
    }

    public final void hide() {
        this.u = 0L;
        i(false);
        this.n = 1.0f;
        PopupWindow popupWindow = this.a;
        if (popupWindow.isShowing()) {
            try {
                popupWindow.dismiss();
            } catch (IllegalArgumentException unused) {
            }
        }
        QY qy = this.e;
        ArrayList arrayList = qy.c;
        AI ai = this.b;
        if (arrayList.contains(ai)) {
            arrayList.remove(ai);
            if (arrayList.isEmpty()) {
                qy.a.getViewTreeObserver().removeOnPreDrawListener(qy.d);
            }
        }
    }

    public final void i(boolean z) {
        if (this.y == z) {
            return;
        }
        this.y = z;
        if (z) {
            if (this.t == null) {
                this.t = new BI(this, 2);
            }
            removeCallbacks(this.t);
            postDelayed(this.t, Math.max(0L, this.u - SystemClock.uptimeMillis()));
        } else {
            BI bi = this.t;
            if (bi != null) {
                removeCallbacks(bi);
            }
        }
        g();
    }

    public final void k() {
        this.E = false;
        if (this.f != null) {
            Drawable c = c(getContext(), this.p);
            this.f = c;
            if (c != null) {
                c.setAlpha((int) (this.n * 255.0f));
            }
            if (!isInLayout()) {
                TY.a(this, "PopupTouchHandleDrawable.updateDrawableAndRequestLayout");
            }
        }
    }

    public final void m() {
        int i;
        if (e()) {
            i = 0;
        } else {
            i = 4;
        }
        if (i == 0 && getVisibility() != 0 && !this.C) {
            this.C = true;
            h();
        } else {
            this.C = false;
            setVisibility(i);
        }
    }

    @Override // WV.InterfaceC0982ek
    public final void o(int i) {
        this.A = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z = true;
        g();
        WindowAndroid O = this.c.O();
        if (O != null) {
            AbstractC1047fk abstractC1047fk = O.c;
            abstractC1047fk.a.put(this, null);
            this.q = abstractC1047fk.f;
            k();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (this.E && this.q == getResources().getDisplayMetrics().density) {
            k();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        WindowAndroid O;
        super.onDetachedFromWindow();
        WebContents webContents = this.c;
        if (webContents != null && (O = webContents.O()) != null) {
            O.c.a.remove(this);
        }
        this.z = false;
        g();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        if (this.f != null) {
            if (!this.l && !this.m) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                canvas.save();
                float f2 = -1.0f;
                if (this.l) {
                    f = -1.0f;
                } else {
                    f = 1.0f;
                }
                if (!this.m) {
                    f2 = 1.0f;
                }
                canvas.scale(f, f2, getWidth() / 2.0f, getHeight() / 2.0f);
            }
            if (this.n != 1.0f) {
                float min = Math.min(1.0f, ((float) (AnimationUtils.currentAnimationTimeMillis() - this.s)) / 200.0f);
                this.n = min;
                this.f.setAlpha((int) (min * 255.0f));
                h();
            }
            this.f.setBounds(0, 0, getRight() - getLeft(), getBottom() - getTop());
            this.f.draw(canvas);
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Drawable drawable = this.f;
        if (drawable == null) {
            setMeasuredDimension(0, 0);
        } else {
            setMeasuredDimension(drawable.getIntrinsicWidth(), this.f.getIntrinsicHeight());
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, i, i2)));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.c == null) {
            return false;
        }
        this.d.getLocationOnScreen(this.o);
        float rawX = (motionEvent.getRawX() - motionEvent.getX()) - r2[0];
        float rawY = (motionEvent.getRawY() - motionEvent.getY()) - r2[1];
        MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        obtainNoHistory.offsetLocation(rawX, rawY);
        boolean c = this.c.I().c(obtainNoHistory, true);
        obtainNoHistory.recycle();
        return c;
    }

    public final void setOrientation(int i, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = false;
        if (this.p != i) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.l != z2 || this.m != z) {
            z4 = true;
        }
        this.p = i;
        this.l = z2;
        this.m = z;
        if (z3) {
            this.f = c(getContext(), this.p);
        }
        Drawable drawable = this.f;
        if (drawable != null) {
            drawable.setAlpha((int) (this.n * 255.0f));
        }
        if (!z3 && !z4) {
            return;
        }
        h();
    }

    public final void setOrigin(float f, float f2) {
        if (this.h != f || this.i != f2 || this.A) {
            this.h = f;
            this.i = f2;
            if (!this.v && !this.A) {
                return;
            }
            if (this.A) {
                this.A = false;
            }
            h();
        }
    }

    public final void setVisible(boolean z) {
        if (this.v == z) {
            return;
        }
        this.v = z;
        g();
    }

    public final void show() {
        if (this.c != null) {
            PopupWindow popupWindow = this.a;
            if (!popupWindow.isShowing()) {
                QY qy = this.e;
                qy.b();
                int i = qy.b[0];
                QY qy2 = this.e;
                qy2.b();
                int i2 = qy2.b[1];
                if (this.j != i || this.k != i2) {
                    this.j = i;
                    this.k = i2;
                    if (popupWindow.isShowing()) {
                        this.u = SystemClock.uptimeMillis() + 300;
                        i(true);
                    }
                }
                this.e.a(this.b);
                popupWindow.setContentView(this);
                try {
                    ViewGroup viewGroup = this.d;
                    int i3 = this.j;
                    float f = this.h;
                    float f2 = this.q;
                    popupWindow.showAtLocation(viewGroup, 0, i3 + ((int) (f * f2)), this.k + ((int) (this.i * f2)));
                } catch (WindowManager.BadTokenException unused) {
                    hide();
                }
            }
        }
    }
}
