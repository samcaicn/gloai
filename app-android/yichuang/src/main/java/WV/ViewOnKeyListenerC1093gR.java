package WV;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gR, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnKeyListenerC1093gR extends FC implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public static final int u = YJ.h;
    public final Context b;
    public final CC c;
    public final BC d;
    public final boolean e;
    public final int f;
    public final int g;
    public final JC h;
    public GC k;
    public View l;
    public View m;
    public KC n;
    public ViewTreeObserver o;
    public boolean p;
    public boolean q;
    public int r;
    public boolean t;
    public final ViewTreeObserverOnGlobalLayoutListenerC0963eR i = new ViewTreeObserverOnGlobalLayoutListenerC0963eR(this);
    public final ViewOnAttachStateChangeListenerC1028fR j = new ViewOnAttachStateChangeListenerC1028fR(this);
    public int s = 0;

    public ViewOnKeyListenerC1093gR(int i, CC cc, Context context, View view, boolean z) {
        this.b = context;
        this.c = cc;
        this.e = z;
        this.d = new BC(cc, LayoutInflater.from(context), z, u);
        this.g = i;
        Resources resources = context.getResources();
        this.f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(UJ.b));
        this.l = view;
        this.h = new JC(context, i);
        cc.b(this, context);
    }

    @Override // WV.InterfaceC1412lP
    public final void a() {
        View view;
        boolean z;
        Rect rect;
        if (f()) {
            return;
        }
        if (!this.p && (view = this.l) != null) {
            this.m = view;
            JC jc = this.h;
            jc.v.setOnDismissListener(this);
            jc.m = this;
            jc.u = true;
            jc.v.setFocusable(true);
            View view2 = this.m;
            if (this.o == null) {
                z = true;
            } else {
                z = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.o = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.i);
            }
            view2.addOnAttachStateChangeListener(this.j);
            jc.l = view2;
            jc.j = this.s;
            boolean z2 = this.q;
            Context context = this.b;
            BC bc = this.d;
            if (!z2) {
                this.r = FC.m(bc, context, this.f);
                this.q = true;
            }
            int i = this.r;
            Drawable background = jc.v.getBackground();
            if (background != null) {
                Rect rect2 = jc.s;
                background.getPadding(rect2);
                jc.d = rect2.left + rect2.right + i;
            } else {
                jc.d = i;
            }
            jc.v.setInputMethodMode(2);
            Rect rect3 = this.a;
            if (rect3 != null) {
                rect = new Rect(rect3);
            } else {
                rect = null;
            }
            jc.t = rect;
            jc.a();
            IC ic = jc.c;
            ic.setOnKeyListener(this);
            if (this.t) {
                CC cc = this.c;
                if (cc.l != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(YJ.g, (ViewGroup) ic, false);
                    TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                    if (textView != null) {
                        textView.setText(cc.l);
                    }
                    frameLayout.setEnabled(false);
                    ic.addHeaderView(frameLayout, null, false);
                }
            }
            jc.b(bc);
            jc.a();
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // WV.LC
    public final void b(CC cc, boolean z) {
        if (cc == this.c) {
            dismiss();
            KC kc = this.n;
            if (kc != null) {
                kc.b(cc, z);
            }
        }
    }

    @Override // WV.LC
    public final boolean c() {
        return false;
    }

    @Override // WV.InterfaceC1412lP
    public final void dismiss() {
        if (f()) {
            this.h.dismiss();
        }
    }

    @Override // WV.LC
    public final void e() {
        this.q = false;
        BC bc = this.d;
        if (bc != null) {
            bc.notifyDataSetChanged();
        }
    }

    @Override // WV.InterfaceC1412lP
    public final boolean f() {
        if (!this.p && this.h.v.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // WV.InterfaceC1412lP
    public final IC h() {
        return this.h.c;
    }

    @Override // WV.LC
    public final boolean i(IR ir) {
        int i;
        if (ir.hasVisibleItems()) {
            HC hc = new HC(this.g, ir, this.b, this.m, this.e);
            KC kc = this.n;
            hc.h = kc;
            FC fc = hc.i;
            if (fc != null) {
                fc.k(kc);
            }
            boolean u2 = FC.u(ir);
            hc.g = u2;
            FC fc2 = hc.i;
            if (fc2 != null) {
                fc2.o(u2);
            }
            hc.j = this.k;
            this.k = null;
            this.c.c(false);
            JC jc = this.h;
            int i2 = jc.e;
            if (!jc.g) {
                i = 0;
            } else {
                i = jc.f;
            }
            if ((Gravity.getAbsoluteGravity(this.s, this.l.getLayoutDirection()) & 7) == 5) {
                i2 += this.l.getWidth();
            }
            if (!hc.b()) {
                if (hc.e != null) {
                    hc.d(i2, i, true, true);
                }
            }
            KC kc2 = this.n;
            if (kc2 != null) {
                kc2.c(ir);
            }
            return true;
        }
        return false;
    }

    @Override // WV.LC
    public final void k(KC kc) {
        this.n = kc;
    }

    @Override // WV.FC
    public final void n(View view) {
        this.l = view;
    }

    @Override // WV.FC
    public final void o(boolean z) {
        this.d.c = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.p = true;
        this.c.c(true);
        ViewTreeObserver viewTreeObserver = this.o;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.o = this.m.getViewTreeObserver();
            }
            this.o.removeGlobalOnLayoutListener(this.i);
            this.o = null;
        }
        this.m.removeOnAttachStateChangeListener(this.j);
        GC gc = this.k;
        if (gc != null) {
            gc.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // WV.FC
    public final void p(int i) {
        this.s = i;
    }

    @Override // WV.FC
    public final void q(int i) {
        this.h.e = i;
    }

    @Override // WV.FC
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.k = (GC) onDismissListener;
    }

    @Override // WV.FC
    public final void s(boolean z) {
        this.t = z;
    }

    @Override // WV.FC
    public final void t(int i) {
        JC jc = this.h;
        jc.f = i;
        jc.g = true;
    }

    @Override // WV.FC
    public final void l(CC cc) {
    }
}
