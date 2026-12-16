package WV;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0 implements LC {
    public final Context a;
    public Context b;
    public CC c;
    public final LayoutInflater d;
    public KC e;
    public final int f;
    public ActionMenuView g;
    public B0 h;
    public boolean i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public final SparseBooleanArray o;
    public C2153x0 p;
    public C2153x0 q;
    public RunnableC2281z0 r;
    public C2217y0 s;
    public final C2217y0 t;

    public C0(Context context) {
        int i = YJ.a;
        this.a = context;
        this.d = LayoutInflater.from(context);
        this.f = i;
        this.o = new SparseBooleanArray();
        this.t = new C2217y0(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v4, types: [WV.MC] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final View a(EC ec, View view, ActionMenuView actionMenuView) {
        View view2;
        ActionMenuItemView actionMenuItemView;
        View view3 = ec.z;
        if (view3 != null) {
            view2 = view3;
        } else {
            view2 = null;
        }
        int i = 8;
        if (view2 == null || ((ec.y & 8) != 0 && view3 != null)) {
            if (view instanceof MC) {
                actionMenuItemView = (MC) view;
            } else {
                actionMenuItemView = (MC) this.d.inflate(this.f, (ViewGroup) actionMenuView, false);
            }
            actionMenuItemView.a(ec);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.l = this.g;
            if (this.s == null) {
                this.s = new C2217y0(this);
            }
            actionMenuItemView2.n = this.s;
            view2 = actionMenuItemView;
        }
        if (!ec.B) {
            i = 0;
        }
        view2.setVisibility(i);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof F0)) {
            view2.setLayoutParams(ActionMenuView.h(layoutParams));
        }
        return view2;
    }

    @Override // WV.LC
    public final void b(CC cc, boolean z) {
        f();
        C2153x0 c2153x0 = this.q;
        if (c2153x0 != null && c2153x0.b()) {
            c2153x0.i.dismiss();
        }
        KC kc = this.e;
        if (kc != null) {
            kc.b(cc, z);
        }
    }

    @Override // WV.LC
    public final boolean c() {
        int i;
        ArrayList arrayList;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C0 c0 = this;
        CC cc = c0.c;
        if (cc != null) {
            arrayList = cc.k();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i3 = c0.m;
        int i4 = c0.l;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = c0.g;
        int i5 = 0;
        boolean z5 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            EC ec = (EC) arrayList.get(i5);
            int i8 = ec.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z5 = true;
            }
            if (c0.n && ec.B) {
                i3 = 0;
            }
            i5++;
        }
        if (c0.i && (z5 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = c0.o;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            EC ec2 = (EC) arrayList.get(i10);
            int i12 = ec2.y;
            if ((i12 & 2) == i2) {
                z2 = z;
            } else {
                z2 = false;
            }
            int i13 = ec2.b;
            if (z2) {
                View a = c0.a(ec2, null, actionMenuView);
                a.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                ec2.d(z);
            } else if ((i12 & 1) == z) {
                boolean z6 = sparseBooleanArray.get(i13);
                if ((i9 > 0 || z6) && i4 > 0) {
                    z3 = z;
                } else {
                    z3 = false;
                }
                if (z3) {
                    View a2 = c0.a(ec2, null, actionMenuView);
                    a2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    if (i4 + i11 > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    z3 &= z4;
                }
                if (z3 && i13 != 0) {
                    sparseBooleanArray.put(i13, true);
                } else if (z6) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i10; i14++) {
                        EC ec3 = (EC) arrayList.get(i14);
                        if (ec3.b == i13) {
                            if ((ec3.x & 32) == 32) {
                                i9++;
                            }
                            ec3.d(false);
                        }
                    }
                }
                if (z3) {
                    i9--;
                }
                ec2.d(z3);
            } else {
                ec2.d(false);
                i10++;
                i2 = 2;
                c0 = this;
                z = true;
            }
            i10++;
            i2 = 2;
            c0 = this;
            z = true;
        }
        return z;
    }

    @Override // WV.LC
    public final boolean d(EC ec) {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.LC
    public final void e() {
        int i;
        EC ec;
        ActionMenuView actionMenuView = this.g;
        ArrayList arrayList = null;
        boolean z = false;
        if (actionMenuView != null) {
            CC cc = this.c;
            if (cc != null) {
                cc.i();
                ArrayList k = this.c.k();
                int size = k.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    EC ec2 = (EC) k.get(i2);
                    if ((ec2.x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i);
                        if (childAt instanceof MC) {
                            ec = ((MC) childAt).c();
                        } else {
                            ec = null;
                        }
                        View a = a(ec2, childAt, actionMenuView);
                        if (ec2 != ec) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup = (ViewGroup) a.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(a);
                            }
                            this.g.addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i) == this.h) {
                    i++;
                } else {
                    actionMenuView.removeViewAt(i);
                }
            }
        }
        this.g.requestLayout();
        CC cc2 = this.c;
        if (cc2 != null) {
            cc2.i();
            ArrayList arrayList2 = cc2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((EC) arrayList2.get(i3)).getClass();
            }
        }
        CC cc3 = this.c;
        if (cc3 != null) {
            cc3.i();
            arrayList = cc3.j;
        }
        if (this.i && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((EC) arrayList.get(0)).B;
            } else if (size3 > 0) {
                z = true;
            }
        }
        if (z) {
            if (this.h == null) {
                this.h = new B0(this, this.a);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.h.getParent();
            if (viewGroup2 != this.g) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.h);
                }
                ActionMenuView actionMenuView2 = this.g;
                B0 b0 = this.h;
                actionMenuView2.getClass();
                F0 g = ActionMenuView.g();
                g.a = true;
                actionMenuView2.addView(b0, g);
            }
        } else {
            B0 b02 = this.h;
            if (b02 != null) {
                ViewParent parent = b02.getParent();
                ActionMenuView actionMenuView3 = this.g;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.h);
                }
            }
        }
        this.g.getClass();
    }

    public final boolean f() {
        ActionMenuView actionMenuView;
        RunnableC2281z0 runnableC2281z0 = this.r;
        if (runnableC2281z0 != null && (actionMenuView = this.g) != null) {
            actionMenuView.removeCallbacks(runnableC2281z0);
            this.r = null;
            return true;
        }
        C2153x0 c2153x0 = this.p;
        if (c2153x0 != null) {
            if (c2153x0.b()) {
                c2153x0.i.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override // WV.LC
    public final boolean g(EC ec) {
        return false;
    }

    public final boolean h() {
        CC cc;
        if (this.i) {
            C2153x0 c2153x0 = this.p;
            if ((c2153x0 == null || !c2153x0.b()) && (cc = this.c) != null && this.g != null && this.r == null) {
                cc.i();
                if (!cc.j.isEmpty()) {
                    RunnableC2281z0 runnableC2281z0 = new RunnableC2281z0(this, new C2153x0(this, this.b, this.c, this.h));
                    this.r = runnableC2281z0;
                    this.g.post(runnableC2281z0);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // WV.LC
    public final boolean i(IR ir) {
        boolean z;
        if (ir.hasVisibleItems()) {
            IR ir2 = ir;
            while (true) {
                CC cc = ir2.v;
                if (cc == this.c) {
                    break;
                }
                ir2 = (IR) cc;
            }
            ActionMenuView actionMenuView = this.g;
            View view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = actionMenuView.getChildAt(i);
                    if ((childAt instanceof MC) && ((MC) childAt).c() == ir2.w) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                ir.w.getClass();
                int size = ir.f.size();
                int i2 = 0;
                while (true) {
                    if (i2 < size) {
                        MenuItem item = ir.getItem(i2);
                        if (item.isVisible() && item.getIcon() != null) {
                            z = true;
                            break;
                        }
                        i2++;
                    } else {
                        z = false;
                        break;
                    }
                }
                C2153x0 c2153x0 = new C2153x0(this, this.b, ir, view);
                this.q = c2153x0;
                c2153x0.g = z;
                FC fc = c2153x0.i;
                if (fc != null) {
                    fc.o(z);
                }
                C2153x0 c2153x02 = this.q;
                if (!c2153x02.b()) {
                    if (c2153x02.e != null) {
                        c2153x02.d(0, 0, false, false);
                    } else {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                }
                KC kc = this.e;
                if (kc != null) {
                    kc.c(ir);
                }
                return true;
            }
        }
        return false;
    }

    @Override // WV.LC
    public final void j(Context context, CC cc) {
        this.b = context;
        LayoutInflater.from(context);
        this.c = cc;
        Resources resources = context.getResources();
        if (!this.j) {
            this.i = true;
        }
        int i = 2;
        this.k = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i2 <= 600 && ((i2 <= 960 || i3 <= 720) && (i2 <= 720 || i3 <= 960))) {
            if (i2 < 500 && ((i2 <= 640 || i3 <= 480) && (i2 <= 480 || i3 <= 640))) {
                if (i2 >= 360) {
                    i = 3;
                }
            } else {
                i = 4;
            }
        } else {
            i = 5;
        }
        this.m = i;
        int i4 = this.k;
        if (this.i) {
            if (this.h == null) {
                this.h = new B0(this, this.a);
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.h.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.h.getMeasuredWidth();
        } else {
            this.h = null;
        }
        this.l = i4;
        float f = resources.getDisplayMetrics().density;
    }

    @Override // WV.LC
    public final void k(KC kc) {
        throw null;
    }
}
