package WV;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class JC implements InterfaceC1412lP {
    public final Context a;
    public ListAdapter b;
    public IC c;
    public int e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public C1384kz k;
    public View l;
    public FC m;
    public final Handler r;
    public Rect t;
    public boolean u;
    public final C0746b3 v;
    public C0288Lc w;
    public int d = -2;
    public int j = 0;
    public final RunnableC1320jz n = new RunnableC1320jz(this, 1);
    public final ViewOnTouchListenerC1512mz o = new ViewOnTouchListenerC1512mz(this);
    public final C1448lz p = new C1448lz(this);
    public final RunnableC1320jz q = new RunnableC1320jz(this, 0);
    public final Rect s = new Rect();

    /* JADX WARN: Type inference failed for: r1v8, types: [WV.b3, android.widget.PopupWindow] */
    public JC(Context context, int i) {
        Drawable drawable;
        int resourceId;
        this.a = context;
        this.r = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, AbstractC0892dK.K, i, 0);
        this.e = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.g = true;
        }
        obtainStyledAttributes.recycle();
        ?? popupWindow = new PopupWindow(context, (AttributeSet) null, i, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(null, AbstractC0892dK.P, i, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            popupWindow.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        if (obtainStyledAttributes2.hasValue(0) && (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) != 0) {
            drawable = AbstractC0810c3.b(context, resourceId);
        } else {
            drawable = obtainStyledAttributes2.getDrawable(0);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.v = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    @Override // WV.InterfaceC1412lP
    public final void a() {
        int i;
        boolean z;
        int makeMeasureSpec;
        IC ic;
        int i2;
        IC ic2 = this.c;
        C0746b3 c0746b3 = this.v;
        Context context = this.a;
        if (ic2 == null) {
            IC ic3 = new IC(context, !this.u);
            ic3.o = this;
            this.c = ic3;
            ic3.setAdapter(this.b);
            this.c.setOnItemClickListener(this.m);
            this.c.setFocusable(true);
            this.c.setFocusableInTouchMode(true);
            this.c.setOnItemSelectedListener(new C1255iz(this));
            this.c.setOnScrollListener(this.p);
            c0746b3.setContentView(this.c);
        }
        Drawable background = c0746b3.getBackground();
        Rect rect = this.s;
        int i3 = 0;
        if (background != null) {
            background.getPadding(rect);
            int i4 = rect.top;
            i = rect.bottom + i4;
            if (!this.g) {
                this.f = -i4;
            }
        } else {
            rect.setEmpty();
            i = 0;
        }
        if (c0746b3.getInputMethodMode() == 2) {
            z = true;
        } else {
            z = false;
        }
        int maxAvailableHeight = c0746b3.getMaxAvailableHeight(this.l, this.f, z);
        int i5 = this.d;
        if (i5 != -2) {
            if (i5 != -1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            }
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int a = this.c.a(makeMeasureSpec, maxAvailableHeight);
        if (a > 0) {
            i3 = this.c.getPaddingBottom() + this.c.getPaddingTop() + i;
        }
        int i6 = a + i3;
        this.v.getInputMethodMode();
        c0746b3.setWindowLayoutType(1002);
        if (c0746b3.isShowing()) {
            if (this.l.isAttachedToWindow()) {
                int i7 = this.d;
                if (i7 == -1) {
                    i7 = -1;
                } else if (i7 == -2) {
                    i7 = this.l.getWidth();
                }
                c0746b3.setOutsideTouchable(true);
                int i8 = i7;
                View view = this.l;
                int i9 = this.e;
                int i10 = i8;
                int i11 = this.f;
                if (i10 < 0) {
                    i10 = -1;
                }
                if (i6 < 0) {
                    i2 = -1;
                } else {
                    i2 = i6;
                }
                c0746b3.update(view, i9, i11, i10, i2);
                return;
            }
            return;
        }
        int i12 = this.d;
        if (i12 == -1) {
            i12 = -1;
        } else if (i12 == -2) {
            i12 = this.l.getWidth();
        }
        c0746b3.setWidth(i12);
        c0746b3.setHeight(i6);
        c0746b3.setIsClippedToScreen(true);
        c0746b3.setOutsideTouchable(true);
        c0746b3.setTouchInterceptor(this.o);
        if (this.i) {
            c0746b3.setOverlapAnchor(this.h);
        }
        c0746b3.setEpicenterBounds(this.t);
        c0746b3.showAsDropDown(this.l, this.e, this.f, this.j);
        this.c.setSelection(-1);
        if ((!this.u || this.c.isInTouchMode()) && (ic = this.c) != null) {
            ic.h = true;
            ic.requestLayout();
        }
        if (!this.u) {
            this.r.post(this.q);
        }
    }

    public final void b(ListAdapter listAdapter) {
        C1384kz c1384kz = this.k;
        if (c1384kz == null) {
            this.k = new C1384kz(this);
        } else {
            ListAdapter listAdapter2 = this.b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(c1384kz);
            }
        }
        this.b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.k);
        }
        IC ic = this.c;
        if (ic != null) {
            ic.setAdapter(this.b);
        }
    }

    @Override // WV.InterfaceC1412lP
    public final void dismiss() {
        C0746b3 c0746b3 = this.v;
        c0746b3.dismiss();
        c0746b3.setContentView(null);
        this.c = null;
        this.r.removeCallbacks(this.n);
    }

    @Override // WV.InterfaceC1412lP
    public final boolean f() {
        return this.v.isShowing();
    }

    @Override // WV.InterfaceC1412lP
    public final IC h() {
        return this.c;
    }
}
