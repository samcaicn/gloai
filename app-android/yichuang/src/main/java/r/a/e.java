package r.a;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.Objects;
import r.c.a;
import razerdp.basepopup.BasePopupHelper;
import razerdp.basepopup.BasePopupWindow;
import razerdp.util.log.PopupLog;

/* compiled from: PopupDecorViewProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class e extends ViewGroup implements a.b, ViewTreeObserver.OnGlobalLayoutListener {
    public f a;
    public BasePopupHelper b;
    public View c;
    public int d;
    public Rect e;

    /* renamed from: f, reason: collision with root package name */
    public Rect f614f;

    /* renamed from: g, reason: collision with root package name */
    public int f615g;

    /* renamed from: h, reason: collision with root package name */
    public int f616h;

    /* renamed from: i, reason: collision with root package name */
    public int f617i;

    /* renamed from: j, reason: collision with root package name */
    public int f618j;

    /* renamed from: k, reason: collision with root package name */
    public int[] f619k;

    /* renamed from: l, reason: collision with root package name */
    public Rect f620l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f621m;

    /* renamed from: n, reason: collision with root package name */
    public int f622n;

    /* renamed from: o, reason: collision with root package name */
    public View.OnClickListener f623o;

    /* compiled from: PopupDecorViewProxy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class a implements View.OnClickListener {
        public a(e eVar) {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }

    /* compiled from: PopupDecorViewProxy.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.i();
        }
    }

    public e(Context context) {
        super(context);
        this.d = 0;
        this.e = new Rect();
        this.f614f = new Rect();
        this.f619k = new int[2];
        this.f620l = new Rect();
        this.f621m = false;
        this.f622n = 0;
        this.f623o = new a(this);
    }

    @Override // r.c.a.b
    public void a(Rect rect, boolean z) {
        int i2;
        if (!this.b.Q() || this.b.R()) {
            int i3 = 0;
            if (((this.b.c & 524288) != 0) || (r.c.b.b() != 2 && (this.b.G() == 32 || this.b.G() == 16))) {
                View view = null;
                BasePopupHelper basePopupHelper = this.b;
                if ((basePopupHelper.c & 32768) != 0 && (i2 = basePopupHelper.G) != 0) {
                    view = this.c.findViewById(i2);
                }
                int i4 = this.b.c;
                if ((65536 & i4) != 0 || view == null) {
                    view = this.c;
                }
                boolean z2 = (i4 & 262144) != 0;
                view.getLocationOnScreen(this.f619k);
                int height = this.f619k[1] + view.getHeight();
                if (z && rect.height() > 0) {
                    int i5 = rect.top;
                    int i6 = i5 - height;
                    if (height > i5 || (this.b.c & 131072) == 0 || !this.f620l.isEmpty()) {
                        i3 = i6;
                    }
                }
                if (z2) {
                    b(this.c, z, i3);
                } else {
                    View view2 = this.c;
                    view2.setTranslationY(z ? view2.getTranslationY() + i3 : 0.0f);
                }
                if (z) {
                    this.f620l.set(rect);
                } else {
                    this.f620l.setEmpty();
                }
            }
        }
    }

    public final void b(View view, boolean z, int i2) {
        view.animate().cancel();
        if (z) {
            view.animate().translationYBy(i2).setDuration(300L).start();
        } else {
            view.animate().translationY(0.0f).setDuration(200L).start();
        }
    }

    public void c(boolean z) {
        BasePopupHelper basePopupHelper = this.b;
        if (basePopupHelper != null) {
            basePopupHelper.z = null;
        }
        f fVar = this.a;
        if (fVar != null) {
            fVar.d(z);
        }
        View view = this.c;
        if (view != null) {
            view.setOnClickListener(null);
        }
        this.f621m = false;
        this.f622n = 0;
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.b = null;
        this.c = null;
    }

    public final View d(View view) {
        if (view == null) {
            return null;
        }
        if (!(view instanceof ViewGroup)) {
            return view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getChildCount() <= 0) {
            return view;
        }
        while (!f(view)) {
            view = viewGroup.getChildAt(0);
            if (!(view instanceof ViewGroup)) {
                break;
            }
            viewGroup = (ViewGroup) view;
        }
        return view;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        KeyEvent.DispatcherState keyDispatcherState;
        BasePopupHelper basePopupHelper = this.b;
        if (basePopupHelper != null && basePopupHelper.Z(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 4) {
            if (getKeyDispatcherState() == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                if (keyDispatcherState2 != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                }
                return true;
            }
            if (keyEvent.getAction() == 1 && (keyDispatcherState = getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled() && this.b != null) {
                PopupLog.h("PopupDecorViewProxy", "dispatchKeyEvent: >>> onBackPressed");
                return this.b.X();
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void e(BasePopupHelper basePopupHelper) {
        this.b = basePopupHelper;
        basePopupHelper.z = this;
        setClipChildren(basePopupHelper.N());
        this.a = new f(getContext(), this.b);
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        addViewInLayout(this.a, -1, new ViewGroup.LayoutParams(-1, -1));
        this.d = 0;
    }

    public final boolean f(View view) {
        return (r.c.b.e(view) || r.c.b.d(view) || r.c.b.f(view)) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x00c4, code lost:
    
        if (r4 != false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00c6, code lost:
    
        r9 = r9 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x00cf, code lost:
    
        if (r4 != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0082, code lost:
    
        if (r4 != false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0084, code lost:
    
        r2 = r2 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x008d, code lost:
    
        if (r4 != false) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x020e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d8  */
    @android.annotation.SuppressLint({"RtlHardcoded"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(int r28, int r29, int r30, int r31) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r.a.e.g(int, int, int, int):void");
    }

    public final void h(View view, int i2, int i3) {
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, 0, layoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, 0, layoutParams.height);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        int size2 = View.MeasureSpec.getSize(childMeasureSpec2);
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int mode2 = View.MeasureSpec.getMode(childMeasureSpec2);
        int C = this.b.C();
        boolean z = this.b.t() == BasePopupWindow.GravityMode.ALIGN_TO_ANCHOR_SIDE;
        if (this.b.T()) {
            Rect o2 = this.b.o();
            int i4 = o2.left;
            int i5 = o2.top;
            int i6 = o2.right;
            int i7 = size - i6;
            int i8 = o2.bottom;
            int i9 = size2 - i8;
            if (z) {
                i4 = size - i4;
                i5 = size2 - i5;
            } else {
                i6 = i7;
                i8 = i9;
            }
            int i10 = C & 7;
            if (i10 == 3) {
                if (layoutParams.width == -1) {
                    size = i4;
                }
                if (this.b.O()) {
                    size = Math.min(size, i4);
                }
            } else if (i10 == 5) {
                if (layoutParams.width == -1) {
                    size = i6;
                }
                if (this.b.O()) {
                    size = Math.min(size, i6);
                }
            }
            int i11 = C & 112;
            if (i11 == 48) {
                if (layoutParams.height == -1) {
                    size2 = i5;
                }
                if (this.b.O()) {
                    size2 = Math.min(size2, i5);
                }
            } else if (i11 == 80) {
                if (layoutParams.height == -1) {
                    size2 = i8;
                }
                if (this.b.O()) {
                    size2 = Math.min(size2, i8);
                }
            }
        }
        if (this.b.y() > 0 && size < this.b.y()) {
            size = this.b.y();
        }
        if (this.b.w() > 0 && size > this.b.w()) {
            size = this.b.w();
        }
        if (this.b.x() > 0 && size2 < this.b.x()) {
            size2 = this.b.x();
        }
        if (this.b.v() > 0 && size2 > this.b.v()) {
            size2 = this.b.v();
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(size, mode), View.MeasureSpec.makeMeasureSpec(size2, mode2));
    }

    public void i() {
        BasePopupHelper basePopupHelper = this.b;
        if (basePopupHelper != null) {
            basePopupHelper.f0();
        }
        f fVar = this.a;
        if (fVar != null) {
            fVar.i();
        }
        requestLayout();
    }

    public void j(View view, WindowManager.LayoutParams layoutParams) {
        Objects.requireNonNull(view, "contentView不能为空");
        if (view.getParent() != null) {
            return;
        }
        int childCount = getChildCount();
        if (childCount >= 2) {
            removeViewsInLayout(1, childCount - 1);
        }
        this.c = view;
        view.setOnClickListener(this.f623o);
        WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
        layoutParams2.copyFrom(layoutParams);
        layoutParams2.x = 0;
        layoutParams2.y = 0;
        View d = d(view);
        if (d != null) {
            ViewGroup.LayoutParams layoutParams3 = d.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new FrameLayout.LayoutParams(this.b.u());
            } else {
                layoutParams3.width = this.b.u().width;
                layoutParams3.height = this.b.u().height;
                if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
                    marginLayoutParams.leftMargin = this.b.u().leftMargin;
                    marginLayoutParams.topMargin = this.b.u().topMargin;
                    marginLayoutParams.rightMargin = this.b.u().rightMargin;
                    marginLayoutParams.bottomMargin = this.b.u().bottomMargin;
                }
            }
            View view2 = (View) d.getParent();
            if (r.c.b.d(view2)) {
                ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
                if (layoutParams4 == null) {
                    layoutParams4 = new ViewGroup.LayoutParams(layoutParams3);
                } else {
                    layoutParams4.width = layoutParams3.width;
                    layoutParams4.height = layoutParams3.height;
                }
                view2.setLayoutParams(layoutParams4);
            }
            d.setLayoutParams(layoutParams3);
            if (d.isFocusable()) {
                if (d instanceof ViewGroup) {
                    ((ViewGroup) d).setDescendantFocusability(262144);
                }
                r.c.b.g(d);
            }
            if (this.b.L()) {
                View view3 = this.b.y;
                if (view3 == null) {
                    view3 = d.findFocus();
                }
                if (view3 != null) {
                    d = view3;
                }
                r.c.a.d(d, 350L);
            }
        }
        layoutParams2.width = this.b.u().width;
        layoutParams2.height = this.b.u().height;
        this.f615g = this.b.u().leftMargin;
        this.f616h = this.b.u().topMargin;
        this.f617i = this.b.u().rightMargin;
        this.f618j = this.b.u().bottomMargin;
        addView(view, layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        f fVar = this.a;
        if (fVar != null) {
            fVar.g(-2L);
        }
        BasePopupHelper basePopupHelper = this.b;
        if (basePopupHelper != null) {
            basePopupHelper.V();
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        (getContext() instanceof Activity ? ((Activity) getContext()).getWindow().getDecorView() : this).post(new b());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c(true);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (this.d != 0 && this.b.K() && this.f621m) {
            BasePopupHelper basePopupHelper = this.b;
            basePopupHelper.W(basePopupHelper.f635o, this.d);
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.b;
        if (basePopupHelper != null && basePopupHelper.a0(motionEvent)) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        PopupLog.h("onLayout", Boolean.valueOf(z), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        this.d = 0;
        g(i2, i3, i4, i5);
        int i6 = this.f622n + 1;
        this.f622n = i6;
        if (i6 >= 2) {
            this.f621m = true;
            this.f622n = 0;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        PopupLog.h("onMeasure", Integer.valueOf(View.MeasureSpec.getSize(i2)), Integer.valueOf(View.MeasureSpec.getSize(i3)));
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt == this.a) {
                measureChild(childAt, i2, i3);
            } else {
                h(childAt, i2, i3);
            }
        }
        setMeasuredDimension(i2, i3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        BasePopupHelper basePopupHelper = this.b;
        if (basePopupHelper != null && basePopupHelper.e0(motionEvent)) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0 && (x < 0 || x >= getWidth() || y < 0 || y >= getHeight())) {
            if (this.b != null) {
                PopupLog.h("PopupDecorViewProxy", "onTouchEvent:[ACTION_DOWN] >>> onOutSideTouch");
                return this.b.b0();
            }
        } else if (motionEvent.getAction() == 4 && this.b != null) {
            PopupLog.h("PopupDecorViewProxy", "onTouchEvent:[ACTION_OUTSIDE] >>> onOutSideTouch");
            return this.b.b0();
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public e(Context context, BasePopupHelper basePopupHelper) {
        this(context);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
        e(basePopupHelper);
    }
}
