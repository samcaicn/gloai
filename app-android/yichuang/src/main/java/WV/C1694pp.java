package WV;

import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.chromium.android_webview.devui.MainActivity;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.pp, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1694pp extends FrameLayout {
    public final ArrayList a;
    public final ArrayList b;
    public View.OnApplyWindowInsetsListener c;
    public boolean d;

    public C1694pp(Context context, AttributeSet attributeSet, C0301Lp c0301Lp) {
        super(context, attributeSet);
        View view;
        MainActivity mainActivity;
        String str;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.d = true;
        String classAttribute = attributeSet.getClassAttribute();
        int i = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0892dK.E, 0, 0);
        classAttribute = classAttribute == null ? obtainStyledAttributes.getString(0) : classAttribute;
        String string = obtainStyledAttributes.getString(1);
        obtainStyledAttributes.recycle();
        int id = getId();
        AbstractComponentCallbacksC1117gp A = c0301Lp.A(id);
        if (classAttribute != null && A == null) {
            if (id == -1) {
                if (string != null) {
                    str = " with tag ".concat(string);
                } else {
                    str = "";
                }
                throw new IllegalStateException(AbstractC1915tH.a("FragmentContainerView must have an android:id to add Fragment ", classAttribute, str));
            }
            C0067Cp E = c0301Lp.E();
            context.getClassLoader();
            AbstractComponentCallbacksC1117gp a = E.a(classAttribute);
            a.x = id;
            a.y = id;
            a.z = string;
            a.t = c0301Lp;
            C1374kp c1374kp = c0301Lp.w;
            a.u = c1374kp;
            a.F = true;
            if (c1374kp == null) {
                mainActivity = null;
            } else {
                mainActivity = c1374kp.a;
            }
            if (mainActivity != null) {
                a.F = true;
            }
            V9 v9 = new V9(c0301Lp);
            v9.o = true;
            a.G = this;
            a.p = true;
            v9.f(getId(), a, string, 1);
            if (!v9.g) {
                C0301Lp c0301Lp2 = v9.q;
                if (c0301Lp2.w != null && !c0301Lp2.f0J) {
                    c0301Lp2.x(true);
                    V9 v92 = c0301Lp2.h;
                    if (v92 != null) {
                        v92.r = false;
                        v92.d();
                        c0301Lp2.h.e(false, false);
                        c0301Lp2.h.a(c0301Lp2.L, c0301Lp2.M);
                        ArrayList arrayList = c0301Lp2.h.a;
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp = ((C0612Xp) obj).b;
                            if (abstractComponentCallbacksC1117gp != null) {
                                abstractComponentCallbacksC1117gp.m = false;
                            }
                        }
                        c0301Lp2.h = null;
                    }
                    v9.a(c0301Lp2.L, c0301Lp2.M);
                    c0301Lp2.b = true;
                    try {
                        c0301Lp2.P(c0301Lp2.L, c0301Lp2.M);
                        c0301Lp2.c();
                        c0301Lp2.Z();
                        if (c0301Lp2.K) {
                            c0301Lp2.K = false;
                            c0301Lp2.X();
                        }
                        c0301Lp2.c.b.values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        c0301Lp2.c();
                        throw th;
                    }
                }
            } else {
                throw new IllegalStateException("This transaction is already being added to the back stack");
            }
        }
        ArrayList d = c0301Lp.c.d();
        int size2 = d.size();
        while (i < size2) {
            Object obj2 = d.get(i);
            i++;
            C0482Sp c0482Sp = (C0482Sp) obj2;
            AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp2 = c0482Sp.c;
            if (abstractComponentCallbacksC1117gp2.y == getId() && (view = abstractComponentCallbacksC1117gp2.H) != null && view.getParent() == null) {
                abstractComponentCallbacksC1117gp2.G = this;
                c0482Sp.b();
                c0482Sp.k();
            }
        }
    }

    public final void a(View view) {
        if (this.b.contains(view)) {
            this.a.add(view);
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        AbstractComponentCallbacksC1117gp abstractComponentCallbacksC1117gp;
        Object tag = view.getTag(WJ.g0);
        if (tag instanceof AbstractComponentCallbacksC1117gp) {
            abstractComponentCallbacksC1117gp = (AbstractComponentCallbacksC1117gp) tag;
        } else {
            abstractComponentCallbacksC1117gp = null;
        }
        if (abstractComponentCallbacksC1117gp != null) {
            super.addView(view, i, layoutParams);
            return;
        }
        throw new IllegalStateException(("Views added to a FragmentContainerView must be associated with a Fragment. View " + view + " is not associated with a Fragment.").toString());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final WindowInsets dispatchApplyWindowInsets(WindowInsets windowInsets) {
        C0744b10 c0744b10;
        C0744b10 b = C0744b10.b(null, windowInsets);
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = this.c;
        if (onApplyWindowInsetsListener != null) {
            c0744b10 = C0744b10.b(null, onApplyWindowInsetsListener.onApplyWindowInsets(this, windowInsets));
        } else {
            ViewTreeObserverOnGlobalLayoutListenerC2188xY viewTreeObserverOnGlobalLayoutListenerC2188xY = AY.a;
            WindowInsets a = b.a();
            if (a != null && !a.equals(a)) {
                b = C0744b10.b(this, a);
            }
            c0744b10 = b;
        }
        if (!c0744b10.a.m()) {
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                AY.a(getChildAt(i), c0744b10);
            }
        }
        return windowInsets;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d) {
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                super.drawChild(canvas, (View) obj, getDrawingTime());
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (this.d) {
            ArrayList arrayList = this.a;
            if (!arrayList.isEmpty() && arrayList.contains(view)) {
                return false;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final void endViewTransition(View view) {
        this.b.remove(view);
        if (this.a.remove(view)) {
            this.d = true;
        }
        super.endViewTransition(view);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViewsInLayout() {
        int childCount = getChildCount();
        while (true) {
            childCount--;
            if (-1 < childCount) {
                a(getChildAt(childCount));
            } else {
                super.removeAllViewsInLayout();
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        a(view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViewAt(int i) {
        a(getChildAt(i));
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public final void removeViewInLayout(View view) {
        a(view);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public final void removeViews(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            a(getChildAt(i4));
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void removeViewsInLayout(int i, int i2) {
        int i3 = i + i2;
        for (int i4 = i; i4 < i3; i4++) {
            a(getChildAt(i4));
        }
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.ViewGroup
    public final void setLayoutTransition(LayoutTransition layoutTransition) {
        throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
    }

    @Override // android.view.View
    public final void setOnApplyWindowInsetsListener(View.OnApplyWindowInsetsListener onApplyWindowInsetsListener) {
        this.c = onApplyWindowInsetsListener;
    }

    @Override // android.view.ViewGroup
    public final void startViewTransition(View view) {
        if (view.getParent() == this) {
            this.b.add(view);
        }
        super.startViewTransition(view);
    }

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        return windowInsets;
    }
}
