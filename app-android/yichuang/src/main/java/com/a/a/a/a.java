package com.a.a.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.widget.ActivityChooserView;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import com.a.a.a.a_.b;
import com.a.a.a.a_.c;
import com.a.a.a.a_.d;
import com.a.a.a.a_.e;
import com.a.a.a.a_.f;
import com.a.a.a.a_.g;
import com.a.a.a.a_.h;
import com.a.a.a.a_.i;
import com.a.a.a.a_.j;
import com.byted.broadcast.lite.R;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SmartRefreshLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class a extends ViewGroup implements NestedScrollingParent, i {
    protected static com.a.a.a.a_.a aI;
    protected static b aJ;
    protected static c aK;
    protected static ViewGroup.MarginLayoutParams aL = new ViewGroup.MarginLayoutParams(-1, -1);
    protected boolean A;
    protected boolean B;
    protected boolean C;
    protected boolean D;
    protected boolean E;
    protected boolean F;
    protected boolean G;
    protected boolean H;
    protected boolean I;
    protected boolean J;
    protected boolean K;
    protected boolean L;
    protected boolean M;
    protected boolean N;
    protected boolean O;
    protected boolean P;
    protected boolean Q;
    protected boolean R;
    protected boolean S;
    protected boolean T;
    protected boolean U;
    protected boolean V;
    protected boolean W;

    /* renamed from: a, reason: collision with root package name */
    protected int f440a;
    protected com.a.a.a.b.b aA;
    protected long aB;
    protected int aC;
    protected int aD;
    protected boolean aE;
    protected boolean aF;
    protected boolean aG;
    protected boolean aH;
    protected boolean aM;
    protected MotionEvent aN;
    protected Runnable aO;
    protected ValueAnimator aP;
    protected com.a.a.a.g.d aa;
    protected com.a.a.a.g.b ab;
    protected com.a.a.a.g.c ac;
    protected j ad;
    protected int ae;
    protected boolean af;
    protected int[] ag;
    protected NestedScrollingChildHelper ah;
    protected NestedScrollingParentHelper ai;
    protected int aj;
    protected com.a.a.a.b.a ak;
    protected int al;
    protected com.a.a.a.b.a am;
    protected int an;
    protected int ao;
    protected float ap;
    protected float aq;
    protected float ar;
    protected float as;
    protected g at;
    protected g au;
    protected d av;
    protected Paint aw;
    protected Handler ax;
    protected h ay;
    protected com.a.a.a.b.b az;

    /* renamed from: b, reason: collision with root package name */
    protected int f441b;

    /* renamed from: c, reason: collision with root package name */
    protected int f442c;
    protected int d;
    protected int e;
    protected int f;
    protected int g;
    protected float h;
    protected float i;
    protected float j;
    protected float k;
    protected float l;
    protected char m;
    protected boolean n;
    protected boolean o;
    protected int p;
    protected int q;
    protected int r;
    protected int s;
    protected int t;
    protected int u;
    protected int v;
    protected Scroller w;
    protected VelocityTracker x;
    protected Interpolator y;
    protected int[] z;

    @Override // com.a.a.a.a_.i
    public ViewGroup getLayout() {
        return this;
    }

    public a(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 999
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.a_.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFinishInflate() {
        /*
            Method dump skipped, instructions count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.a_.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        g gVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.aG = true;
        if (!isInEditMode()) {
            if (this.at == null) {
                b bVar = aJ;
                if (bVar != null) {
                    a(bVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this));
                } else {
                    a(new com.a.a.a.d.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                }
            }
            if (this.au == null) {
                com.a.a.a.a_.a aVar = aI;
                if (aVar != null) {
                    a(aVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), this));
                } else {
                    boolean z2 = this.B;
                    a(new com.a.a.a.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")));
                    this.B = z2;
                }
            } else {
                if (!this.B && this.U) {
                    z = false;
                }
                this.B = z;
            }
            if (this.av == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    g gVar2 = this.at;
                    if ((gVar2 == null || childAt != gVar2.getView()) && ((gVar = this.au) == null || childAt != gVar.getView())) {
                        this.av = new com.a.a.a.e.a(childAt);
                    }
                }
            }
            if (this.av == null) {
                int a2 = com.a.a.a.h.b.a(20.0f);
                TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(ZeusTransformUtils.mapRes(R.string.srl_content_empty, "string", "srl_content_empty"));
                super.addView(textView, 0, new c(-1, -1));
                com.a.a.a.e.a aVar2 = new com.a.a.a.e.a(textView);
                this.av = aVar2;
                aVar2.a().setPadding(a2, a2, a2, a2);
            }
            View findViewById = findViewById(this.p);
            View findViewById2 = findViewById(this.q);
            this.av.a(this.ad);
            this.av.a(this.O);
            this.av.a(this.ay, findViewById, findViewById2);
            if (this.f441b != 0) {
                a(com.a.a.a.b.b.None);
                d dVar = this.av;
                this.f441b = 0;
                dVar.a(0, this.r, this.s);
            }
        }
        int[] iArr = this.z;
        if (iArr != null) {
            g gVar3 = this.at;
            if (gVar3 != null) {
                gVar3.setPrimaryColors(iArr);
            }
            g gVar4 = this.au;
            if (gVar4 != null) {
                gVar4.setPrimaryColors(this.z);
            }
        }
        d dVar2 = this.av;
        if (dVar2 != null) {
            super.bringChildToFront(dVar2.a());
        }
        g gVar5 = this.at;
        if (gVar5 != null && gVar5.getSpinnerStyle().h) {
            super.bringChildToFront(this.at.getView());
        }
        g gVar6 = this.au;
        if (gVar6 == null || !gVar6.getSpinnerStyle().h) {
            return;
        }
        super.bringChildToFront(this.au.getView());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = isInEditMode() && this.H;
        int childCount = super.getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt.getTag(ZeusTransformUtils.mapRes(R.string.srl_component_falsify, "string", "srl_component_falsify")) != childAt) {
                g gVar = this.at;
                if (gVar != null && gVar.getView() == childAt) {
                    View view = this.at.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite") : aL;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i9 = this.aj;
                    if (this.ak.m < com.a.a.a.b.a.g.m) {
                        if (layoutParams.height > 0) {
                            int i10 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            if (this.ak.a(com.a.a.a.b.a.e)) {
                                this.aj = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.ak = com.a.a.a.b.a.e;
                            }
                            i9 = i10;
                        } else if (layoutParams.height == -2 && (this.at.getSpinnerStyle() != com.a.a.a.b.c.e || !this.ak.n)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max && this.ak.a(com.a.a.a.b.a.f471c)) {
                                    this.aj = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                    this.ak = com.a.a.a.b.a.f471c;
                                }
                                i9 = -1;
                            }
                        }
                    }
                    if (this.at.getSpinnerStyle() == com.a.a.a.b.c.e) {
                        i9 = View.MeasureSpec.getSize(i2);
                        i6 = -1;
                        i5 = 0;
                    } else {
                        if (!this.at.getSpinnerStyle().i || z) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            i9 = Math.max(0, a(this.A) ? this.f441b : 0);
                        }
                        i6 = -1;
                    }
                    if (i9 != i6) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i9 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i5), 1073741824));
                    }
                    if (!this.ak.n) {
                        this.ak = this.ak.b();
                        g gVar2 = this.at;
                        h hVar = this.ay;
                        int i11 = this.aj;
                        gVar2.a(hVar, i11, (int) (this.ap * i11));
                    }
                    if (z && a(this.A)) {
                        i7 += view.getMeasuredHeight();
                    }
                }
                g gVar3 = this.au;
                if (gVar3 != null && gVar3.getView() == childAt) {
                    View view2 = this.au.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite") : aL;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i12 = this.al;
                    if (this.am.m < com.a.a.a.b.a.g.m) {
                        if (layoutParams2.height > 0) {
                            i12 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                            if (this.am.a(com.a.a.a.b.a.e)) {
                                this.al = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.am = com.a.a.a.b.a.e;
                            }
                        } else if (layoutParams2.height == -2 && (this.au.getSpinnerStyle() != com.a.a.a.b.c.e || !this.am.n)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2 && this.am.a(com.a.a.a.b.a.f471c)) {
                                    this.al = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                    this.am = com.a.a.a.b.a.f471c;
                                }
                                i12 = -1;
                            }
                        }
                    }
                    if (this.au.getSpinnerStyle() == com.a.a.a.b.c.e) {
                        i12 = View.MeasureSpec.getSize(i2);
                        i4 = -1;
                        i3 = 0;
                    } else {
                        if (!this.au.getSpinnerStyle().i || z) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            i12 = Math.max(0, a(this.B) ? -this.f441b : 0);
                        }
                        i4 = -1;
                    }
                    if (i12 != i4) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i12 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i3), 1073741824));
                    }
                    if (!this.am.n) {
                        this.am = this.am.b();
                        g gVar4 = this.au;
                        h hVar2 = this.ay;
                        int i13 = this.al;
                        gVar4.a(hVar2, i13, (int) (this.aq * i13));
                    }
                    if (z && a(this.B)) {
                        i7 += view2.getMeasuredHeight();
                    }
                }
                d dVar = this.av;
                if (dVar != null && dVar.a() == childAt) {
                    View a2 = this.av.a();
                    ViewGroup.LayoutParams layoutParams3 = a2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = ZeusTransformUtils.instanceOf(layoutParams3, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite") : aL;
                    a2.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((z && (this.at != null && a(this.A) && a(this.E, this.at))) ? this.aj : 0) + ((z && (this.au != null && a(this.B) && a(this.F, this.au))) ? this.al : 0), layoutParams3.height));
                    i7 += a2.getMeasuredHeight();
                }
            }
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), View.resolveSize(i7, i2));
        this.j = getMeasuredWidth() / 2.0f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        int childCount = super.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = super.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt.getTag(ZeusTransformUtils.mapRes(R.string.srl_component_falsify, "string", "srl_component_falsify")) != childAt) {
                d dVar = this.av;
                if (dVar != null && dVar.a() == childAt) {
                    boolean z2 = isInEditMode() && this.H && a(this.A) && this.at != null;
                    View a2 = this.av.a();
                    ViewGroup.LayoutParams layoutParams = a2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite") : aL;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = a2.getMeasuredWidth() + i7;
                    int measuredHeight = a2.getMeasuredHeight() + i8;
                    if (z2 && a(this.E, this.at)) {
                        int i9 = this.aj;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    a2.layout(i7, i8, measuredWidth, measuredHeight);
                }
                g gVar = this.at;
                if (gVar != null && gVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.H && a(this.A);
                    View view = this.at.getView();
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite") : aL;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.an;
                    int measuredWidth2 = view.getMeasuredWidth() + i10;
                    int measuredHeight2 = view.getMeasuredHeight() + i11;
                    if (!z3 && this.at.getSpinnerStyle() == com.a.a.a.b.c.f475a) {
                        int i12 = this.aj;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                g gVar2 = this.au;
                if (gVar2 != null && gVar2.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.H && a(this.B);
                    View view2 = this.au.getView();
                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = ZeusTransformUtils.instanceOf(layoutParams3, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite") : aL;
                    com.a.a.a.b.c spinnerStyle = this.au.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.ao;
                    if (this.S && this.T && this.G && this.av != null && this.au.getSpinnerStyle() == com.a.a.a.b.c.f475a && a(this.B)) {
                        View a3 = this.av.a();
                        ViewGroup.LayoutParams layoutParams4 = a3.getLayoutParams();
                        measuredHeight3 = paddingTop + paddingTop + (ZeusTransformUtils.instanceOf(layoutParams4, ViewGroup.MarginLayoutParams.class) ? ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).topMargin : 0) + a3.getMeasuredHeight();
                    }
                    if (spinnerStyle == com.a.a.a.b.c.e) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.ao;
                    } else {
                        if (z4 || spinnerStyle == com.a.a.a.b.c.d || spinnerStyle == com.a.a.a.b.c.f477c) {
                            i5 = this.al;
                        } else if (spinnerStyle.i && this.f441b < 0) {
                            i5 = Math.max(a(this.B) ? -this.f441b : 0, 0);
                        }
                        measuredHeight3 -= i5;
                    }
                    view2.layout(i13, measuredHeight3, view2.getMeasuredWidth() + i13, view2.getMeasuredHeight() + measuredHeight3);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.aG = false;
        this.ay.a(0, true);
        a(com.a.a.a.b.b.None);
        Handler handler = this.ax;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.U = true;
        this.aO = null;
        ValueAnimator valueAnimator = this.aP;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.aP.removeAllUpdateListeners();
            this.aP.cancel();
            this.aP = null;
        }
        this.aH = false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        d dVar = this.av;
        View a2 = dVar != null ? dVar.a() : null;
        g gVar = this.at;
        if (gVar != null && gVar.getView() == view) {
            if (!a(this.A) || (!this.H && isInEditMode())) {
                return true;
            }
            if (a2 != null) {
                int max = Math.max(a2.getTop() + a2.getPaddingTop() + this.f441b, view.getTop());
                int i = this.aC;
                if (i != 0 && (paint2 = this.aw) != null) {
                    paint2.setColor(i);
                    if (this.at.getSpinnerStyle().i) {
                        max = view.getBottom();
                    } else if (this.at.getSpinnerStyle() == com.a.a.a.b.c.f475a) {
                        max = view.getBottom() + this.f441b;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.aw);
                }
                if (this.C && this.at.getSpinnerStyle() == com.a.a.a.b.c.f477c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        g gVar2 = this.au;
        if (gVar2 != null && gVar2.getView() == view) {
            if (!a(this.B) || (!this.H && isInEditMode())) {
                return true;
            }
            if (a2 != null) {
                int min = Math.min((a2.getBottom() - a2.getPaddingBottom()) + this.f441b, view.getBottom());
                int i2 = this.aD;
                if (i2 != 0 && (paint = this.aw) != null) {
                    paint.setColor(i2);
                    if (this.au.getSpinnerStyle().i) {
                        min = view.getTop();
                    } else if (this.au.getSpinnerStyle() == com.a.a.a.b.c.f475a) {
                        min = view.getTop() + this.f441b;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.aw);
                }
                if (this.D && this.au.getSpinnerStyle() == com.a.a.a.b.c.f477c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), min, view.getRight(), view.getBottom());
                    boolean drawChild2 = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild2;
                }
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.View
    public void computeScroll() {
        float currY;
        this.w.getCurrY();
        if (this.w.computeScrollOffset()) {
            int finalY = this.w.getFinalY();
            if ((finalY < 0 && ((this.A || this.J) && this.av.c())) || (finalY > 0 && ((this.B || this.J) && this.av.d()))) {
                if (this.aM) {
                    if (Build.VERSION.SDK_INT >= 14) {
                        currY = finalY > 0 ? -this.w.getCurrVelocity() : this.w.getCurrVelocity();
                    } else {
                        currY = ((this.w.getCurrY() - finalY) * 1.0f) / Math.max(this.w.getDuration() - this.w.timePassed(), 1);
                    }
                    b(currY);
                }
                this.w.forceFinished(true);
                return;
            }
            this.aM = true;
            invalidate();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:90:0x0114, code lost:
    
        if (r6 != 3) goto L230;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.a_.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean a(float f) {
        if (f == 0.0f) {
            f = this.v;
        }
        if (Build.VERSION.SDK_INT > 27 && this.av != null) {
            getScaleY();
            View a2 = this.av.a();
            if (getScaleY() == -1.0f && a2.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.t) {
            if (this.f441b * f < 0.0f) {
                if (this.az == com.a.a.a.b.b.Refreshing || this.az == com.a.a.a.b.b.Loading || (this.f441b < 0 && this.S)) {
                    this.aO = new b(f).a();
                    return true;
                }
                if (this.az.x) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.I && (this.B || this.J)) || ((this.az == com.a.a.a.b.b.Loading && this.f441b >= 0) || (this.K && a(this.B))))) || (f > 0.0f && ((this.I && this.A) || this.J || (this.az == com.a.a.a.b.b.Refreshing && this.f441b <= 0)))) {
                this.aM = false;
                this.w.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, ActivityChooserView.ActivityChooserViewAdapter.MAX_ACTIVITY_COUNT_UNLIMITED);
                this.w.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public boolean a(int i) {
        if (i == 0) {
            if (this.aP != null) {
                if (this.az.w || this.az == com.a.a.a.b.b.TwoLevelReleased) {
                    return true;
                }
                if (this.az == com.a.a.a.b.b.PullDownCanceled) {
                    this.ay.a(com.a.a.a.b.b.PullDownToRefresh);
                } else if (this.az == com.a.a.a.b.b.PullUpCanceled) {
                    this.ay.a(com.a.a.a.b.b.PullUpToLoad);
                }
                this.aP.cancel();
                this.aP = null;
            }
            this.aO = null;
        }
        return this.aP != null;
    }

    public void a(com.a.a.a.b.b bVar) {
        com.a.a.a.b.b bVar2 = this.az;
        if (bVar2 != bVar) {
            this.az = bVar;
            this.aA = bVar;
            g gVar = this.at;
            g gVar2 = this.au;
            com.a.a.a.g.c cVar = this.ac;
            if (gVar != null) {
                gVar.a(this, bVar2, bVar);
            }
            if (gVar2 != null) {
                gVar2.a(this, bVar2, bVar);
            }
            if (cVar != null) {
                cVar.a(this, bVar2, bVar);
            }
            if (bVar == com.a.a.a.b.b.LoadFinish) {
                this.aH = false;
                return;
            }
            return;
        }
        if (this.aA != bVar2) {
            this.aA = bVar2;
        }
    }

    public void setStateDirectLoading(boolean z) {
        if (this.az != com.a.a.a.b.b.Loading) {
            this.aB = System.currentTimeMillis();
            this.aH = true;
            a(com.a.a.a.b.b.Loading);
            com.a.a.a.g.b bVar = this.ab;
            if (bVar != null) {
                if (z) {
                    bVar.a(this);
                }
            } else if (this.ac == null) {
                c(2000);
            }
            g gVar = this.au;
            if (gVar != null) {
                int i = this.al;
                gVar.a(this, i, (int) (this.aq * i));
            }
            if (this.ac == null || !ZeusTransformUtils.instanceOf(this.au, e.class)) {
                return;
            }
            com.a.a.a.g.c cVar = this.ac;
            if (z) {
                cVar.a(this);
            }
            com.a.a.a.g.c cVar2 = this.ac;
            e eVar = (e) ZeusTransformUtils.preCheckCast(this.au, e.class, "com.byted.broadcast.lite");
            int i2 = this.al;
            cVar2.b(eVar, i2, (int) (this.aq * i2));
        }
    }

    public void setStateLoading(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.a.a.a.a_.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.setStateDirectLoading(z);
            }
        };
        a(com.a.a.a.b.b.LoadReleased);
        ValueAnimator a2 = this.ay.a(-this.al);
        if (a2 != null) {
            a2.addListener(animatorListenerAdapter);
        }
        g gVar = this.au;
        if (gVar != null) {
            int i = this.al;
            gVar.b(this, i, (int) (this.aq * i));
        }
        if (this.ac != null && ZeusTransformUtils.instanceOf(this.au, e.class)) {
            com.a.a.a.g.c cVar = this.ac;
            e eVar = (e) ZeusTransformUtils.preCheckCast(this.au, e.class, "com.byted.broadcast.lite");
            int i2 = this.al;
            cVar.a(eVar, i2, (int) (this.aq * i2));
        }
        if (a2 == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.a.a.a.a_.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.aB = System.currentTimeMillis();
                a.this.a(com.a.a.a.b.b.Refreshing);
                if (a.this.aa != null) {
                    if (z) {
                        a.this.aa.a_(a.this);
                    }
                } else if (a.this.ac == null) {
                    a.this.b(3000);
                }
                if (a.this.at != null) {
                    g gVar = a.this.at;
                    a aVar = a.this;
                    gVar.a(aVar, aVar.aj, (int) (a.this.ap * a.this.aj));
                }
                if (a.this.ac == null || !ZeusTransformUtils.instanceOf(a.this.at, glide.class)) {
                    return;
                }
                if (z) {
                    a.this.ac.a_(a.this);
                }
                a.this.ac.b((f) ZeusTransformUtils.preCheckCast(a.this.at, glide.class, "com.byted.broadcast.lite"), a.this.aj, (int) (a.this.ap * a.this.aj));
            }
        };
        a(com.a.a.a.b.b.RefreshReleased);
        ValueAnimator a2 = this.ay.a(this.aj);
        if (a2 != null) {
            a2.addListener(animatorListenerAdapter);
        }
        g gVar = this.at;
        if (gVar != null) {
            int i = this.aj;
            gVar.b(this, i, (int) (this.ap * i));
        }
        if (this.ac != null && ZeusTransformUtils.instanceOf(this.at, glide.class)) {
            com.a.a.a.g.c cVar = this.ac;
            f fVar = (f) ZeusTransformUtils.preCheckCast(this.at, glide.class, "com.byted.broadcast.lite");
            int i2 = this.aj;
            cVar.a(fVar, i2, (int) (this.ap * i2));
        }
        if (a2 == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setViceState(com.a.a.a.b.b bVar) {
        if (this.az.u && this.az.r != bVar.r) {
            a(com.a.a.a.b.b.None);
        }
        if (this.aA != bVar) {
            this.aA = bVar;
        }
    }

    public boolean a(boolean z, g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        return z || this.L || gVar2 == null || gVar2.getSpinnerStyle() == com.a.a.a.b.c.f477c;
    }

    public boolean a(boolean z) {
        return z && !this.L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SmartRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        int f463a;
        float d;

        /* renamed from: b, reason: collision with root package name */
        int f464b = 0;

        /* renamed from: c, reason: collision with root package name */
        int f465c = 10;
        float e = 0.98f;
        long f = 0;
        long g = AnimationUtils.currentAnimationTimeMillis();

        b(float f) {
            this.d = f;
            this.f463a = a.this.f441b;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            if (r0.a(r0.B) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0056, code lost:
        
            if (r0.a(r0.B) != false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0073, code lost:
        
            if (r10.h.f441b > r10.h.aj) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0061, code lost:
        
            if (r10.h.f441b >= (-r10.h.al)) goto L29;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.lang.Runnable a() {
            /*
                Method dump skipped, instructions count: 233
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.a_.b.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.aO != this || a.this.az.w) {
                return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = currentAnimationTimeMillis - this.g;
            float pow = (float) (this.d * Math.pow(this.e, ((float) (currentAnimationTimeMillis - this.f)) / (1000.0f / this.f465c)));
            this.d = pow;
            float f = pow * ((((float) j) * 1.0f) / 1000.0f);
            if (Math.abs(f) > 1.0f) {
                this.g = currentAnimationTimeMillis;
                this.f463a = (int) (this.f463a + f);
                if (a.this.f441b * this.f463a > 0) {
                    a.this.ay.a(this.f463a, true);
                    a.this.ax.postDelayed(this, this.f465c);
                    return;
                }
                a.this.aO = null;
                a.this.ay.a(0, true);
                com.a.a.a.h.b.a(a.this.av.b(), (int) (-this.d));
                if (!a.this.aH || f <= 0.0f) {
                    return;
                }
                a.this.aH = false;
                return;
            }
            a.this.aO = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SmartRefreshLayout.java */
    /* renamed from: com.a.a.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class RunnableC0024a implements Runnable {

        /* renamed from: c, reason: collision with root package name */
        int f462c;
        float f;

        /* renamed from: a, reason: collision with root package name */
        int f460a = 0;

        /* renamed from: b, reason: collision with root package name */
        int f461b = 10;
        float e = 0.0f;
        long d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC0024a(float f, int i) {
            this.f = f;
            this.f462c = i;
            a.this.ax.postDelayed(this, this.f461b);
            if (f > 0.0f) {
                a.this.ay.a(com.a.a.a.b.b.PullDownToRefresh);
            } else {
                a.this.ay.a(com.a.a.a.b.b.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.aO != this || a.this.az.w) {
                return;
            }
            if (Math.abs(a.this.f441b) >= Math.abs(this.f462c)) {
                if (this.f462c != 0) {
                    double d = this.f;
                    this.f460a = this.f460a + 1;
                    this.f = (float) (d * Math.pow(0.44999998807907104d, r4 * 2));
                } else {
                    double d2 = this.f;
                    this.f460a = this.f460a + 1;
                    this.f = (float) (d2 * Math.pow(0.8500000238418579d, r4 * 2));
                }
            } else {
                double d3 = this.f;
                this.f460a = this.f460a + 1;
                this.f = (float) (d3 * Math.pow(0.949999988079071d, r4 * 2));
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f * ((((float) (currentAnimationTimeMillis - this.d)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.d = currentAnimationTimeMillis;
                float f2 = this.e + f;
                this.e = f2;
                a.this.c(f2);
                a.this.ax.postDelayed(this, this.f461b);
                return;
            }
            if (a.this.aA.u && a.this.aA.r) {
                a.this.ay.a(com.a.a.a.b.b.PullDownCanceled);
            } else if (a.this.aA.u && a.this.aA.s) {
                a.this.ay.a(com.a.a.a.b.b.PullUpCanceled);
            }
            a.this.aO = null;
            if (Math.abs(a.this.f441b) >= Math.abs(this.f462c)) {
                int min = Math.min(Math.max((int) com.a.a.a.h.b.a(Math.abs(a.this.f441b - this.f462c)), 30), 100) * 10;
                a aVar = a.this;
                aVar.a(this.f462c, 0, aVar.y, min);
            }
        }
    }

    public ValueAnimator a(int i, int i2, Interpolator interpolator, int i3) {
        Interpolator interpolator2 = (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, "com.byted.broadcast.lite");
        if (this.f441b == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.aP;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.aO = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.f441b, i);
        this.aP = ofInt;
        ofInt.setDuration(i3);
        this.aP.setInterpolator(interpolator2);
        this.aP.addListener(new AnimatorListenerAdapter() { // from class: com.a.a.a.a_.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.aP = null;
                if (a.this.f441b == 0 && a.this.az != com.a.a.a.b.b.None && !a.this.az.v && !a.this.az.u) {
                    a.this.a(com.a.a.a.b.b.None);
                } else if (a.this.az != a.this.aA) {
                    a aVar = a.this;
                    aVar.setViceState(aVar.az);
                }
            }
        });
        this.aP.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.a.a.a.a_.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                a.this.ay.a(((Integer) ZeusTransformUtils.preCheckCast(valueAnimator2.getAnimatedValue(), Integer.class, "com.byted.broadcast.lite")).intValue(), false);
            }
        });
        this.aP.setStartDelay(i2);
        this.aP.start();
        return this.aP;
    }

    public void b(float f) {
        if (this.aP == null) {
            if (f > 0.0f && (this.az == com.a.a.a.b.b.Refreshing || this.az == com.a.a.a.b.b.TwoLevel)) {
                this.aO = new RunnableC0024a(f, this.aj);
                return;
            }
            if (f < 0.0f && (this.az == com.a.a.a.b.b.Loading || ((this.G && this.S && this.T && a(this.B)) || (this.K && !this.S && a(this.B) && this.az != com.a.a.a.b.b.Refreshing)))) {
                this.aO = new RunnableC0024a(f, -this.al);
            } else if (this.f441b == 0 && this.I) {
                this.aO = new RunnableC0024a(f, 0);
            }
        }
    }

    public void a() {
        if (this.az == com.a.a.a.b.b.TwoLevel) {
            if (this.v > -1000 && this.f441b > getMeasuredHeight() / 2) {
                ValueAnimator a2 = this.ay.a(getMeasuredHeight());
                if (a2 != null) {
                    a2.setDuration(this.e);
                    return;
                }
                return;
            }
            if (this.n) {
                this.ay.b();
                return;
            }
            return;
        }
        if (this.az == com.a.a.a.b.b.Loading || (this.G && this.S && this.T && this.f441b < 0 && a(this.B))) {
            int i = this.f441b;
            int i2 = this.al;
            if (i < (-i2)) {
                this.ay.a(-i2);
                return;
            } else {
                if (i > 0) {
                    this.ay.a(0);
                    return;
                }
                return;
            }
        }
        if (this.az == com.a.a.a.b.b.Refreshing) {
            int i3 = this.f441b;
            int i4 = this.aj;
            if (i3 > i4) {
                this.ay.a(i4);
                return;
            } else {
                if (i3 < 0) {
                    this.ay.a(0);
                    return;
                }
                return;
            }
        }
        if (this.az == com.a.a.a.b.b.PullDownToRefresh) {
            this.ay.a(com.a.a.a.b.b.PullDownCanceled);
            return;
        }
        if (this.az == com.a.a.a.b.b.PullUpToLoad) {
            this.ay.a(com.a.a.a.b.b.PullUpCanceled);
            return;
        }
        if (this.az == com.a.a.a.b.b.ReleaseToRefresh) {
            this.ay.a(com.a.a.a.b.b.Refreshing);
            return;
        }
        if (this.az == com.a.a.a.b.b.ReleaseToLoad) {
            this.ay.a(com.a.a.a.b.b.Loading);
            return;
        }
        if (this.az == com.a.a.a.b.b.ReleaseToTwoLevel) {
            this.ay.a(com.a.a.a.b.b.TwoLevelReleased);
            return;
        }
        if (this.az == com.a.a.a.b.b.RefreshReleased) {
            if (this.aP == null) {
                this.ay.a(this.aj);
            }
        } else if (this.az == com.a.a.a.b.b.LoadReleased) {
            if (this.aP == null) {
                this.ay.a(-this.al);
            }
        } else if (this.f441b != 0) {
            this.ay.a(0);
        }
    }

    public void c(float f) {
        float f2 = (!this.af || this.O || f >= 0.0f || this.av.d()) ? f : 0.0f;
        if (f2 > this.g * 5 && getTag() == null) {
            Toast.makeText((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "你这么死拉，臣妾做不到啊！", 0).show();
            setTag("你这么死拉，臣妾做不到啊！");
        }
        if (this.az == com.a.a.a.b.b.TwoLevel && f2 > 0.0f) {
            this.ay.a(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.az == com.a.a.a.b.b.Refreshing && f2 >= 0.0f) {
            int i = this.aj;
            if (f2 < i) {
                this.ay.a((int) f2, true);
            } else {
                double d2 = (this.ap - 1.0f) * i;
                int max = Math.max((this.g * 4) / 3, getHeight());
                int i2 = this.aj;
                double d3 = max - i2;
                double max2 = Math.max(0.0f, (f2 - i2) * this.l);
                double d4 = -max2;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                this.ay.a(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2)) + this.aj, true);
            }
        } else if (f2 < 0.0f && (this.az == com.a.a.a.b.b.Loading || ((this.G && this.S && this.T && a(this.B)) || (this.K && !this.S && a(this.B))))) {
            int i3 = this.al;
            if (f2 > (-i3)) {
                this.ay.a((int) f2, true);
            } else {
                double d5 = (this.aq - 1.0f) * i3;
                int max3 = Math.max((this.g * 4) / 3, getHeight());
                int i4 = this.al;
                double d6 = max3 - i4;
                double d7 = -Math.min(0.0f, (i4 + f2) * this.l);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                this.ay.a(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.al, true);
            }
        } else if (f2 >= 0.0f) {
            double d9 = this.ap * this.aj;
            double max4 = Math.max(this.g / 2, getHeight());
            double max5 = Math.max(0.0f, this.l * f2);
            double d10 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.ay.a((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / max4)), max5), true);
        } else {
            double d11 = this.aq * this.al;
            double max6 = Math.max(this.g / 2, getHeight());
            double d12 = -Math.min(0.0f, this.l * f2);
            double d13 = -d12;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.ay.a((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / max6)), d12)), true);
        }
        if (!this.K || this.S || !a(this.B) || f2 >= 0.0f || this.az == com.a.a.a.b.b.Refreshing || this.az == com.a.a.a.b.b.Loading || this.az == com.a.a.a.b.b.LoadFinish) {
            return;
        }
        if (this.R) {
            this.aO = null;
            this.ay.a(-this.al);
        }
        setStateDirectLoading(false);
        this.ax.postDelayed(new Runnable() { // from class: com.a.a.a.a_.6
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.ab != null) {
                    a.this.ab.a(a.this);
                } else if (a.this.ac == null) {
                    a.this.c(2000);
                }
                com.a.a.a.g.c cVar = a.this.ac;
                if (cVar != null) {
                    cVar.a(a.this);
                }
            }
        }, this.f);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: SmartRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static class c extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f466a;

        /* renamed from: b, reason: collision with root package name */
        public com.a.a.a.b.c f467b;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public c(android.content.Context r4, android.util.AttributeSet r5) {
            /*
                r3 = this;
                java.lang.Class<android.content.Context> r0 = android.content.Context.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                android.content.Context r4 = (android.content.Context) r4
                java.lang.Class<android.util.AttributeSet> r0 = android.util.AttributeSet.class
                java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
                android.util.AttributeSet r5 = (android.util.AttributeSet) r5
                r3.<init>(r4, r5)
                r0 = 0
                r3.f466a = r0
                r0 = 0
                r3.f467b = r0
                int[] r0 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout
                android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0)
                int r5 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor
                java.lang.String r0 = "styleable"
                java.lang.String r1 = "SmartRefreshLayout_Layout_layout_srlBackgroundColor"
                int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
                int r1 = r3.f466a
                int r5 = r4.getColor(r5, r1)
                r3.f466a = r5
                int r5 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle
                java.lang.String r1 = "SmartRefreshLayout_Layout_layout_srlSpinnerStyle"
                int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
                boolean r5 = r4.hasValue(r5)
                if (r5 == 0) goto L56
                com.a.a.a.b.c[] r5 = com.a.a.a.b.c.f
                int r2 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle
                int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r1)
                com.a.a.a.b.c r1 = com.a.a.a.b.c.f475a
                int r1 = r1.g
                int r0 = r4.getInt(r0, r1)
                r5 = r5[r0]
                r3.f467b = r5
            L56:
                r4.recycle()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.a_.c.<init>(android.content.Context, android.util.AttributeSet):void");
        }

        public c(int i, int i2) {
            super(i, i2);
            this.f466a = 0;
            this.f467b = null;
        }
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        return this.ai.getNestedScrollAxes();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.J || this.A || this.B);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.ai.onNestedScrollAccepted(view, view2, i);
        this.ah.startNestedScroll(i & 2);
        this.ae = this.f441b;
        this.af = true;
        a(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.ae;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.ae)) {
                int i5 = this.ae;
                this.ae = 0;
                i4 = i5;
            } else {
                this.ae -= i2;
                i4 = i2;
            }
            c(this.ae);
        } else if (i2 > 0 && this.aH) {
            int i6 = i3 - i2;
            this.ae = i6;
            c(i6);
            i4 = i2;
        }
        this.ah.dispatchNestedPreScroll(i, i2 - i4, iArr, null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        j jVar;
        j jVar2;
        boolean dispatchNestedScroll = this.ah.dispatchNestedScroll(i, i2, i3, i4, this.ag);
        int i5 = i4 + this.ag[1];
        if ((i5 < 0 && ((this.A || this.J) && (this.ae != 0 || (jVar2 = this.ad) == null || jVar2.a(this.av.a())))) || (i5 > 0 && ((this.B || this.J) && (this.ae != 0 || (jVar = this.ad) == null || jVar.b(this.av.a()))))) {
            if (this.aA == com.a.a.a.b.b.None || this.aA.v) {
                this.ay.a(i5 > 0 ? com.a.a.a.b.b.PullUpToLoad : com.a.a.a.b.b.PullDownToRefresh);
                if (!dispatchNestedScroll) {
                    ViewParent parent = getParent();
                    if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                        ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, "com.byted.broadcast.lite")).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i6 = this.ae - i5;
            this.ae = i6;
            c(i6);
        }
        if (!this.aH || i2 >= 0) {
            return;
        }
        this.aH = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.aH && f2 > 0.0f) || a(-f2) || this.ah.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.ah.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public void onStopNestedScroll(View view) {
        this.ai.onStopNestedScroll(view);
        this.af = false;
        this.ae = 0;
        a();
        this.ah.stopNestedScroll();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.P = z;
        this.ah.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.P && (this.J || this.A || this.B);
    }

    public i d(float f) {
        int a2 = com.a.a.a.h.b.a(f);
        if (a2 != this.aj && this.ak.a(com.a.a.a.b.a.j)) {
            this.aj = a2;
            if (this.at != null && this.aG && this.ak.n) {
                com.a.a.a.b.c spinnerStyle = this.at.getSpinnerStyle();
                if (spinnerStyle != com.a.a.a.b.c.e && !spinnerStyle.i) {
                    View view = this.at.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite") : aL;
                    view.measure(View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max((this.aj - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0), 1073741824));
                    int i = marginLayoutParams.leftMargin;
                    int i2 = (marginLayoutParams.topMargin + this.an) - (spinnerStyle == com.a.a.a.b.c.f475a ? this.aj : 0);
                    view.layout(i, i2, view.getMeasuredWidth() + i, view.getMeasuredHeight() + i2);
                }
                this.ak = com.a.a.a.b.a.j;
                g gVar = this.at;
                h hVar = this.ay;
                int i3 = this.aj;
                gVar.a(hVar, i3, (int) (this.ap * i3));
            } else {
                this.ak = com.a.a.a.b.a.i;
            }
        }
        return this;
    }

    public i e(float f) {
        this.l = f;
        return this;
    }

    public i f(float f) {
        this.ap = f;
        g gVar = this.at;
        if (gVar != null && this.aG) {
            h hVar = this.ay;
            int i = this.aj;
            gVar.a(hVar, i, (int) (f * i));
        } else {
            this.ak = this.ak.a();
        }
        return this;
    }

    public i b(boolean z) {
        this.U = true;
        this.B = z;
        return this;
    }

    public i c(boolean z) {
        this.A = z;
        return this;
    }

    @Override // com.a.a.a.a_.i
    public i d(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    public i e(boolean z) {
        this.Q = z;
        return this;
    }

    public i a(f fVar) {
        return a((f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite"), -1, -2);
    }

    public i a(f fVar, int i, int i2) {
        g gVar;
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, glide.class, "com.byted.broadcast.lite");
        g gVar2 = this.at;
        if (gVar2 != null) {
            super.removeView(gVar2.getView());
        }
        this.at = fVar2;
        this.aC = 0;
        this.aE = false;
        this.ak = this.ak.a();
        if (this.at.getSpinnerStyle().h) {
            super.addView(this.at.getView(), getChildCount(), new c(i, i2));
        } else {
            super.addView(this.at.getView(), 0, new c(i, i2));
        }
        int[] iArr = this.z;
        if (iArr != null && (gVar = this.at) != null) {
            gVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public i a(e eVar) {
        return a((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite"), -1, -2);
    }

    public i a(e eVar, int i, int i2) {
        g gVar;
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        g gVar2 = this.au;
        if (gVar2 != null) {
            super.removeView(gVar2.getView());
        }
        this.au = eVar2;
        this.aH = false;
        this.aD = 0;
        this.T = false;
        this.aF = false;
        this.am = this.am.a();
        this.B = !this.U || this.B;
        if (this.au.getSpinnerStyle().h) {
            super.addView(this.au.getView(), getChildCount(), new c(i, i2));
        } else {
            super.addView(this.au.getView(), 0, new c(i, i2));
        }
        int[] iArr = this.z;
        if (iArr != null && (gVar = this.au) != null) {
            gVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public i a(View view) {
        return a(view, -1, -1);
    }

    public i a(View view, int i, int i2) {
        d dVar = this.av;
        if (dVar != null) {
            super.removeView(dVar.a());
        }
        super.addView(view, getChildCount(), new c(i, i2));
        this.av = new com.a.a.a.e.a(view);
        if (this.aG) {
            View findViewById = findViewById(this.p);
            View findViewById2 = findViewById(this.q);
            this.av.a(this.ad);
            this.av.a(this.O);
            this.av.a(this.ay, findViewById, findViewById2);
        }
        g gVar = this.at;
        if (gVar != null && gVar.getSpinnerStyle().h) {
            super.bringChildToFront(this.at.getView());
        }
        g gVar2 = this.au;
        if (gVar2 != null && gVar2.getSpinnerStyle().h) {
            super.bringChildToFront(this.au.getView());
        }
        return this;
    }

    public e getRefreshFooter() {
        if (ZeusTransformUtils.instanceOf(this.au, e.class)) {
            return (e) ZeusTransformUtils.preCheckCast(this.au, e.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public f getRefreshHeader() {
        if (ZeusTransformUtils.instanceOf(this.at, glide.class)) {
            return (f) ZeusTransformUtils.preCheckCast(this.at, glide.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public com.a.a.a.b.b getState() {
        return this.az;
    }

    public i a(com.a.a.a.g.d dVar) {
        this.aa = (com.a.a.a.g.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.a.a.a.g.d.class, "com.byted.broadcast.lite");
        return this;
    }

    public i a(com.a.a.a.g.b bVar) {
        com.a.a.a.g.b bVar2 = (com.a.a.a.g.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.a.a.a.g.b.class, "com.byted.broadcast.lite");
        this.ab = bVar2;
        this.B = this.B || !(this.U || bVar2 == null);
        return this;
    }

    public i a(com.a.a.a.g.c cVar) {
        this.ac = (com.a.a.a.g.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.a.a.a.g.c.class, "com.byted.broadcast.lite");
        return this;
    }

    public i f(boolean z) {
        if (this.az == com.a.a.a.b.b.Refreshing && z) {
            c();
        } else if (this.az == com.a.a.a.b.b.Loading && z) {
            d();
        } else if (this.S != z) {
            this.S = z;
            if (ZeusTransformUtils.instanceOf(this.au, e.class)) {
                if (((e) ZeusTransformUtils.preCheckCast(this.au, e.class, "com.byted.broadcast.lite")).a(z)) {
                    this.T = true;
                    if (this.S && this.G && this.f441b > 0 && this.au.getSpinnerStyle() == com.a.a.a.b.c.f475a && a(this.B) && a(this.A, this.at)) {
                        this.au.getView().setTranslationY(this.f441b);
                    }
                } else {
                    this.T = false;
                    new RuntimeException("Footer:" + this.au + " NoMoreData is not supported不支持NoMoreData，请使用[ClassicsFooter]或者[自定义Footer并实现setNoMoreData方法且返回true]").printStackTrace();
                }
            }
        }
        return this;
    }

    public i b() {
        return g(true);
    }

    public i b(int i) {
        return a(i, true, Boolean.FALSE);
    }

    public i g(boolean z) {
        if (z) {
            return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aB))), 300) << 16, true, Boolean.FALSE);
        }
        return a(0, false, (Boolean) null);
    }

    public i a(int i, final boolean z, final Boolean bool) {
        final int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        Runnable runnable = new Runnable() { // from class: com.a.a.a.a_.7

            /* renamed from: a, reason: collision with root package name */
            int f451a = 0;

            @Override // java.lang.Runnable
            public void run() {
                if (this.f451a == 0) {
                    if (a.this.az == com.a.a.a.b.b.None && a.this.aA == com.a.a.a.b.b.Refreshing) {
                        a.this.aA = com.a.a.a.b.b.None;
                    } else if (a.this.aP != null && a.this.az.r && (a.this.az.u || a.this.az == com.a.a.a.b.b.RefreshReleased)) {
                        ValueAnimator valueAnimator = a.this.aP;
                        a.this.aP = null;
                        valueAnimator.cancel();
                        a.this.ay.a(com.a.a.a.b.b.None);
                    } else if (a.this.az == com.a.a.a.b.b.Refreshing && a.this.at != null && a.this.av != null) {
                        this.f451a++;
                        a.this.ax.postDelayed(this, i2);
                        a.this.a(com.a.a.a.b.b.RefreshFinish);
                        if (bool == Boolean.FALSE) {
                            a.this.f(false);
                        }
                    }
                    if (bool == Boolean.TRUE) {
                        a.this.f(true);
                        return;
                    }
                    return;
                }
                int a2 = a.this.at.a(a.this, z);
                if (a.this.ac != null && ZeusTransformUtils.instanceOf(a.this.at, glide.class)) {
                    a.this.ac.a((f) ZeusTransformUtils.preCheckCast(a.this.at, glide.class, "com.byted.broadcast.lite"), z);
                }
                if (a2 < Integer.MAX_VALUE) {
                    if (a.this.n || a.this.af) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (a.this.n) {
                            a aVar = a.this;
                            aVar.i = aVar.k;
                            a.this.d = 0;
                            a.this.n = false;
                            a aVar2 = a.this;
                            a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, aVar2.j, (a.this.k + a.this.f441b) - (a.this.f440a * 2), 0));
                            a aVar3 = a.this;
                            a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, aVar3.j, a.this.k + a.this.f441b, 0));
                        }
                        if (a.this.af) {
                            a.this.ae = 0;
                            a aVar4 = a.this;
                            a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, aVar4.j, a.this.k, 0));
                            a.this.af = false;
                            a.this.d = 0;
                        }
                    }
                    if (a.this.f441b > 0) {
                        a aVar5 = a.this;
                        ValueAnimator a3 = aVar5.a(0, a2, aVar5.y, a.this.f);
                        ValueAnimator.AnimatorUpdateListener a4 = a.this.N ? a.this.av.a(a.this.f441b) : null;
                        if (a3 == null || a4 == null) {
                            return;
                        }
                        a3.addUpdateListener(a4);
                        return;
                    }
                    if (a.this.f441b < 0) {
                        a aVar6 = a.this;
                        aVar6.a(0, a2, aVar6.y, a.this.f);
                    } else {
                        a.this.ay.a(0, false);
                        a.this.ay.a(com.a.a.a.b.b.None);
                    }
                }
            }
        };
        if (i3 > 0) {
            this.ax.postDelayed(runnable, i3);
        } else {
            runnable.run();
        }
        return this;
    }

    public i c() {
        return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aB))), 300) << 16, true, Boolean.TRUE);
    }

    public i c(int i) {
        return a(i, true, false);
    }

    public i h(boolean z) {
        return a(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aB))), 300) << 16 : 0, z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SmartRefreshLayout.java */
    /* renamed from: com.a.a.a.a$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class AnonymousClass8 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        int f454a = 0;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f455b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f456c;
        final /* synthetic */ boolean d;

        AnonymousClass8(int i, boolean z, boolean z2) {
            this.f455b = i;
            this.f456c = z;
            this.d = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f454a == 0) {
                if (a.this.az == com.a.a.a.b.b.None && a.this.aA == com.a.a.a.b.b.Loading) {
                    a.this.aA = com.a.a.a.b.b.None;
                } else if (a.this.aP != null && ((a.this.az.u || a.this.az == com.a.a.a.b.b.LoadReleased) && a.this.az.s)) {
                    ValueAnimator valueAnimator = a.this.aP;
                    a.this.aP = null;
                    valueAnimator.cancel();
                    a.this.ay.a(com.a.a.a.b.b.None);
                } else if (a.this.az == com.a.a.a.b.b.Loading && a.this.au != null && a.this.av != null) {
                    this.f454a++;
                    a.this.ax.postDelayed(this, this.f455b);
                    a.this.a(com.a.a.a.b.b.LoadFinish);
                    return;
                }
                if (this.f456c) {
                    a.this.f(true);
                    return;
                }
                return;
            }
            int a2 = a.this.au.a(a.this, this.d);
            if (a.this.ac != null && ZeusTransformUtils.instanceOf(a.this.au, e.class)) {
                a.this.ac.a((e) ZeusTransformUtils.preCheckCast(a.this.au, e.class, "com.byted.broadcast.lite"), this.d);
            }
            if (a2 < Integer.MAX_VALUE) {
                final int max = a.this.f441b - (this.f456c && a.this.G && a.this.f441b < 0 && a.this.av.d() ? Math.max(a.this.f441b, -a.this.al) : 0);
                if (a.this.n || a.this.af) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (a.this.n) {
                        a aVar = a.this;
                        aVar.i = aVar.k;
                        a aVar2 = a.this;
                        aVar2.d = aVar2.f441b - max;
                        a.this.n = false;
                        int i = a.this.F ? max : 0;
                        a aVar3 = a.this;
                        float f = i;
                        a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, aVar3.j, a.this.k + f + (a.this.f440a * 2), 0));
                        a aVar4 = a.this;
                        a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, aVar4.j, a.this.k + f, 0));
                    }
                    if (a.this.af) {
                        a.this.ae = 0;
                        a aVar5 = a.this;
                        a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, aVar5.j, a.this.k, 0));
                        a.this.af = false;
                        a.this.d = 0;
                    }
                }
                a.this.ax.postDelayed(new Runnable() { // from class: com.a.a.a.a_.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ValueAnimator valueAnimator2;
                        ValueAnimator.AnimatorUpdateListener a3 = (!a.this.M || max >= 0) ? null : a.this.av.a(a.this.f441b);
                        if (a3 != null) {
                            a3.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                        }
                        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.a.a.a.a_.8.1.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                a.this.aH = false;
                                if (AnonymousClass8.this.f456c) {
                                    a.this.f(true);
                                }
                                if (a.this.az == com.a.a.a.b.b.LoadFinish) {
                                    a.this.a(com.a.a.a.b.b.None);
                                }
                            }
                        };
                        if (a.this.f441b > 0) {
                            valueAnimator2 = a.this.ay.a(0);
                        } else {
                            if (a3 != null || a.this.f441b == 0) {
                                if (a.this.aP != null) {
                                    a.this.aP.cancel();
                                    a.this.aP = null;
                                }
                                a.this.ay.a(0, false);
                                a.this.ay.a(com.a.a.a.b.b.None);
                            } else if (AnonymousClass8.this.f456c && a.this.G) {
                                if (a.this.f441b >= (-a.this.al)) {
                                    a.this.a(com.a.a.a.b.b.None);
                                } else {
                                    valueAnimator2 = a.this.ay.a(-a.this.al);
                                }
                            } else {
                                valueAnimator2 = a.this.ay.a(0);
                            }
                            valueAnimator2 = null;
                        }
                        if (valueAnimator2 != null) {
                            valueAnimator2.addListener(animatorListenerAdapter);
                        } else {
                            animatorListenerAdapter.onAnimationEnd(null);
                        }
                    }
                }, a.this.f441b < 0 ? a2 : 0L);
            }
        }
    }

    public i a(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8(i2, z2, z);
        if (i3 > 0) {
            this.ax.postDelayed(anonymousClass8, i3);
        } else {
            anonymousClass8.run();
        }
        return this;
    }

    public i d() {
        return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aB))), 300) << 16, true, true);
    }

    public static void setDefaultRefreshHeaderCreator(b bVar) {
        aJ = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, "com.byted.broadcast.lite");
    }

    public static void setDefaultRefreshFooterCreator(com.a.a.a.a_.a aVar) {
        aI = (com.a.a.a.a_.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.a.a.a.a_.a.class, "com.byted.broadcast.lite");
    }

    public static void setDefaultRefreshInitializer(c cVar) {
        aK = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
    }

    /* compiled from: SmartRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public class d implements h {
        public d() {
        }

        @Override // com.a.a.a.a_.h
        public i a() {
            return a.this;
        }

        @Override // com.a.a.a.a_.h
        public h a(com.a.a.a.b.b bVar) {
            switch (AnonymousClass2.f445a[bVar.ordinal()]) {
                case 1:
                    if (a.this.az != com.a.a.a.b.b.None && a.this.f441b == 0) {
                        a.this.a(com.a.a.a.b.b.None);
                        return null;
                    }
                    if (a.this.f441b == 0) {
                        return null;
                    }
                    a(0);
                    return null;
                case 2:
                    if (!a.this.az.v) {
                        a aVar = a.this;
                        if (aVar.a(aVar.A)) {
                            a.this.a(com.a.a.a.b.b.PullDownToRefresh);
                            return null;
                        }
                    }
                    a.this.setViceState(com.a.a.a.b.b.PullDownToRefresh);
                    return null;
                case 3:
                    a aVar2 = a.this;
                    if (aVar2.a(aVar2.B) && !a.this.az.v && !a.this.az.w && (!a.this.S || !a.this.G || !a.this.T)) {
                        a.this.a(com.a.a.a.b.b.PullUpToLoad);
                        return null;
                    }
                    a.this.setViceState(com.a.a.a.b.b.PullUpToLoad);
                    return null;
                case 4:
                    if (!a.this.az.v) {
                        a aVar3 = a.this;
                        if (aVar3.a(aVar3.A)) {
                            a.this.a(com.a.a.a.b.b.PullDownCanceled);
                            a(com.a.a.a.b.b.None);
                            return null;
                        }
                    }
                    a.this.setViceState(com.a.a.a.b.b.PullDownCanceled);
                    return null;
                case 5:
                    a aVar4 = a.this;
                    if (aVar4.a(aVar4.B) && !a.this.az.v && (!a.this.S || !a.this.G || !a.this.T)) {
                        a.this.a(com.a.a.a.b.b.PullUpCanceled);
                        a(com.a.a.a.b.b.None);
                        return null;
                    }
                    a.this.setViceState(com.a.a.a.b.b.PullUpCanceled);
                    return null;
                case 6:
                    if (!a.this.az.v) {
                        a aVar5 = a.this;
                        if (aVar5.a(aVar5.A)) {
                            a.this.a(com.a.a.a.b.b.ReleaseToRefresh);
                            return null;
                        }
                    }
                    a.this.setViceState(com.a.a.a.b.b.ReleaseToRefresh);
                    return null;
                case 7:
                    a aVar6 = a.this;
                    if (aVar6.a(aVar6.B) && !a.this.az.v && !a.this.az.w && (!a.this.S || !a.this.G || !a.this.T)) {
                        a.this.a(com.a.a.a.b.b.ReleaseToLoad);
                        return null;
                    }
                    a.this.setViceState(com.a.a.a.b.b.ReleaseToLoad);
                    return null;
                case 8:
                    if (!a.this.az.v) {
                        a aVar7 = a.this;
                        if (aVar7.a(aVar7.A)) {
                            a.this.a(com.a.a.a.b.b.ReleaseToTwoLevel);
                            return null;
                        }
                    }
                    a.this.setViceState(com.a.a.a.b.b.ReleaseToTwoLevel);
                    return null;
                case 9:
                    if (!a.this.az.v) {
                        a aVar8 = a.this;
                        if (aVar8.a(aVar8.A)) {
                            a.this.a(com.a.a.a.b.b.RefreshReleased);
                            return null;
                        }
                    }
                    a.this.setViceState(com.a.a.a.b.b.RefreshReleased);
                    return null;
                case 10:
                    if (!a.this.az.v) {
                        a aVar9 = a.this;
                        if (aVar9.a(aVar9.B)) {
                            a.this.a(com.a.a.a.b.b.LoadReleased);
                            return null;
                        }
                    }
                    a.this.setViceState(com.a.a.a.b.b.LoadReleased);
                    return null;
                case 11:
                    a.this.setStateRefreshing(true);
                    return null;
                case 12:
                    a.this.setStateLoading(true);
                    return null;
                case 13:
                    if (a.this.az != com.a.a.a.b.b.Refreshing) {
                        return null;
                    }
                    a.this.a(com.a.a.a.b.b.RefreshFinish);
                    return null;
                case 14:
                    if (a.this.az != com.a.a.a.b.b.Loading) {
                        return null;
                    }
                    a.this.a(com.a.a.a.b.b.LoadFinish);
                    return null;
                case 15:
                    a.this.a(com.a.a.a.b.b.TwoLevelReleased);
                    return null;
                case 16:
                    a.this.a(com.a.a.a.b.b.TwoLevelFinish);
                    return null;
                case 17:
                    a.this.a(com.a.a.a.b.b.TwoLevel);
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.a.a.a.a_.h
        public h b() {
            if (a.this.az == com.a.a.a.b.b.TwoLevel) {
                a.this.ay.a(com.a.a.a.b.b.TwoLevelFinish);
                if (a.this.f441b == 0) {
                    a(0, false);
                    a.this.a(com.a.a.a.b.b.None);
                } else {
                    a(0).setDuration(a.this.e);
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
        @Override // com.a.a.a.a_.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.a.a.a.a_.h a(int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 1111
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.a.a.a.a_.d.a(int, boolean):com.a.a.a.a_.h");
        }

        @Override // com.a.a.a.a_.h
        public ValueAnimator a(int i) {
            a aVar = a.this;
            return aVar.a(i, 0, aVar.y, a.this.f);
        }

        @Override // com.a.a.a.a_.h
        public h a(g gVar, int i) {
            g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
            if (a.this.aw == null && i != 0) {
                a.this.aw = new Paint();
            }
            if (gVar2.equals(a.this.at)) {
                a.this.aC = i;
            } else if (gVar2.equals(a.this.au)) {
                a.this.aD = i;
            }
            return this;
        }
    }

    /* compiled from: SmartRefreshLayout.java */
    /* renamed from: com.a.a.a.a$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f445a;

        static {
            int[] iArr = new int[com.a.a.a.b.b.values().length];
            f445a = iArr;
            try {
                iArr[com.a.a.a.b.b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f445a[com.a.a.a.b.b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f445a[com.a.a.a.b.b.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f445a[com.a.a.a.b.b.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f445a[com.a.a.a.b.b.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f445a[com.a.a.a.b.b.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f445a[com.a.a.a.b.b.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f445a[com.a.a.a.b.b.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f445a[com.a.a.a.b.b.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f445a[com.a.a.a.b.b.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f445a[com.a.a.a.b.b.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f445a[com.a.a.a.b.b.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f445a[com.a.a.a.b.b.RefreshFinish.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f445a[com.a.a.a.b.b.LoadFinish.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f445a[com.a.a.a.b.b.TwoLevelReleased.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f445a[com.a.a.a.b.b.TwoLevelFinish.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f445a[com.a.a.a.b.b.TwoLevel.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }
}
