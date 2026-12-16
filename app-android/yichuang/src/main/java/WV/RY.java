package WV;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RY extends AbstractC1982uK implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    public final int[] c;
    public final View f;
    public ViewTreeObserver i;
    public boolean j;
    public final Rect d = new Rect();
    public final Rect e = new Rect();
    public int g = -1;
    public int h = -1;

    public RY(View view) {
        this.c = r0;
        this.f = view;
        int[] iArr = {-1, -1};
    }

    @Override // WV.AbstractC1982uK
    public final void a(ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1) {
        View view = this.f;
        view.addOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        this.i = viewTreeObserver;
        viewTreeObserver.addOnGlobalLayoutListener(this);
        this.i.addOnPreDrawListener(this);
        c(false);
        this.b = viewOnTouchListenerC1259j1;
    }

    @Override // WV.AbstractC1982uK
    public final void b() {
        this.f.removeOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = this.i;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            this.i.removeOnGlobalLayoutListener(this);
            this.i.removeOnPreDrawListener(this);
        }
        this.i = null;
        this.b = null;
    }

    public final void c(boolean z) {
        int paddingStart;
        int paddingEnd;
        int[] iArr = this.c;
        boolean z2 = false;
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = this.g;
        int i4 = this.h;
        View view = this.f;
        view.getLocationInWindow(iArr);
        iArr[0] = Math.max(iArr[0], 0);
        iArr[1] = Math.max(iArr[1], 0);
        this.g = view.getWidth();
        int height = view.getHeight();
        this.h = height;
        if (z || iArr[0] != i || iArr[1] != i2 || this.g != i3 || height != i4) {
            int i5 = iArr[0];
            Rect rect = this.a;
            rect.left = i5;
            rect.top = iArr[1];
            rect.right = view.getWidth() + i5;
            int height2 = view.getHeight() + rect.top;
            rect.bottom = height2;
            int i6 = rect.left;
            Rect rect2 = this.d;
            int i7 = i6 + rect2.left;
            rect.left = i7;
            int i8 = rect.top + rect2.top;
            rect.top = i8;
            int i9 = rect.right - rect2.right;
            rect.right = i9;
            int i10 = height2 - rect2.bottom;
            rect.bottom = i10;
            Rect rect3 = this.e;
            rect.left = i7 - rect3.left;
            rect.top = i8 - rect3.top;
            rect.right = i9 + rect3.right;
            rect.bottom = i10 + rect3.bottom;
            if (!this.j) {
                if (view.getLayoutDirection() == 1) {
                    z2 = true;
                }
                int i11 = rect.left;
                ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
                if (z2) {
                    paddingStart = view.getPaddingEnd();
                } else {
                    paddingStart = view.getPaddingStart();
                }
                rect.left = i11 + paddingStart;
                int i12 = rect.right;
                if (z2) {
                    paddingEnd = view.getPaddingStart();
                } else {
                    paddingEnd = view.getPaddingEnd();
                }
                rect.right = i12 - paddingEnd;
                rect.top = view.getPaddingTop() + rect.top;
                rect.bottom -= view.getPaddingBottom();
            }
            rect.right = Math.max(rect.left, rect.right);
            rect.bottom = Math.max(rect.top, rect.bottom);
            rect.right = Math.min(rect.right, view.getRootView().getWidth());
            rect.bottom = Math.min(rect.bottom, view.getRootView().getHeight());
            ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = this.b;
            if (viewOnTouchListenerC1259j1 != null) {
                viewOnTouchListenerC1259j1.e();
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1;
        if (!this.f.isShown() && (viewOnTouchListenerC1259j1 = this.b) != null) {
            viewOnTouchListenerC1259j1.f.dismiss();
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.f.isShown()) {
            ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = this.b;
            if (viewOnTouchListenerC1259j1 != null) {
                viewOnTouchListenerC1259j1.f.dismiss();
                return true;
            }
            return true;
        }
        c(false);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        ViewOnTouchListenerC1259j1 viewOnTouchListenerC1259j1 = this.b;
        if (viewOnTouchListenerC1259j1 != null) {
            viewOnTouchListenerC1259j1.f.dismiss();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
