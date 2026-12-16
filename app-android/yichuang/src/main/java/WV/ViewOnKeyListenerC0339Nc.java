package WV;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Nc, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ViewOnKeyListenerC0339Nc extends FC implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public static final int A = YJ.c;
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public View n;
    public View o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public boolean v;
    public KC w;
    public ViewTreeObserver x;
    public GC y;
    public boolean z;
    public final ArrayList g = new ArrayList();
    public final ArrayList h = new ArrayList();
    public final ViewTreeObserverOnGlobalLayoutListenerC0210Ic i = new ViewTreeObserverOnGlobalLayoutListenerC0210Ic(this);
    public final ViewOnAttachStateChangeListenerC0236Jc j = new ViewOnAttachStateChangeListenerC0236Jc(this);
    public final C0288Lc k = new C0288Lc(this);
    public int l = 0;
    public int m = 0;
    public boolean u = false;

    public ViewOnKeyListenerC0339Nc(Context context, View view, int i, boolean z) {
        this.b = context;
        this.n = view;
        this.d = i;
        this.e = z;
        this.p = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(UJ.b));
        this.f = new Handler();
    }

    @Override // WV.InterfaceC1412lP
    public final void a() {
        if (!f()) {
            ArrayList arrayList = this.g;
            int size = arrayList.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                v((CC) obj);
            }
            arrayList.clear();
            View view = this.n;
            this.o = view;
            if (view != null) {
                if (this.x == null) {
                    z = true;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.x = viewTreeObserver;
                if (z) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.i);
                }
                this.o.addOnAttachStateChangeListener(this.j);
            }
        }
    }

    @Override // WV.LC
    public final void b(CC cc, boolean z) {
        int i;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                if (cc == ((C0313Mc) arrayList.get(i2)).b) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 >= 0) {
            int i3 = i2 + 1;
            if (i3 < arrayList.size()) {
                ((C0313Mc) arrayList.get(i3)).b.c(false);
            }
            C0313Mc c0313Mc = (C0313Mc) arrayList.remove(i2);
            CopyOnWriteArrayList copyOnWriteArrayList = c0313Mc.b.r;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                LC lc = (LC) weakReference.get();
                if (lc == null || lc == this) {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            boolean z2 = this.z;
            JC jc = c0313Mc.a;
            if (z2) {
                jc.v.setExitTransition(null);
                jc.v.setAnimationStyle(0);
            }
            jc.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.p = ((C0313Mc) arrayList.get(size2 - 1)).c;
            } else {
                if (this.n.getLayoutDirection() == 1) {
                    i = 0;
                } else {
                    i = 1;
                }
                this.p = i;
            }
            if (size2 == 0) {
                dismiss();
                KC kc = this.w;
                if (kc != null) {
                    kc.b(cc, true);
                }
                ViewTreeObserver viewTreeObserver = this.x;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.x.removeGlobalOnLayoutListener(this.i);
                    }
                    this.x = null;
                }
                this.o.removeOnAttachStateChangeListener(this.j);
                this.y.onDismiss();
                return;
            }
            if (z) {
                ((C0313Mc) arrayList.get(0)).b.c(false);
            }
        }
    }

    @Override // WV.LC
    public final boolean c() {
        return false;
    }

    @Override // WV.InterfaceC1412lP
    public final void dismiss() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        if (size > 0) {
            C0313Mc[] c0313McArr = (C0313Mc[]) arrayList.toArray(new C0313Mc[size]);
            for (int i = size - 1; i >= 0; i--) {
                C0313Mc c0313Mc = c0313McArr[i];
                if (c0313Mc.a.v.isShowing()) {
                    c0313Mc.a.dismiss();
                }
            }
        }
    }

    @Override // WV.LC
    public final void e() {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((C0313Mc) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((BC) adapter).notifyDataSetChanged();
        }
    }

    @Override // WV.InterfaceC1412lP
    public final boolean f() {
        ArrayList arrayList = this.h;
        if (arrayList.size() <= 0 || !((C0313Mc) arrayList.get(0)).a.v.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // WV.InterfaceC1412lP
    public final IC h() {
        ArrayList arrayList = this.h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C0313Mc) arrayList.get(arrayList.size() - 1)).a.c;
    }

    @Override // WV.LC
    public final boolean i(IR ir) {
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0313Mc c0313Mc = (C0313Mc) obj;
            if (ir == c0313Mc.b) {
                c0313Mc.a.c.requestFocus();
                return true;
            }
        }
        if (!ir.hasVisibleItems()) {
            return false;
        }
        l(ir);
        KC kc = this.w;
        if (kc != null) {
            kc.c(ir);
        }
        return true;
    }

    @Override // WV.LC
    public final void k(KC kc) {
        this.w = kc;
    }

    @Override // WV.FC
    public final void l(CC cc) {
        cc.b(this, this.b);
        if (f()) {
            v(cc);
        } else {
            this.g.add(cc);
        }
    }

    @Override // WV.FC
    public final void n(View view) {
        if (this.n != view) {
            this.n = view;
            this.m = Gravity.getAbsoluteGravity(this.l, view.getLayoutDirection());
        }
    }

    @Override // WV.FC
    public final void o(boolean z) {
        this.u = z;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C0313Mc c0313Mc;
        ArrayList arrayList = this.h;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i < size) {
                c0313Mc = (C0313Mc) arrayList.get(i);
                if (!c0313Mc.a.v.isShowing()) {
                    break;
                } else {
                    i++;
                }
            } else {
                c0313Mc = null;
                break;
            }
        }
        if (c0313Mc != null) {
            c0313Mc.b.c(false);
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
        if (this.l != i) {
            this.l = i;
            this.m = Gravity.getAbsoluteGravity(i, this.n.getLayoutDirection());
        }
    }

    @Override // WV.FC
    public final void q(int i) {
        this.q = true;
        this.s = i;
    }

    @Override // WV.FC
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.y = (GC) onDismissListener;
    }

    @Override // WV.FC
    public final void s(boolean z) {
        this.v = z;
    }

    @Override // WV.FC
    public final void t(int i) {
        this.r = true;
        this.t = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x013b, code lost:
    
        if (((r8.getWidth() + r10[0]) + r5) > r11.right) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013d, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0140, code lost:
    
        r8 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0145, code lost:
    
        if ((r10[0] - r5) < 0) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(WV.CC r18) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.ViewOnKeyListenerC0339Nc.v(WV.CC):void");
    }
}
