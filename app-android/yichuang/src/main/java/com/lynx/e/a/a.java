package com.lynx.e.a;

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
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.NestedScrollingParentHelper;
import com.byted.broadcast.lite.R;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.lynx.e.a.a.b;
import com.lynx.e.a.a.c;
import com.lynx.e.a.a.d;
import com.lynx.e.a.a.e;
import com.lynx.e.a.a.f;
import com.lynx.e.a.a.g;
import com.lynx.e.a.a.h;
import com.lynx.e.a.a.i;
import com.lynx.e.a.a.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SmartRefreshLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a extends ViewGroup implements NestedScrollingParent, i {
    protected static com.lynx.e.a.a.a aJ;
    protected static b aK;
    protected static c aL;
    protected static ViewGroup.MarginLayoutParams aM = new ViewGroup.MarginLayoutParams(-1, -1);
    protected int[] A;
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
    protected com.lynx.e.a.b.b aA;
    protected com.lynx.e.a.b.b aB;
    protected long aC;
    protected int aD;
    protected int aE;
    protected boolean aF;
    protected boolean aG;
    protected boolean aH;
    protected boolean aI;
    protected boolean aN;
    protected MotionEvent aO;
    protected Runnable aP;
    protected ValueAnimator aQ;
    protected boolean aa;
    protected com.lynx.e.a.g.d ab;
    protected com.lynx.e.a.g.b ac;
    protected com.lynx.e.a.g.c ad;
    protected j ae;
    protected int af;
    protected boolean ag;
    protected int[] ah;
    protected NestedScrollingChildHelper ai;
    protected NestedScrollingParentHelper aj;
    protected int ak;
    protected com.lynx.e.a.b.a al;
    protected int am;
    protected com.lynx.e.a.b.a an;
    protected int ao;
    protected int ap;
    protected float aq;
    protected float ar;
    protected float as;
    protected float at;
    protected g au;
    protected g av;
    protected d aw;
    protected Paint ax;
    protected Handler ay;
    protected h az;
    protected int b;
    protected int c;
    protected int d;
    protected int e;
    protected int f;
    protected int g;
    protected int h;
    protected float i;
    protected float j;
    protected float k;
    protected float l;
    protected float m;
    protected char n;
    protected boolean o;
    protected boolean p;
    protected int q;
    protected int r;
    protected int s;
    protected int t;
    protected int u;
    protected int v;
    protected int w;
    protected Scroller x;
    protected VelocityTracker y;
    protected Interpolator z;

    @Override // com.lynx.e.a.a.i
    public ViewGroup getLayout() {
        return this;
    }

    public a(Context context) {
        this((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 1002
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.e.a.a.<init>(android.content.Context, android.util.AttributeSet):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onFinishInflate() {
        /*
            Method dump skipped, instructions count: 200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.e.a.a.onFinishInflate():void");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        g gVar;
        super.onAttachedToWindow();
        boolean z = true;
        this.aH = true;
        if (!isInEditMode()) {
            if (this.au == null) {
                b bVar = aK;
                if (bVar != null) {
                    a(bVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this));
                } else {
                    a(new com.lynx.e.a.d.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                }
            }
            if (this.av == null) {
                com.lynx.e.a.a.a aVar = aJ;
                if (aVar != null) {
                    a(aVar.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this));
                } else {
                    boolean z2 = this.C;
                    a(new com.lynx.e.a.c.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)));
                    this.C = z2;
                }
            } else {
                if (!this.C && this.V) {
                    z = false;
                }
                this.C = z;
            }
            if (this.aw == null) {
                int childCount = getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = getChildAt(i);
                    g gVar2 = this.au;
                    if ((gVar2 == null || childAt != gVar2.getView()) && ((gVar = this.av) == null || childAt != gVar.getView())) {
                        this.aw = new com.lynx.e.a.e.a(childAt);
                    }
                }
            }
            if (this.aw == null) {
                int a = com.lynx.e.a.h.b.a(20.0f);
                TextView textView = new TextView((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                textView.setTextColor(-39424);
                textView.setGravity(17);
                textView.setTextSize(20.0f);
                textView.setText(ZeusTransformUtils.mapRes(R.string.srl_content_empty, "string", "srl_content_empty"));
                super.addView(textView, 0, new c(-1, -1));
                com.lynx.e.a.e.a aVar2 = new com.lynx.e.a.e.a(textView);
                this.aw = aVar2;
                aVar2.a().setPadding(a, a, a, a);
            }
            View findViewById = findViewById(this.q);
            View findViewById2 = findViewById(this.r);
            this.aw.a(this.ae);
            this.aw.a(this.P);
            this.aw.a(this.az, findViewById, findViewById2);
            if (this.c != 0) {
                a(com.lynx.e.a.b.b.None);
                d dVar = this.aw;
                this.c = 0;
                dVar.a(0, this.s, this.t);
            }
        }
        int[] iArr = this.A;
        if (iArr != null) {
            g gVar3 = this.au;
            if (gVar3 != null) {
                gVar3.setPrimaryColors(iArr);
            }
            g gVar4 = this.av;
            if (gVar4 != null) {
                gVar4.setPrimaryColors(this.A);
            }
        }
        d dVar2 = this.aw;
        if (dVar2 != null) {
            super.bringChildToFront(dVar2.a());
        }
        g gVar5 = this.au;
        if (gVar5 != null && gVar5.getSpinnerStyle().h) {
            super.bringChildToFront(this.au.getView());
        }
        g gVar6 = this.av;
        if (gVar6 == null || !gVar6.getSpinnerStyle().h) {
            return;
        }
        super.bringChildToFront(this.av.getView());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z = isInEditMode() && this.I;
        int childCount = super.getChildCount();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = super.getChildAt(i8);
            if (childAt.getVisibility() != 8 && childAt.getTag(ZeusTransformUtils.mapRes(R.string.srl_component_falsify, "string", "srl_component_falsify")) != childAt) {
                g gVar = this.au;
                if (gVar != null && gVar.getView() == childAt) {
                    View view = this.au.getView();
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : aM;
                    int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, marginLayoutParams.leftMargin + marginLayoutParams.rightMargin, layoutParams.width);
                    int i9 = this.ak;
                    if (this.al.m < com.lynx.e.a.b.a.g.m) {
                        if (layoutParams.height > 0) {
                            int i10 = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                            if (this.al.a(com.lynx.e.a.b.a.e)) {
                                this.ak = layoutParams.height + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                this.al = com.lynx.e.a.b.a.e;
                            }
                            i9 = i10;
                        } else if (layoutParams.height == -2 && (this.au.getSpinnerStyle() != com.lynx.e.a.b.c.e || !this.al.n)) {
                            int max = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, 0);
                            view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE));
                            int measuredHeight = view.getMeasuredHeight();
                            if (measuredHeight > 0) {
                                if (measuredHeight != max && this.al.a(com.lynx.e.a.b.a.c)) {
                                    this.ak = measuredHeight + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin;
                                    this.al = com.lynx.e.a.b.a.c;
                                }
                                i9 = -1;
                            }
                        }
                    }
                    if (this.au.getSpinnerStyle() == com.lynx.e.a.b.c.e) {
                        i9 = View.MeasureSpec.getSize(i2);
                        i6 = -1;
                        i5 = 0;
                    } else {
                        if (!this.au.getSpinnerStyle().i || z) {
                            i5 = 0;
                        } else {
                            i5 = 0;
                            i9 = Math.max(0, a(this.B) ? this.c : 0);
                        }
                        i6 = -1;
                    }
                    if (i9 != i6) {
                        view.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(Math.max((i9 - marginLayoutParams.bottomMargin) - marginLayoutParams.topMargin, i5), 1073741824));
                    }
                    if (!this.al.n) {
                        this.al = this.al.b();
                        g gVar2 = this.au;
                        h hVar = this.az;
                        int i11 = this.ak;
                        gVar2.a(hVar, i11, (int) (this.aq * i11));
                    }
                    if (z && a(this.B)) {
                        i7 += view.getMeasuredHeight();
                    }
                }
                g gVar3 = this.av;
                if (gVar3 != null && gVar3.getView() == childAt) {
                    View view2 = this.av.getView();
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : aM;
                    int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin, layoutParams2.width);
                    int i12 = this.am;
                    if (this.an.m < com.lynx.e.a.b.a.g.m) {
                        if (layoutParams2.height > 0) {
                            i12 = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                            if (this.an.a(com.lynx.e.a.b.a.e)) {
                                this.am = layoutParams2.height + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                this.an = com.lynx.e.a.b.a.e;
                            }
                        } else if (layoutParams2.height == -2 && (this.av.getSpinnerStyle() != com.lynx.e.a.b.c.e || !this.an.n)) {
                            int max2 = Math.max((View.MeasureSpec.getSize(i2) - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, 0);
                            view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(max2, Integer.MIN_VALUE));
                            int measuredHeight2 = view2.getMeasuredHeight();
                            if (measuredHeight2 > 0) {
                                if (measuredHeight2 != max2 && this.an.a(com.lynx.e.a.b.a.c)) {
                                    this.am = measuredHeight2 + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
                                    this.an = com.lynx.e.a.b.a.c;
                                }
                                i12 = -1;
                            }
                        }
                    }
                    if (this.av.getSpinnerStyle() == com.lynx.e.a.b.c.e) {
                        i12 = View.MeasureSpec.getSize(i2);
                        i4 = -1;
                        i3 = 0;
                    } else {
                        if (!this.av.getSpinnerStyle().i || z) {
                            i3 = 0;
                        } else {
                            i3 = 0;
                            i12 = Math.max(0, a(this.C) ? -this.c : 0);
                        }
                        i4 = -1;
                    }
                    if (i12 != i4) {
                        view2.measure(childMeasureSpec2, View.MeasureSpec.makeMeasureSpec(Math.max((i12 - marginLayoutParams2.bottomMargin) - marginLayoutParams2.topMargin, i3), 1073741824));
                    }
                    if (!this.an.n) {
                        this.an = this.an.b();
                        g gVar4 = this.av;
                        h hVar2 = this.az;
                        int i13 = this.am;
                        gVar4.a(hVar2, i13, (int) (this.ar * i13));
                    }
                    if (z && a(this.C)) {
                        i7 += view2.getMeasuredHeight();
                    }
                }
                d dVar = this.aw;
                if (dVar != null && dVar.a() == childAt) {
                    View a = this.aw.a();
                    ViewGroup.LayoutParams layoutParams3 = a.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = ZeusTransformUtils.instanceOf(layoutParams3, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : aM;
                    a.measure(ViewGroup.getChildMeasureSpec(i, getPaddingLeft() + getPaddingRight() + marginLayoutParams3.leftMargin + marginLayoutParams3.rightMargin, layoutParams3.width), ViewGroup.getChildMeasureSpec(i2, getPaddingTop() + getPaddingBottom() + marginLayoutParams3.topMargin + marginLayoutParams3.bottomMargin + ((z && (this.au != null && a(this.B) && a(this.F, this.au))) ? this.ak : 0) + ((z && (this.av != null && a(this.C) && a(this.G, this.av))) ? this.am : 0), layoutParams3.height));
                    i7 += a.getMeasuredHeight();
                }
            }
        }
        super.setMeasuredDimension(View.resolveSize(super.getSuggestedMinimumWidth(), i), View.resolveSize(i7, i2));
        this.k = getMeasuredWidth() / 2.0f;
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
                d dVar = this.aw;
                if (dVar != null && dVar.a() == childAt) {
                    boolean z2 = isInEditMode() && this.I && a(this.B) && this.au != null;
                    View a = this.aw.a();
                    ViewGroup.LayoutParams layoutParams = a.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : aM;
                    int i7 = marginLayoutParams.leftMargin + paddingLeft;
                    int i8 = marginLayoutParams.topMargin + paddingTop;
                    int measuredWidth = a.getMeasuredWidth() + i7;
                    int measuredHeight = a.getMeasuredHeight() + i8;
                    if (z2 && a(this.F, this.au)) {
                        int i9 = this.ak;
                        i8 += i9;
                        measuredHeight += i9;
                    }
                    a.layout(i7, i8, measuredWidth, measuredHeight);
                }
                g gVar = this.au;
                if (gVar != null && gVar.getView() == childAt) {
                    boolean z3 = isInEditMode() && this.I && a(this.B);
                    View view = this.au.getView();
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = ZeusTransformUtils.instanceOf(layoutParams2, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams2, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : aM;
                    int i10 = marginLayoutParams2.leftMargin;
                    int i11 = marginLayoutParams2.topMargin + this.ao;
                    int measuredWidth2 = view.getMeasuredWidth() + i10;
                    int measuredHeight2 = view.getMeasuredHeight() + i11;
                    if (!z3 && this.au.getSpinnerStyle() == com.lynx.e.a.b.c.a) {
                        int i12 = this.ak;
                        i11 -= i12;
                        measuredHeight2 -= i12;
                    }
                    view.layout(i10, i11, measuredWidth2, measuredHeight2);
                }
                g gVar2 = this.av;
                if (gVar2 != null && gVar2.getView() == childAt) {
                    boolean z4 = isInEditMode() && this.I && a(this.C);
                    View view2 = this.av.getView();
                    ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams3 = ZeusTransformUtils.instanceOf(layoutParams3, ViewGroup.MarginLayoutParams.class) ? (ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams3, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : aM;
                    com.lynx.e.a.b.c spinnerStyle = this.av.getSpinnerStyle();
                    int i13 = marginLayoutParams3.leftMargin;
                    int measuredHeight3 = (marginLayoutParams3.topMargin + getMeasuredHeight()) - this.ap;
                    if (this.T && this.U && this.H && this.aw != null && this.av.getSpinnerStyle() == com.lynx.e.a.b.c.a && a(this.C)) {
                        View a2 = this.aw.a();
                        ViewGroup.LayoutParams layoutParams4 = a2.getLayoutParams();
                        measuredHeight3 = paddingTop + paddingTop + (ZeusTransformUtils.instanceOf(layoutParams4, ViewGroup.MarginLayoutParams.class) ? ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams4, ViewGroup.MarginLayoutParams.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).topMargin : 0) + a2.getMeasuredHeight();
                    }
                    if (spinnerStyle == com.lynx.e.a.b.c.e) {
                        measuredHeight3 = marginLayoutParams3.topMargin - this.ap;
                    } else {
                        if (z4 || spinnerStyle == com.lynx.e.a.b.c.d || spinnerStyle == com.lynx.e.a.b.c.c) {
                            i5 = this.am;
                        } else if (spinnerStyle.i && this.c < 0) {
                            i5 = Math.max(a(this.C) ? -this.c : 0, 0);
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
        this.aH = false;
        this.az.a(0, true);
        a(com.lynx.e.a.b.b.None);
        Handler handler = this.ay;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        this.V = true;
        this.aP = null;
        ValueAnimator valueAnimator = this.aQ;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.aQ.removeAllUpdateListeners();
            this.aQ.cancel();
            this.aQ = null;
        }
        this.aI = false;
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        d dVar = this.aw;
        View a = dVar != null ? dVar.a() : null;
        g gVar = this.au;
        if (gVar != null && gVar.getView() == view) {
            if (!a(this.B) || (!this.I && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int max = Math.max(a.getTop() + a.getPaddingTop() + this.c, view.getTop());
                int i = this.aD;
                if (i != 0 && (paint2 = this.ax) != null) {
                    paint2.setColor(i);
                    if (this.au.getSpinnerStyle().i) {
                        max = view.getBottom();
                    } else if (this.au.getSpinnerStyle() == com.lynx.e.a.b.c.a) {
                        max = view.getBottom() + this.c;
                    }
                    canvas.drawRect(0.0f, view.getTop(), getWidth(), max, this.ax);
                }
                if (this.D && this.au.getSpinnerStyle() == com.lynx.e.a.b.c.c) {
                    canvas.save();
                    canvas.clipRect(view.getLeft(), view.getTop(), view.getRight(), max);
                    boolean drawChild = super.drawChild(canvas, view, j);
                    canvas.restore();
                    return drawChild;
                }
            }
        }
        g gVar2 = this.av;
        if (gVar2 != null && gVar2.getView() == view) {
            if (!a(this.C) || (!this.I && isInEditMode())) {
                return true;
            }
            if (a != null) {
                int min = Math.min((a.getBottom() - a.getPaddingBottom()) + this.c, view.getBottom());
                int i2 = this.aE;
                if (i2 != 0 && (paint = this.ax) != null) {
                    paint.setColor(i2);
                    if (this.av.getSpinnerStyle().i) {
                        min = view.getTop();
                    } else if (this.av.getSpinnerStyle() == com.lynx.e.a.b.c.a) {
                        min = view.getTop() + this.c;
                    }
                    canvas.drawRect(0.0f, min, getWidth(), view.getBottom(), this.ax);
                }
                if (this.E && this.av.getSpinnerStyle() == com.lynx.e.a.b.c.c) {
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
        this.x.getCurrY();
        if (this.x.computeScrollOffset()) {
            int finalY = this.x.getFinalY();
            if ((finalY < 0 && ((this.B || this.K) && this.aw.c())) || (finalY > 0 && ((this.C || this.K) && this.aw.d()))) {
                if (this.aN) {
                    if (Build.VERSION.SDK_INT >= 14) {
                        currY = finalY > 0 ? -this.x.getCurrVelocity() : this.x.getCurrVelocity();
                    } else {
                        currY = ((this.x.getCurrY() - finalY) * 1.0f) / Math.max(this.x.getDuration() - this.x.timePassed(), 1);
                    }
                    b(currY);
                }
                this.x.forceFinished(true);
                return;
            }
            this.aN = true;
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
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.e.a.a.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean a(float f) {
        if (f == 0.0f) {
            f = this.w;
        }
        if (Build.VERSION.SDK_INT > 27 && this.aw != null) {
            getScaleY();
            View a = this.aw.a();
            if (getScaleY() == -1.0f && a.getScaleY() == -1.0f) {
                f = -f;
            }
        }
        if (Math.abs(f) > this.u) {
            if (this.c * f < 0.0f) {
                if (this.aA == com.lynx.e.a.b.b.Refreshing || this.aA == com.lynx.e.a.b.b.Loading || (this.c < 0 && this.T)) {
                    this.aP = new b(f).a();
                    return true;
                }
                if (this.aA.x) {
                    return true;
                }
            }
            if ((f < 0.0f && ((this.J && (this.C || this.K)) || ((this.aA == com.lynx.e.a.b.b.Loading && this.c >= 0) || (this.L && a(this.C))))) || (f > 0.0f && ((this.J && this.B) || this.K || (this.aA == com.lynx.e.a.b.b.Refreshing && this.c <= 0)))) {
                this.aN = false;
                this.x.fling(0, 0, 0, (int) (-f), 0, 0, -2147483647, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME);
                this.x.computeScrollOffset();
                invalidate();
            }
        }
        return false;
    }

    public boolean a(int i) {
        if (i == 0) {
            if (this.aQ != null) {
                if (this.aA.w || this.aA == com.lynx.e.a.b.b.TwoLevelReleased) {
                    return true;
                }
                if (this.aA == com.lynx.e.a.b.b.PullDownCanceled) {
                    this.az.a(com.lynx.e.a.b.b.PullDownToRefresh);
                } else if (this.aA == com.lynx.e.a.b.b.PullUpCanceled) {
                    this.az.a(com.lynx.e.a.b.b.PullUpToLoad);
                }
                this.aQ.cancel();
                this.aQ = null;
            }
            this.aP = null;
        }
        return this.aQ != null;
    }

    public void a(com.lynx.e.a.b.b bVar) {
        com.lynx.e.a.b.b bVar2 = this.aA;
        if (bVar2 != bVar) {
            this.aA = bVar;
            this.aB = bVar;
            g gVar = this.au;
            g gVar2 = this.av;
            com.lynx.e.a.g.c cVar = this.ad;
            if (gVar != null) {
                gVar.a(this, bVar2, bVar);
            }
            if (gVar2 != null) {
                gVar2.a(this, bVar2, bVar);
            }
            if (cVar != null) {
                cVar.a(this, bVar2, bVar);
            }
            if (bVar == com.lynx.e.a.b.b.LoadFinish) {
                this.aI = false;
                return;
            }
            return;
        }
        if (this.aB != bVar2) {
            this.aB = bVar2;
        }
    }

    public void setStateDirectLoading(boolean z) {
        if (this.aA != com.lynx.e.a.b.b.Loading) {
            this.aC = System.currentTimeMillis();
            this.aI = true;
            a(com.lynx.e.a.b.b.Loading);
            com.lynx.e.a.g.b bVar = this.ac;
            if (bVar != null) {
                if (z) {
                    bVar.a(this);
                }
            } else if (this.ad == null) {
                c(2000);
            }
            g gVar = this.av;
            if (gVar != null) {
                int i = this.am;
                gVar.b(this, i, (int) (this.ar * i));
            }
            if (this.ad == null || !ZeusTransformUtils.instanceOf(this.av, e.class)) {
                return;
            }
            com.lynx.e.a.g.c cVar = this.ad;
            if (z) {
                cVar.a(this);
            }
            com.lynx.e.a.g.c cVar2 = this.ad;
            e eVar = (e) ZeusTransformUtils.preCheckCast(this.av, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i2 = this.am;
            cVar2.b(eVar, i2, (int) (this.ar * i2));
        }
    }

    public void setStateLoading(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.lynx.e.a.a.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.setStateDirectLoading(z);
            }
        };
        a(com.lynx.e.a.b.b.LoadReleased);
        ValueAnimator a = this.az.a(-this.am);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        g gVar = this.av;
        if (gVar != null) {
            int i = this.am;
            gVar.a(this, i, (int) (this.ar * i));
        }
        if (this.ad != null && ZeusTransformUtils.instanceOf(this.av, e.class)) {
            com.lynx.e.a.g.c cVar = this.ad;
            e eVar = (e) ZeusTransformUtils.preCheckCast(this.av, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i2 = this.am;
            cVar.a(eVar, i2, (int) (this.ar * i2));
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setStateRefreshing(final boolean z) {
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.lynx.e.a.a.3
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.aC = System.currentTimeMillis();
                a.this.a(com.lynx.e.a.b.b.Refreshing);
                if (a.this.ab != null) {
                    if (z) {
                        a.this.ab.a_(a.this);
                    }
                } else if (a.this.ad == null) {
                    a.this.b(3000);
                }
                if (a.this.au != null) {
                    g gVar = a.this.au;
                    a aVar = a.this;
                    gVar.b(aVar, aVar.ak, (int) (a.this.aq * a.this.ak));
                }
                if (a.this.ad == null || !ZeusTransformUtils.instanceOf(a.this.au, f.class)) {
                    return;
                }
                if (z) {
                    a.this.ad.a_(a.this);
                }
                a.this.ad.b((f) ZeusTransformUtils.preCheckCast(a.this.au, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a.this.ak, (int) (a.this.aq * a.this.ak));
            }
        };
        a(com.lynx.e.a.b.b.RefreshReleased);
        ValueAnimator a = this.az.a(this.ak);
        if (a != null) {
            a.addListener(animatorListenerAdapter);
        }
        g gVar = this.au;
        if (gVar != null) {
            int i = this.ak;
            gVar.a(this, i, (int) (this.aq * i));
        }
        if (this.ad != null && ZeusTransformUtils.instanceOf(this.au, f.class)) {
            com.lynx.e.a.g.c cVar = this.ad;
            f fVar = (f) ZeusTransformUtils.preCheckCast(this.au, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            int i2 = this.ak;
            cVar.a(fVar, i2, (int) (this.aq * i2));
        }
        if (a == null) {
            animatorListenerAdapter.onAnimationEnd(null);
        }
    }

    public void setViceState(com.lynx.e.a.b.b bVar) {
        if (this.aA.u && this.aA.r != bVar.r) {
            a(com.lynx.e.a.b.b.None);
        }
        if (this.aB != bVar) {
            this.aB = bVar;
        }
    }

    public boolean a(boolean z, g gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return z || this.M || gVar2 == null || gVar2.getSpinnerStyle() == com.lynx.e.a.b.c.c;
    }

    public boolean a(boolean z) {
        return z && !this.M;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SmartRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class b implements Runnable {
        int a;
        float d;
        int b = 0;
        int c = 10;
        float e = 0.98f;
        long f = 0;
        long g = AnimationUtils.currentAnimationTimeMillis();

        b(float f) {
            this.d = f;
            this.a = a.this.c;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0032, code lost:
        
            if (r0.a(r0.C) != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0056, code lost:
        
            if (r0.a(r0.C) != false) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0073, code lost:
        
            if (r10.h.c > r10.h.ak) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0061, code lost:
        
            if (r10.h.c >= (-r10.h.am)) goto L29;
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
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.e.a.a.b.a():java.lang.Runnable");
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.aP != this || a.this.aA.w) {
                return;
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            long j = currentAnimationTimeMillis - this.g;
            float pow = (float) (this.d * Math.pow(this.e, ((float) (currentAnimationTimeMillis - this.f)) / (1000.0f / this.c)));
            this.d = pow;
            float f = pow * ((((float) j) * 1.0f) / 1000.0f);
            if (Math.abs(f) > 1.0f) {
                this.g = currentAnimationTimeMillis;
                this.a = (int) (this.a + f);
                if (a.this.c * this.a > 0) {
                    a.this.az.a(this.a, true);
                    a.this.ay.postDelayed(this, this.c);
                    return;
                }
                a.this.aP = null;
                a.this.az.a(0, true);
                com.lynx.e.a.h.b.a(a.this.aw.b(), (int) (-this.d));
                if (!a.this.aI || f <= 0.0f) {
                    return;
                }
                a.this.aI = false;
                return;
            }
            a.this.aP = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: SmartRefreshLayout.java */
    /* renamed from: com.lynx.e.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class RunnableC0142a implements Runnable {
        int c;
        float f;
        int a = 0;
        int b = 10;
        float e = 0.0f;
        long d = AnimationUtils.currentAnimationTimeMillis();

        RunnableC0142a(float f, int i) {
            this.f = f;
            this.c = i;
            a.this.ay.postDelayed(this, this.b);
            if (f > 0.0f) {
                a.this.az.a(com.lynx.e.a.b.b.PullDownToRefresh);
            } else {
                a.this.az.a(com.lynx.e.a.b.b.PullUpToLoad);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.this.aP != this || a.this.aA.w) {
                return;
            }
            if (Math.abs(a.this.c) >= Math.abs(this.c)) {
                if (this.c != 0) {
                    double d = this.f;
                    this.a = this.a + 1;
                    this.f = (float) (d * Math.pow(0.44999998807907104d, r4 * 2));
                } else {
                    double d2 = this.f;
                    this.a = this.a + 1;
                    this.f = (float) (d2 * Math.pow(0.8500000238418579d, r4 * 2));
                }
            } else {
                double d3 = this.f;
                this.a = this.a + 1;
                this.f = (float) (d3 * Math.pow(0.949999988079071d, r4 * 2));
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float f = this.f * ((((float) (currentAnimationTimeMillis - this.d)) * 1.0f) / 1000.0f);
            if (Math.abs(f) >= 1.0f) {
                this.d = currentAnimationTimeMillis;
                float f2 = this.e + f;
                this.e = f2;
                a.this.c(f2);
                a.this.ay.postDelayed(this, this.b);
                return;
            }
            if (a.this.aB.u && a.this.aB.r) {
                a.this.az.a(com.lynx.e.a.b.b.PullDownCanceled);
            } else if (a.this.aB.u && a.this.aB.s) {
                a.this.az.a(com.lynx.e.a.b.b.PullUpCanceled);
            }
            a.this.aP = null;
            if (Math.abs(a.this.c) >= Math.abs(this.c)) {
                int min = Math.min(Math.max((int) com.lynx.e.a.h.b.a(Math.abs(a.this.c - this.c)), 30), 100) * 10;
                a aVar = a.this;
                aVar.a(this.c, 0, aVar.z, min);
            }
        }
    }

    public ValueAnimator a(int i, int i2, Interpolator interpolator, int i3) {
        Interpolator interpolator2 = (Interpolator) ZeusTransformUtils.wrapperContextForParams(interpolator, Interpolator.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.c == i) {
            return null;
        }
        ValueAnimator valueAnimator = this.aQ;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.aP = null;
        ValueAnimator ofInt = ValueAnimator.ofInt(this.c, i);
        this.aQ = ofInt;
        ofInt.setDuration(i3);
        this.aQ.setInterpolator(interpolator2);
        this.aQ.addListener(new AnimatorListenerAdapter() { // from class: com.lynx.e.a.a.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                a.this.aQ = null;
                if (a.this.c == 0 && a.this.aA != com.lynx.e.a.b.b.None && !a.this.aA.v && !a.this.aA.u) {
                    a.this.a(com.lynx.e.a.b.b.None);
                } else if (a.this.aA != a.this.aB) {
                    a aVar = a.this;
                    aVar.setViceState(aVar.aA);
                }
            }
        });
        this.aQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.e.a.a.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                a.this.az.a(((Integer) ZeusTransformUtils.preCheckCast(valueAnimator2.getAnimatedValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), false);
            }
        });
        this.aQ.setStartDelay(i2);
        this.aQ.start();
        return this.aQ;
    }

    public void b(float f) {
        if (this.aQ == null) {
            if (f > 0.0f && (this.aA == com.lynx.e.a.b.b.Refreshing || this.aA == com.lynx.e.a.b.b.TwoLevel)) {
                this.aP = new RunnableC0142a(f, this.ak);
                return;
            }
            if (f < 0.0f && (this.aA == com.lynx.e.a.b.b.Loading || ((this.H && this.T && this.U && a(this.C)) || (this.L && !this.T && a(this.C) && this.aA != com.lynx.e.a.b.b.Refreshing)))) {
                this.aP = new RunnableC0142a(f, -this.am);
            } else if (this.c == 0 && this.J) {
                this.aP = new RunnableC0142a(f, 0);
            }
        }
    }

    public void a() {
        if (this.aA == com.lynx.e.a.b.b.TwoLevel) {
            if (this.w > -1000 && this.c > getMeasuredHeight() / 2) {
                ValueAnimator a = this.az.a(getMeasuredHeight());
                if (a != null) {
                    a.setDuration(this.f);
                    return;
                }
                return;
            }
            if (this.o) {
                this.az.b();
                return;
            }
            return;
        }
        if (this.aA == com.lynx.e.a.b.b.Loading || (this.H && this.T && this.U && this.c < 0 && a(this.C))) {
            int i = this.c;
            int i2 = this.am;
            if (i < (-i2)) {
                this.az.a(-i2);
                return;
            } else {
                if (i > 0) {
                    this.az.a(0);
                    return;
                }
                return;
            }
        }
        if (this.aA == com.lynx.e.a.b.b.Refreshing) {
            int i3 = this.c;
            int i4 = this.ak;
            if (i3 > i4) {
                this.az.a(i4);
                return;
            } else {
                if (i3 < 0) {
                    this.az.a(0);
                    return;
                }
                return;
            }
        }
        if (this.aA == com.lynx.e.a.b.b.PullDownToRefresh) {
            this.az.a(com.lynx.e.a.b.b.PullDownCanceled);
            return;
        }
        if (this.aA == com.lynx.e.a.b.b.PullUpToLoad) {
            this.az.a(com.lynx.e.a.b.b.PullUpCanceled);
            return;
        }
        if (this.aA == com.lynx.e.a.b.b.ReleaseToRefresh) {
            this.az.a(com.lynx.e.a.b.b.Refreshing);
            return;
        }
        if (this.aA == com.lynx.e.a.b.b.ReleaseToLoad) {
            this.az.a(com.lynx.e.a.b.b.Loading);
            return;
        }
        if (this.aA == com.lynx.e.a.b.b.ReleaseToTwoLevel) {
            this.az.a(com.lynx.e.a.b.b.TwoLevelReleased);
            return;
        }
        if (this.aA == com.lynx.e.a.b.b.RefreshReleased) {
            if (this.aQ == null) {
                this.az.a(this.ak);
            }
        } else if (this.aA == com.lynx.e.a.b.b.LoadReleased) {
            if (this.aQ == null) {
                this.az.a(-this.am);
            }
        } else if (this.c != 0) {
            this.az.a(0);
        }
    }

    public void c(float f) {
        float f2 = (!this.ag || this.P || f >= 0.0f || this.aw.d()) ? f : 0.0f;
        if (this.aA == com.lynx.e.a.b.b.TwoLevel && f2 > 0.0f) {
            this.az.a(Math.min((int) f2, getMeasuredHeight()), true);
        } else if (this.aA == com.lynx.e.a.b.b.Refreshing && f2 >= 0.0f) {
            int i = this.ak;
            if (f2 < i) {
                this.az.a((int) f2, true);
            } else {
                double d2 = (this.aq - 1.0f) * i;
                int max = Math.max((this.h * 4) / 3, getHeight());
                int i2 = this.ak;
                double d3 = max - i2;
                double max2 = Math.max(0.0f, (f2 - i2) * this.m);
                double d4 = -max2;
                if (d3 == 0.0d) {
                    d3 = 1.0d;
                }
                this.az.a(((int) Math.min(d2 * (1.0d - Math.pow(100.0d, d4 / d3)), max2)) + this.ak, true);
            }
        } else if (f2 < 0.0f && (this.aA == com.lynx.e.a.b.b.Loading || ((this.H && this.T && this.U && a(this.C)) || (this.L && !this.T && a(this.C))))) {
            int i3 = this.am;
            if (f2 > (-i3)) {
                this.az.a((int) f2, true);
            } else {
                double d5 = (this.ar - 1.0f) * i3;
                int max3 = Math.max((this.h * 4) / 3, getHeight());
                int i4 = this.am;
                double d6 = max3 - i4;
                double d7 = -Math.min(0.0f, (i4 + f2) * this.m);
                double d8 = -d7;
                if (d6 == 0.0d) {
                    d6 = 1.0d;
                }
                this.az.a(((int) (-Math.min(d5 * (1.0d - Math.pow(100.0d, d8 / d6)), d7))) - this.am, true);
            }
        } else if (f2 >= 0.0f) {
            double d9 = this.aq * this.ak;
            double max4 = Math.max(this.h / 2, getHeight());
            double max5 = Math.max(0.0f, this.m * f2);
            double d10 = -max5;
            if (max4 == 0.0d) {
                max4 = 1.0d;
            }
            this.az.a((int) Math.min(d9 * (1.0d - Math.pow(100.0d, d10 / max4)), max5), true);
        } else {
            double d11 = this.ar * this.am;
            double max6 = Math.max(this.h / 2, getHeight());
            double d12 = -Math.min(0.0f, this.m * f2);
            double d13 = -d12;
            if (max6 == 0.0d) {
                max6 = 1.0d;
            }
            this.az.a((int) (-Math.min(d11 * (1.0d - Math.pow(100.0d, d13 / max6)), d12)), true);
        }
        if (!this.L || this.T || !a(this.C) || f2 >= 0.0f || this.aA == com.lynx.e.a.b.b.Refreshing || this.aA == com.lynx.e.a.b.b.Loading || this.aA == com.lynx.e.a.b.b.LoadFinish) {
            return;
        }
        if (this.S) {
            this.aP = null;
            this.az.a(-this.am);
        }
        setStateDirectLoading(false);
        this.ay.postDelayed(new Runnable() { // from class: com.lynx.e.a.a.6
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.ac != null) {
                    a.this.ac.a(a.this);
                } else if (a.this.ad == null) {
                    a.this.c(2000);
                }
                com.lynx.e.a.g.c cVar = a.this.ad;
                if (cVar != null) {
                    cVar.a(a.this);
                }
            }
        }, this.g);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new c((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    /* compiled from: SmartRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class c extends ViewGroup.MarginLayoutParams {
        public int a;
        public com.lynx.e.a.b.c b;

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
                r3.a = r0
                r0 = 0
                r3.b = r0
                int[] r0 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout
                android.content.res.TypedArray r4 = r4.obtainStyledAttributes(r5, r0)
                int r5 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout_layout_srlBackgroundColor
                java.lang.String r0 = "styleable"
                java.lang.String r1 = "SmartRefreshLayout_Layout_layout_srlBackgroundColor"
                int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
                int r1 = r3.a
                int r5 = r4.getColor(r5, r1)
                r3.a = r5
                int r5 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle
                java.lang.String r1 = "SmartRefreshLayout_Layout_layout_srlSpinnerStyle"
                int r5 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r5, r0, r1)
                boolean r5 = r4.hasValue(r5)
                if (r5 == 0) goto L55
                com.lynx.e.a.b.c[] r5 = com.lynx.e.a.b.c.f
                int r2 = com.byted.broadcast.lite.R.styleable.SmartRefreshLayout_Layout_layout_srlSpinnerStyle
                int r0 = com.volcengine.zeus.transform.ZeusTransformUtils.mapRes(r2, r0, r1)
                com.lynx.e.a.b.c r1 = com.lynx.e.a.b.c.a
                int r1 = r1.g
                int r0 = r4.getInt(r0, r1)
                r5 = r5[r0]
                r3.b = r5
            L55:
                r4.recycle()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.e.a.a.c.<init>(android.content.Context, android.util.AttributeSet):void");
        }

        public c(int i, int i2) {
            super(i, i2);
            this.a = 0;
            this.b = null;
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.aj.getNestedScrollAxes();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i) {
        return (isEnabled() && isNestedScrollingEnabled() && (i & 2) != 0) && (this.K || this.B || this.C);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i) {
        this.aj.onNestedScrollAccepted(view, view2, i);
        this.ai.startNestedScroll(i & 2);
        this.af = this.c;
        this.ag = true;
        a(0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        int i3 = this.af;
        int i4 = 0;
        if (i2 * i3 > 0) {
            if (Math.abs(i2) > Math.abs(this.af)) {
                int i5 = this.af;
                this.af = 0;
                i4 = i5;
            } else {
                this.af -= i2;
                i4 = i2;
            }
            c(this.af);
        } else if (i2 > 0 && this.aI) {
            int i6 = i3 - i2;
            this.af = i6;
            c(i6);
            i4 = i2;
        }
        this.ai.dispatchNestedPreScroll(i, i2 - i4, iArr, (int[]) null);
        iArr[1] = iArr[1] + i4;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        j jVar;
        j jVar2;
        boolean dispatchNestedScroll = this.ai.dispatchNestedScroll(i, i2, i3, i4, this.ah);
        int i5 = i4 + this.ah[1];
        if ((i5 < 0 && ((this.B || this.K) && (this.af != 0 || (jVar2 = this.ae) == null || jVar2.a(this.aw.a())))) || (i5 > 0 && ((this.C || this.K) && (this.af != 0 || (jVar = this.ae) == null || jVar.b(this.aw.a()))))) {
            if (this.aB == com.lynx.e.a.b.b.None || this.aB.v) {
                this.az.a(i5 > 0 ? com.lynx.e.a.b.b.PullUpToLoad : com.lynx.e.a.b.b.PullDownToRefresh);
                if (!dispatchNestedScroll) {
                    ViewParent parent = getParent();
                    if (ZeusTransformUtils.instanceOf(parent, ViewGroup.class)) {
                        ((ViewGroup) ZeusTransformUtils.preCheckCast(parent, ViewGroup.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).requestDisallowInterceptTouchEvent(true);
                    }
                }
            }
            int i6 = this.af - i5;
            this.af = i6;
            c(i6);
        }
        if (!this.aI || i2 >= 0) {
            return;
        }
        this.aI = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f, float f2) {
        return (this.aI && f2 > 0.0f) || a(-f2) || this.ai.dispatchNestedPreFling(f, f2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f, float f2, boolean z) {
        return this.ai.dispatchNestedFling(f, f2, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.aj.onStopNestedScroll(view);
        this.ag = false;
        this.af = 0;
        a();
        this.ai.stopNestedScroll();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        this.Q = z;
        this.ai.setNestedScrollingEnabled(z);
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.Q && (this.K || this.B || this.C);
    }

    public i b(boolean z) {
        this.V = true;
        this.C = z;
        return this;
    }

    public i c(boolean z) {
        this.B = z;
        return this;
    }

    @Override // com.lynx.e.a.a.i
    public i d(boolean z) {
        setNestedScrollingEnabled(z);
        return this;
    }

    public i a(f fVar) {
        return a((f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -1, -2);
    }

    public i a(f fVar, int i, int i2) {
        g gVar;
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar2 = this.au;
        if (gVar2 != null) {
            super.removeView(gVar2.getView());
        }
        this.au = fVar2;
        this.aD = 0;
        this.aF = false;
        this.al = this.al.a();
        if (this.au.getSpinnerStyle().h) {
            super.addView(this.au.getView(), getChildCount(), new c(i, i2));
        } else {
            super.addView(this.au.getView(), 0, new c(i, i2));
        }
        int[] iArr = this.A;
        if (iArr != null && (gVar = this.au) != null) {
            gVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public i a(e eVar) {
        return a((e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), -1, -2);
    }

    public i a(e eVar, int i, int i2) {
        g gVar;
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        g gVar2 = this.av;
        if (gVar2 != null) {
            super.removeView(gVar2.getView());
        }
        this.av = eVar2;
        this.aI = false;
        this.aE = 0;
        this.U = false;
        this.aG = false;
        this.an = this.an.a();
        this.C = !this.V || this.C;
        if (this.av.getSpinnerStyle().h) {
            super.addView(this.av.getView(), getChildCount(), new c(i, i2));
        } else {
            super.addView(this.av.getView(), 0, new c(i, i2));
        }
        int[] iArr = this.A;
        if (iArr != null && (gVar = this.av) != null) {
            gVar.setPrimaryColors(iArr);
        }
        return this;
    }

    public i a(View view) {
        return a(view, -1, -1);
    }

    public i a(View view, int i, int i2) {
        d dVar = this.aw;
        if (dVar != null) {
            super.removeView(dVar.a());
        }
        super.addView(view, getChildCount(), new c(i, i2));
        this.aw = new com.lynx.e.a.e.a(view);
        if (this.aH) {
            View findViewById = findViewById(this.q);
            View findViewById2 = findViewById(this.r);
            this.aw.a(this.ae);
            this.aw.a(this.P);
            this.aw.a(this.az, findViewById, findViewById2);
        }
        g gVar = this.au;
        if (gVar != null && gVar.getSpinnerStyle().h) {
            super.bringChildToFront(this.au.getView());
        }
        g gVar2 = this.av;
        if (gVar2 != null && gVar2.getSpinnerStyle().h) {
            super.bringChildToFront(this.av.getView());
        }
        return this;
    }

    public e getRefreshFooter() {
        if (ZeusTransformUtils.instanceOf(this.av, e.class)) {
            return (e) ZeusTransformUtils.preCheckCast(this.av, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public f getRefreshHeader() {
        if (ZeusTransformUtils.instanceOf(this.au, f.class)) {
            return (f) ZeusTransformUtils.preCheckCast(this.au, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return null;
    }

    public com.lynx.e.a.b.b getState() {
        return this.aA;
    }

    public i a(com.lynx.e.a.g.d dVar) {
        this.ab = (com.lynx.e.a.g.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.lynx.e.a.g.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public i a(com.lynx.e.a.g.b bVar) {
        com.lynx.e.a.g.b bVar2 = (com.lynx.e.a.g.b) ZeusTransformUtils.wrapperContextForParams(bVar, com.lynx.e.a.g.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.ac = bVar2;
        this.C = this.C || !(this.V || bVar2 == null);
        return this;
    }

    public i a(com.lynx.e.a.g.c cVar) {
        this.ad = (com.lynx.e.a.g.c) ZeusTransformUtils.wrapperContextForParams(cVar, com.lynx.e.a.g.c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        return this;
    }

    public i e(boolean z) {
        if (this.aA == com.lynx.e.a.b.b.Refreshing && z) {
            d();
        } else if (this.aA == com.lynx.e.a.b.b.Loading && z) {
            e();
        } else if (this.T != z) {
            this.T = z;
            if (ZeusTransformUtils.instanceOf(this.av, e.class)) {
                if (((e) ZeusTransformUtils.preCheckCast(this.av, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(z)) {
                    this.U = true;
                    if (this.T && this.H && this.c > 0 && this.av.getSpinnerStyle() == com.lynx.e.a.b.c.a && a(this.C) && a(this.B, this.au)) {
                        this.av.getView().setTranslationY(this.c);
                    }
                } else {
                    this.U = false;
                    new RuntimeException("Footer:" + this.av + " NoMoreData is not supported").printStackTrace();
                }
            }
        }
        return this;
    }

    public i b() {
        return f(true);
    }

    public i c() {
        return g(true);
    }

    public i b(int i) {
        return a(i, true, Boolean.FALSE);
    }

    public i f(boolean z) {
        if (z) {
            return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aC))), 300) << 16, true, Boolean.FALSE);
        }
        return a(0, false, (Boolean) null);
    }

    public i a(int i, final boolean z, final Boolean bool) {
        final int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        Runnable runnable = new Runnable() { // from class: com.lynx.e.a.a.7
            int a = 0;

            @Override // java.lang.Runnable
            public void run() {
                if (this.a == 0) {
                    if (a.this.aA == com.lynx.e.a.b.b.None && a.this.aB == com.lynx.e.a.b.b.Refreshing) {
                        a.this.aB = com.lynx.e.a.b.b.None;
                    } else if (a.this.aQ != null && a.this.aA.r && (a.this.aA.u || a.this.aA == com.lynx.e.a.b.b.RefreshReleased)) {
                        ValueAnimator valueAnimator = a.this.aQ;
                        a.this.aQ = null;
                        valueAnimator.cancel();
                        a.this.az.a(com.lynx.e.a.b.b.None);
                    } else if (a.this.aA == com.lynx.e.a.b.b.Refreshing && a.this.au != null && a.this.aw != null) {
                        this.a++;
                        a.this.ay.postDelayed(this, i2);
                        a.this.a(com.lynx.e.a.b.b.RefreshFinish);
                        if (bool == Boolean.FALSE) {
                            a.this.e(false);
                        }
                    }
                    if (bool == Boolean.TRUE) {
                        a.this.e(true);
                        return;
                    }
                    return;
                }
                int a = a.this.au.a(a.this, z);
                if (a.this.ad != null && ZeusTransformUtils.instanceOf(a.this.au, f.class)) {
                    a.this.ad.a((f) ZeusTransformUtils.preCheckCast(a.this.au, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), z);
                }
                if (a < Integer.MAX_VALUE) {
                    if (a.this.o || a.this.ag) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (a.this.o) {
                            a aVar = a.this;
                            aVar.j = aVar.l;
                            a.this.e = 0;
                            a.this.o = false;
                            a aVar2 = a.this;
                            a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, aVar2.k, (a.this.l + a.this.c) - (a.this.b * 2), 0));
                            a aVar3 = a.this;
                            a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, aVar3.k, a.this.l + a.this.c, 0));
                        }
                        if (a.this.ag) {
                            a.this.af = 0;
                            a aVar4 = a.this;
                            a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, aVar4.k, a.this.l, 0));
                            a.this.ag = false;
                            a.this.e = 0;
                        }
                    }
                    if (a.this.c > 0) {
                        a aVar5 = a.this;
                        ValueAnimator a2 = aVar5.a(0, a, aVar5.z, a.this.g);
                        ValueAnimator.AnimatorUpdateListener a3 = a.this.O ? a.this.aw.a(a.this.c) : null;
                        if (a2 == null || a3 == null) {
                            return;
                        }
                        a2.addUpdateListener(a3);
                        return;
                    }
                    if (a.this.c < 0) {
                        a aVar6 = a.this;
                        aVar6.a(0, a, aVar6.z, a.this.g);
                    } else {
                        a.this.az.a(0, false);
                        a.this.az.a(com.lynx.e.a.b.b.None);
                    }
                }
            }
        };
        if (i3 > 0) {
            this.ay.postDelayed(runnable, i3);
        } else {
            runnable.run();
        }
        return this;
    }

    public i d() {
        return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aC))), 300) << 16, true, Boolean.TRUE);
    }

    public i c(int i) {
        return a(i, true, false);
    }

    public i g(boolean z) {
        return a(z ? Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aC))), 300) << 16 : 0, z, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: SmartRefreshLayout.java */
    /* renamed from: com.lynx.e.a.a$8, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class AnonymousClass8 implements Runnable {
        int a = 0;
        final /* synthetic */ int b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;

        AnonymousClass8(int i, boolean z, boolean z2) {
            this.b = i;
            this.c = z;
            this.d = z2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a == 0) {
                if (a.this.aA == com.lynx.e.a.b.b.None && a.this.aB == com.lynx.e.a.b.b.Loading) {
                    a.this.aB = com.lynx.e.a.b.b.None;
                } else if (a.this.aQ != null && ((a.this.aA.u || a.this.aA == com.lynx.e.a.b.b.LoadReleased) && a.this.aA.s)) {
                    ValueAnimator valueAnimator = a.this.aQ;
                    a.this.aQ = null;
                    valueAnimator.cancel();
                    a.this.az.a(com.lynx.e.a.b.b.None);
                } else if (a.this.aA == com.lynx.e.a.b.b.Loading && a.this.av != null && a.this.aw != null) {
                    this.a++;
                    a.this.ay.postDelayed(this, this.b);
                    a.this.a(com.lynx.e.a.b.b.LoadFinish);
                    return;
                }
                if (this.c) {
                    a.this.e(true);
                    return;
                }
                return;
            }
            int a = a.this.av.a(a.this, this.d);
            if (a.this.ad != null && ZeusTransformUtils.instanceOf(a.this.av, e.class)) {
                a.this.ad.a((e) ZeusTransformUtils.preCheckCast(a.this.av, e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.d);
            }
            if (a < Integer.MAX_VALUE) {
                final int max = a.this.c - (this.c && a.this.H && a.this.c < 0 && a.this.aw.d() ? Math.max(a.this.c, -a.this.am) : 0);
                if (a.this.o || a.this.ag) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (a.this.o) {
                        a aVar = a.this;
                        aVar.j = aVar.l;
                        a aVar2 = a.this;
                        aVar2.e = aVar2.c - max;
                        a.this.o = false;
                        int i = a.this.G ? max : 0;
                        a aVar3 = a.this;
                        float f = i;
                        a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 0, aVar3.k, a.this.l + f + (a.this.b * 2), 0));
                        a aVar4 = a.this;
                        a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 2, aVar4.k, a.this.l + f, 0));
                    }
                    if (a.this.ag) {
                        a.this.af = 0;
                        a aVar5 = a.this;
                        a.super.dispatchTouchEvent(MotionEvent.obtain(currentTimeMillis, currentTimeMillis, 1, aVar5.k, a.this.l, 0));
                        a.this.ag = false;
                        a.this.e = 0;
                    }
                }
                a.this.ay.postDelayed(new Runnable() { // from class: com.lynx.e.a.a.8.1
                    @Override // java.lang.Runnable
                    public void run() {
                        ValueAnimator valueAnimator2;
                        ValueAnimator.AnimatorUpdateListener a2 = (!a.this.N || max >= 0) ? null : a.this.aw.a(a.this.c);
                        if (a2 != null) {
                            a2.onAnimationUpdate(ValueAnimator.ofInt(0, 0));
                        }
                        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.lynx.e.a.a.8.1.1
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                a.this.aI = false;
                                if (AnonymousClass8.this.c) {
                                    a.this.e(true);
                                }
                                if (a.this.aA == com.lynx.e.a.b.b.LoadFinish) {
                                    a.this.a(com.lynx.e.a.b.b.None);
                                }
                            }
                        };
                        if (a.this.c > 0) {
                            valueAnimator2 = a.this.az.a(0);
                        } else {
                            if (a2 != null || a.this.c == 0) {
                                if (a.this.aQ != null) {
                                    a.this.aQ.cancel();
                                    a.this.aQ = null;
                                }
                                a.this.az.a(0, false);
                                a.this.az.a(com.lynx.e.a.b.b.None);
                            } else if (AnonymousClass8.this.c && a.this.H) {
                                if (a.this.c >= (-a.this.am)) {
                                    a.this.a(com.lynx.e.a.b.b.None);
                                } else {
                                    valueAnimator2 = a.this.az.a(-a.this.am);
                                }
                            } else {
                                valueAnimator2 = a.this.az.a(0);
                            }
                            valueAnimator2 = null;
                        }
                        if (valueAnimator2 != null) {
                            valueAnimator2.addListener(animatorListenerAdapter);
                        } else {
                            animatorListenerAdapter.onAnimationEnd(null);
                        }
                    }
                }, a.this.c < 0 ? a : 0L);
            }
        }
    }

    public i a(int i, boolean z, boolean z2) {
        int i2 = i >> 16;
        int i3 = (i << 16) >> 16;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8(i2, z2, z);
        if (i3 > 0) {
            this.ay.postDelayed(anonymousClass8, i3);
        } else {
            anonymousClass8.run();
        }
        return this;
    }

    public i e() {
        return a(Math.min(Math.max(0, 300 - ((int) (System.currentTimeMillis() - this.aC))), 300) << 16, true, true);
    }

    public boolean a(int i, final int i2, final float f, final boolean z) {
        if (this.aA != com.lynx.e.a.b.b.None || !a(this.B)) {
            return false;
        }
        Runnable runnable = new Runnable() { // from class: com.lynx.e.a.a.9
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.aB != com.lynx.e.a.b.b.Refreshing) {
                    return;
                }
                if (a.this.aQ != null) {
                    a.this.aQ.cancel();
                }
                a.this.k = r0.getMeasuredWidth() / 2.0f;
                a.this.az.a(com.lynx.e.a.b.b.PullDownToRefresh);
                a aVar = a.this;
                aVar.aQ = ValueAnimator.ofInt(aVar.c, (int) (a.this.ak * f));
                a.this.aQ.setDuration(i2);
                a.this.aQ.setInterpolator(new com.lynx.e.a.h.b(com.lynx.e.a.h.b.a));
                a.this.aQ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lynx.e.a.a.9.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        if (a.this.aQ != null) {
                            a.this.az.a(((Integer) ZeusTransformUtils.preCheckCast(valueAnimator.getAnimatedValue(), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue(), true);
                        }
                    }
                });
                a.this.aQ.addListener(new AnimatorListenerAdapter() { // from class: com.lynx.e.a.a.9.2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        if (a.this.aQ != null) {
                            a.this.aQ = null;
                            if (a.this.aA != com.lynx.e.a.b.b.ReleaseToRefresh) {
                                a.this.az.a(com.lynx.e.a.b.b.ReleaseToRefresh);
                            }
                            a.this.setStateRefreshing(!z);
                        }
                    }
                });
                a.this.aQ.start();
            }
        };
        setViceState(com.lynx.e.a.b.b.Refreshing);
        if (i > 0) {
            this.ay.postDelayed(runnable, i);
            return true;
        }
        runnable.run();
        return true;
    }

    public static void setDefaultRefreshHeaderCreator(b bVar) {
        aK = (b) ZeusTransformUtils.wrapperContextForParams(bVar, b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setDefaultRefreshFooterCreator(com.lynx.e.a.a.a aVar) {
        aJ = (com.lynx.e.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.lynx.e.a.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void setDefaultRefreshInitializer(c cVar) {
        aL = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* compiled from: SmartRefreshLayout.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class d implements h {
        public d() {
        }

        @Override // com.lynx.e.a.a.h
        public i a() {
            return a.this;
        }

        @Override // com.lynx.e.a.a.h
        public h a(com.lynx.e.a.b.b bVar) {
            switch (AnonymousClass2.a[bVar.ordinal()]) {
                case 1:
                    if (a.this.aA != com.lynx.e.a.b.b.None && a.this.c == 0) {
                        a.this.a(com.lynx.e.a.b.b.None);
                        return null;
                    }
                    if (a.this.c == 0) {
                        return null;
                    }
                    a(0);
                    return null;
                case 2:
                    if (!a.this.aA.v) {
                        a aVar = a.this;
                        if (aVar.a(aVar.B)) {
                            a.this.a(com.lynx.e.a.b.b.PullDownToRefresh);
                            return null;
                        }
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.PullDownToRefresh);
                    return null;
                case 3:
                    a aVar2 = a.this;
                    if (aVar2.a(aVar2.C) && !a.this.aA.v && !a.this.aA.w && (!a.this.T || !a.this.H || !a.this.U)) {
                        a.this.a(com.lynx.e.a.b.b.PullUpToLoad);
                        return null;
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.PullUpToLoad);
                    return null;
                case 4:
                    if (!a.this.aA.v) {
                        a aVar3 = a.this;
                        if (aVar3.a(aVar3.B)) {
                            a.this.a(com.lynx.e.a.b.b.PullDownCanceled);
                            a(com.lynx.e.a.b.b.None);
                            return null;
                        }
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.PullDownCanceled);
                    return null;
                case 5:
                    a aVar4 = a.this;
                    if (aVar4.a(aVar4.C) && !a.this.aA.v && (!a.this.T || !a.this.H || !a.this.U)) {
                        a.this.a(com.lynx.e.a.b.b.PullUpCanceled);
                        a(com.lynx.e.a.b.b.None);
                        return null;
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.PullUpCanceled);
                    return null;
                case 6:
                    if (!a.this.aA.v) {
                        a aVar5 = a.this;
                        if (aVar5.a(aVar5.B)) {
                            a.this.a(com.lynx.e.a.b.b.ReleaseToRefresh);
                            return null;
                        }
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.ReleaseToRefresh);
                    return null;
                case 7:
                    a aVar6 = a.this;
                    if (aVar6.a(aVar6.C) && !a.this.aA.v && !a.this.aA.w && (!a.this.T || !a.this.H || !a.this.U)) {
                        a.this.a(com.lynx.e.a.b.b.ReleaseToLoad);
                        return null;
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.ReleaseToLoad);
                    return null;
                case 8:
                    if (!a.this.aA.v) {
                        a aVar7 = a.this;
                        if (aVar7.a(aVar7.B)) {
                            a.this.a(com.lynx.e.a.b.b.ReleaseToTwoLevel);
                            return null;
                        }
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.ReleaseToTwoLevel);
                    return null;
                case 9:
                    if (!a.this.aA.v) {
                        a aVar8 = a.this;
                        if (aVar8.a(aVar8.B)) {
                            a.this.a(com.lynx.e.a.b.b.RefreshReleased);
                            return null;
                        }
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.RefreshReleased);
                    return null;
                case 10:
                    if (!a.this.aA.v) {
                        a aVar9 = a.this;
                        if (aVar9.a(aVar9.C)) {
                            a.this.a(com.lynx.e.a.b.b.LoadReleased);
                            return null;
                        }
                    }
                    a.this.setViceState(com.lynx.e.a.b.b.LoadReleased);
                    return null;
                case 11:
                    a.this.setStateRefreshing(true);
                    return null;
                case 12:
                    a.this.setStateLoading(true);
                    return null;
                case 13:
                    if (a.this.aA != com.lynx.e.a.b.b.Refreshing) {
                        return null;
                    }
                    a.this.a(com.lynx.e.a.b.b.RefreshFinish);
                    return null;
                case 14:
                    if (a.this.aA != com.lynx.e.a.b.b.Loading) {
                        return null;
                    }
                    a.this.a(com.lynx.e.a.b.b.LoadFinish);
                    return null;
                case 15:
                    a.this.a(com.lynx.e.a.b.b.TwoLevelReleased);
                    return null;
                case 16:
                    a.this.a(com.lynx.e.a.b.b.TwoLevelFinish);
                    return null;
                case 17:
                    a.this.a(com.lynx.e.a.b.b.TwoLevel);
                    return null;
                default:
                    return null;
            }
        }

        @Override // com.lynx.e.a.a.h
        public h b() {
            if (a.this.aA == com.lynx.e.a.b.b.TwoLevel) {
                a.this.az.a(com.lynx.e.a.b.b.TwoLevelFinish);
                if (a.this.c == 0) {
                    a(0, false);
                    a.this.a(com.lynx.e.a.b.b.None);
                } else {
                    a(0).setDuration(a.this.f);
                }
            }
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:51:0x00f1  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00f4  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00fa  */
        @Override // com.lynx.e.a.a.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public com.lynx.e.a.a.h a(int r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 1111
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.e.a.a.d.a(int, boolean):com.lynx.e.a.a.h");
        }

        @Override // com.lynx.e.a.a.h
        public ValueAnimator a(int i) {
            a aVar = a.this;
            return aVar.a(i, 0, aVar.z, a.this.g);
        }

        @Override // com.lynx.e.a.a.h
        public h a(g gVar, int i) {
            g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (a.this.ax == null && i != 0) {
                a.this.ax = new Paint();
            }
            if (gVar2.equals(a.this.au)) {
                a.this.aD = i;
            } else if (gVar2.equals(a.this.av)) {
                a.this.aE = i;
            }
            return this;
        }
    }

    /* compiled from: SmartRefreshLayout.java */
    /* renamed from: com.lynx.e.a.a$2, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[com.lynx.e.a.b.b.values().length];
            a = iArr;
            try {
                iArr[com.lynx.e.a.b.b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[com.lynx.e.a.b.b.PullDownToRefresh.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[com.lynx.e.a.b.b.PullUpToLoad.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[com.lynx.e.a.b.b.PullDownCanceled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[com.lynx.e.a.b.b.PullUpCanceled.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[com.lynx.e.a.b.b.ReleaseToRefresh.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[com.lynx.e.a.b.b.ReleaseToLoad.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[com.lynx.e.a.b.b.ReleaseToTwoLevel.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[com.lynx.e.a.b.b.RefreshReleased.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[com.lynx.e.a.b.b.LoadReleased.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[com.lynx.e.a.b.b.Refreshing.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[com.lynx.e.a.b.b.Loading.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[com.lynx.e.a.b.b.RefreshFinish.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[com.lynx.e.a.b.b.LoadFinish.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[com.lynx.e.a.b.b.TwoLevelReleased.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[com.lynx.e.a.b.b.TwoLevelFinish.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[com.lynx.e.a.b.b.TwoLevel.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }
}
