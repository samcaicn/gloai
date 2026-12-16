package com.bytedance.android.live.core.widget.bubble;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.bytedance.common.utility.UIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: LiveBubbleView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b%\u0018\u0000 h2\u00020\u0001:\u0005ghijkB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010F\u001a\u00020G2\u0006\u0010H\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\fH\u0002J\b\u0010J\u001a\u00020GH\u0016J\u0006\u0010K\u001a\u00020GJ\u0006\u0010L\u001a\u00020\fJ\u0006\u0010M\u001a\u00020\fJ\u0006\u0010N\u001a\u00020\u0017J\u0006\u0010O\u001a\u00020\fJ\u0006\u0010P\u001a\u00020\fJ\u0010\u0010Q\u001a\u00020\f2\u0006\u0010I\u001a\u00020\fH\u0004J\b\u0010R\u001a\u00020GH\u0002J\u0006\u0010S\u001a\u00020GJ\b\u0010T\u001a\u00020GH\u0002J\u0006\u0010U\u001a\u00020GJ\u0006\u0010V\u001a\u00020GJ\u0012\u0010W\u001a\u00020G2\b\u0010X\u001a\u0004\u0018\u00010?H\u0002J \u0010Y\u001a\u00020G2\u0006\u0010Z\u001a\u00020?2\u0006\u0010I\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u0013H\u0002J\b\u0010\\\u001a\u00020GH\u0002J\u0014\u0010]\u001a\u00020G2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020)0(J \u0010_\u001a\u00020G2\b\u0010Z\u001a\u0004\u0018\u00010?2\u0006\u0010I\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u0013J(\u0010_\u001a\u00020G2\b\u0010Z\u001a\u0004\u0018\u00010?2\u0006\u0010I\u001a\u00020\f2\u0006\u0010`\u001a\u00020\n2\u0006\u0010a\u001a\u00020\fJ(\u0010b\u001a\u00020G2\u0006\u0010Z\u001a\u00020?2\u0006\u0010I\u001a\u00020\f2\u0006\u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020\fH\u0016J.\u0010e\u001a\u00020G2\u0006\u0010Z\u001a\u00020?2\u0006\u0010I\u001a\u00020\f2\u0006\u0010c\u001a\u00020\f2\u0006\u0010d\u001a\u00020\f2\u0006\u0010f\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020:X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010;\u001a\u0004\u0018\u00010<X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010>\u001a\u0004\u0018\u00010?X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010D\u001a\u0004\u0018\u00010EX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006l"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView;", "Landroid/widget/PopupWindow;", "builder", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$Builder;", "(Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$Builder;)V", "activity", "Landroid/app/Activity;", "bubbleText", "", "bubbleTextMaxWidth", "", "bubbleTextRes", "", "defaultMargin", "getDefaultMargin", "()I", "setDefaultMargin", "(I)V", "hasCome", "", "isAlreadyDismiss", "isHideVirtualKey", "mAnimTime", "", "mArrowOffset", "mAutoDismissDelayMillis", "mBgColor", "mBorderColor", "mBubbleOffset", "mClickListener", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleClickListener;", "mDismissListener", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleDismissListener;", "mDismissRunnable", "Ljava/lang/Runnable;", "mDmtBubbleLayout", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleLayout;", "mGravity", "mHeight", "mLocationSupplier", "Lcom/bytedance/android/live/core/widget/bubble/SupplierC;", "Landroid/graphics/Point;", "mNeedAddColor", "mNeedArrow", "mNeedOverShoot", "mNeedPath", "mNeedPressFade", "mNeedShadow", "mOutSideTouchable", "mPadding", "mParentHeight", "mParentWidth", "mShadowColor", "mShowListener", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleShowListener;", "mTextColor", "mTextSize", "mTextView", "Landroid/widget/TextView;", "mTypeFace", "Landroid/graphics/Typeface;", "mUseDefaultView", "mView", "Landroid/view/View;", "mWidth", "mXOffset", "mYOffset", "padding", "set", "Landroid/animation/AnimatorSet;", "animatorEasyInOut", "", "isIn", "gravity", "dismiss", "dismissDirectly", "getBubbledHeight", "getBubbledWidth", "getInAnimTime", "getMeasuredHeight", "getMeasuredWidth", "getOrientation", "hideSystemUi", "hideView", "initContentView", "measure", "onDestroy", "setBubbleLayout", "view", "setBubblePosition", "parent", "isMiddle", "setDefaultView", "setLocationSupplier", "locationSupplier", "show", "arrowOffset", "offset", "showAtLocation", "x", "y", "showPopAtLocation", "arrowOffSet", "Builder", "Companion", "OnBubbleClickListener", "OnBubbleDismissListener", "OnBubbleShowListener", "liveui_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.core.widget.a.c, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LiveBubbleView extends PopupWindow {
    private static volatile int T;

    /* renamed from: a, reason: collision with root package name */
    public static final b f3750a = new b(null);
    private float A;
    private int B;
    private int C;
    private boolean D;
    private boolean E;
    private boolean F;
    private int G;
    private LiveBubbleLayout H;
    private TextView I;
    private boolean J;
    private int K;
    private AnimatorSet L;
    private Activity M;
    private View N;
    private c O;
    private e P;
    private d Q;
    private com.bytedance.android.live.core.widget.bubble.d<Point> R;
    private final Runnable S;

    /* renamed from: b, reason: collision with root package name */
    private int f3751b;

    /* renamed from: c, reason: collision with root package name */
    private float f3752c;
    private float d;
    private int e;
    private int f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;
    private int k;
    private boolean l;
    private int m;
    private int n;
    private long o;
    private long p;
    private boolean q;
    private int r;
    private int s;
    private String t;
    private int u;
    private float v;
    private float w;
    private int x;
    private Typeface y;
    private boolean z;

    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleClickListener;", "", "clickBubble", "", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a();
    }

    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleDismissListener;", "", "bubbleDismiss", "", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void a();
    }

    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleShowListener;", "", "bubbleShow", "", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface e {
        void a();
    }

    public final int a(int i) {
        if (i == 3) {
            return 2;
        }
        if (i != 5) {
            if (i == 48) {
                return 3;
            }
            if (i == 80) {
                return 0;
            }
        }
        return 1;
    }

    public LiveBubbleView(a aVar) {
        View view;
        l.d(aVar, "builder");
        this.g = true;
        this.o = 200L;
        this.p = PushUIConfigWrapper.dismissTime;
        this.q = true;
        this.t = "";
        this.w = 13.0f;
        this.z = true;
        this.A = 12.0f;
        this.D = true;
        this.E = true;
        this.M = ZeusTransformUtils.wrapperContext2Activity(ZeusTransformUtils.getActivity(aVar, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.f3751b = aVar.getF3753a();
        this.d = aVar.getF3754b();
        this.e = aVar.getF3755c();
        this.f = aVar.getD();
        this.g = aVar.getE();
        this.h = aVar.getF();
        this.i = aVar.getG();
        this.l = aVar.getH();
        this.m = aVar.getI();
        this.n = aVar.getJ();
        this.o = aVar.getK();
        this.p = aVar.getL();
        this.q = aVar.getM();
        this.N = aVar.getN();
        this.s = aVar.getP();
        this.r = aVar.getO();
        this.t = aVar.getQ();
        this.u = aVar.getR();
        this.v = aVar.getS();
        this.w = aVar.getT();
        this.x = aVar.getV();
        this.y = aVar.getU();
        this.O = aVar.getW();
        this.Q = aVar.getX();
        this.P = aVar.getY();
        this.z = aVar.getZ();
        this.A = aVar.getA();
        this.D = aVar.getB();
        this.j = aVar.getC();
        this.k = aVar.getD();
        this.E = aVar.getE();
        this.G = (int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), 3.0f);
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(this.D);
        setClippingEnabled(false);
        setBackgroundDrawable((Drawable) ZeusTransformUtils.preCheckCast(new ColorDrawable(0), Drawable.class, "com.byted.broadcast.lite"));
        setInputMethodMode(1);
        setSoftInputMode(16);
        if (!this.q && (view = this.N) != null) {
            a(view);
            LiveBubbleLayout liveBubbleLayout = this.H;
            if (liveBubbleLayout == null) {
                l.c("mDmtBubbleLayout");
            }
            liveBubbleLayout.setUseDefaultView(false);
        } else {
            h();
        }
        g();
        this.S = (Runnable) ZeusTransformUtils.preCheckCast(new g(), Runnable.class, "com.byted.broadcast.lite");
    }

    public static final /* synthetic */ LiveBubbleLayout d(LiveBubbleView liveBubbleView) {
        LiveBubbleLayout liveBubbleLayout = liveBubbleView.H;
        if (liveBubbleLayout == null) {
            l.c("mDmtBubbleLayout");
        }
        return liveBubbleLayout;
    }

    private final void g() {
        int i = this.r;
        if (i != 0 && this.s != 0) {
            setWidth(i);
            setHeight(this.s);
            LiveBubbleLayout.g.a(getWidth());
            LiveBubbleLayout.g.b(getHeight());
        }
        if (this.l) {
            i();
        }
        if (this.e != 0) {
            LiveBubbleLayout liveBubbleLayout = this.H;
            if (liveBubbleLayout == null) {
                l.c("mDmtBubbleLayout");
            }
            liveBubbleLayout.setMBgColor(this.e);
        }
        if (this.f != 0) {
            LiveBubbleLayout liveBubbleLayout2 = this.H;
            if (liveBubbleLayout2 == null) {
                l.c("mDmtBubbleLayout");
            }
            liveBubbleLayout2.setMBorderColor(this.f);
        }
        if (!this.E) {
            LiveBubbleLayout liveBubbleLayout3 = this.H;
            if (liveBubbleLayout3 == null) {
                l.c("mDmtBubbleLayout");
            }
            liveBubbleLayout3.setNeedAddColor(false);
        }
        LiveBubbleLayout liveBubbleLayout4 = this.H;
        if (liveBubbleLayout4 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout4.setMNeedPath(this.g);
        LiveBubbleLayout liveBubbleLayout5 = this.H;
        if (liveBubbleLayout5 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout5.setBubbleOrientation(a(this.f3751b));
        if (this.A != 0.0f) {
            LiveBubbleLayout liveBubbleLayout6 = this.H;
            if (liveBubbleLayout6 == null) {
                l.c("mDmtBubbleLayout");
            }
            liveBubbleLayout6.setMPadding(this.A);
        }
    }

    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b6\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0089\u0001\u001a\u00030\u008a\u0001J\u0010\u0010\u008b\u0001\u001a\u00020\u00002\u0007\u0010\u008c\u0001\u001a\u00020\tJ\u0010\u0010\u008d\u0001\u001a\u00020\u00002\u0007\u0010\u008e\u0001\u001a\u00020\u000fJ\u0010\u0010\u008f\u0001\u001a\u00020\u00002\u0007\u0010\u008c\u0001\u001a\u00020\tJ\u0010\u0010\u0090\u0001\u001a\u00020\u00002\u0007\u0010\u0091\u0001\u001a\u00020\u0018J\u0010\u0010\u0092\u0001\u001a\u00020\u00002\u0007\u0010\u0091\u0001\u001a\u00020\u0018J\u0010\u0010\u0093\u0001\u001a\u00020\u00002\u0007\u0010\u0094\u0001\u001a\u00020!J\u0010\u0010\u0095\u0001\u001a\u00020\u00002\u0007\u0010\u0096\u0001\u001a\u00020\u000fJ\u0010\u0010\u0097\u0001\u001a\u00020\u00002\u0007\u0010\u0098\u0001\u001a\u00020\u0018J\u0010\u0010\u0099\u0001\u001a\u00020\u00002\u0007\u0010\u009a\u0001\u001a\u00020\u000fJ\u0010\u0010\u009b\u0001\u001a\u00020\u00002\u0007\u0010\u009c\u0001\u001a\u00020\u000fJ\u0010\u0010\u009d\u0001\u001a\u00020\u00002\u0007\u0010\u009e\u0001\u001a\u00020\u0018J\u0010\u0010\u009f\u0001\u001a\u00020\u00002\u0007\u0010 \u0001\u001a\u00020\u0018J\u0010\u0010¡\u0001\u001a\u00020\u00002\u0007\u0010¢\u0001\u001a\u00020EJ\u0010\u0010£\u0001\u001a\u00020\u00002\u0007\u0010¤\u0001\u001a\u00020EJ\u0010\u0010¥\u0001\u001a\u00020\u00002\u0007\u0010¤\u0001\u001a\u00020EJ\u0010\u0010¦\u0001\u001a\u00020\u00002\u0007\u0010¤\u0001\u001a\u00020EJ\u0010\u0010§\u0001\u001a\u00020\u00002\u0007\u0010¤\u0001\u001a\u00020EJ\u0010\u0010¨\u0001\u001a\u00020\u00002\u0007\u0010¤\u0001\u001a\u00020EJ\u0010\u0010©\u0001\u001a\u00020\u00002\u0007\u0010¤\u0001\u001a\u00020EJ\u0010\u0010ª\u0001\u001a\u00020\u00002\u0007\u0010«\u0001\u001a\u00020-J\u0010\u0010¬\u0001\u001a\u00020\u00002\u0007\u0010«\u0001\u001a\u000209J\u0010\u0010\u00ad\u0001\u001a\u00020\u00002\u0007\u0010«\u0001\u001a\u00020fJ\u0010\u0010®\u0001\u001a\u00020\u00002\u0007\u0010¯\u0001\u001a\u00020EJ\u0010\u0010°\u0001\u001a\u00020\u00002\u0007\u0010±\u0001\u001a\u00020\u000fJ\u0010\u0010²\u0001\u001a\u00020\u00002\u0007\u0010\u0091\u0001\u001a\u00020\u0018J\u0010\u0010³\u0001\u001a\u00020\u00002\u0007\u0010\u0091\u0001\u001a\u00020\u0018J\u0010\u0010´\u0001\u001a\u00020\u00002\u0007\u0010µ\u0001\u001a\u00020\u000fJ\u0010\u0010¶\u0001\u001a\u00020\u00002\u0007\u0010·\u0001\u001a\u00020rJ\u0010\u0010¸\u0001\u001a\u00020\u00002\u0007\u0010¹\u0001\u001a\u00020EJ\u0010\u0010º\u0001\u001a\u00020\u00002\u0007\u0010»\u0001\u001a\u00020{J\u0010\u0010¼\u0001\u001a\u00020\u00002\u0007\u0010½\u0001\u001a\u00020\u0018J\u0010\u0010¾\u0001\u001a\u00020\u00002\u0007\u0010\u008e\u0001\u001a\u00020\u0018J\u0010\u0010¿\u0001\u001a\u00020\u00002\u0007\u0010\u008e\u0001\u001a\u00020\u0018R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\u001a\u0010 \u001a\u00020!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010&\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010\u0013R\u001a\u0010)\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR\u001c\u0010,\u001a\u0004\u0018\u00010-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0011\"\u0004\b4\u0010\u0013R\u001a\u00105\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u0011\"\u0004\b7\u0010\u0013R\u001c\u00108\u001a\u0004\u0018\u000109X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u001a\u0010>\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\u001a\"\u0004\b@\u0010\u001cR\u001a\u0010A\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001a\"\u0004\bC\u0010\u001cR\u001a\u0010D\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001a\u0010J\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u001a\u0010M\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010G\"\u0004\bO\u0010IR\u001a\u0010P\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010G\"\u0004\bR\u0010IR\u001a\u0010S\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010G\"\u0004\bU\u0010IR\u001a\u0010V\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010G\"\u0004\bX\u0010IR\u001a\u0010Y\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010G\"\u0004\b[\u0010IR\u001a\u0010\\\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010G\"\u0004\b^\u0010IR\u001a\u0010_\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u0011\"\u0004\ba\u0010\u0013R\u001a\u0010b\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u001a\"\u0004\bd\u0010\u001cR\u001c\u0010e\u001a\u0004\u0018\u00010fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010h\"\u0004\bi\u0010jR\u001a\u0010k\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u001a\"\u0004\bm\u0010\u001cR\u001a\u0010n\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0011\"\u0004\bp\u0010\u0013R\u001c\u0010q\u001a\u0004\u0018\u00010rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u001a\u0010w\u001a\u00020EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010G\"\u0004\by\u0010IR\u001c\u0010z\u001a\u0004\u0018\u00010{X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR\u001d\u0010\u0080\u0001\u001a\u00020\u0018X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u001a\"\u0005\b\u0082\u0001\u0010\u001cR\u001d\u0010\u0083\u0001\u001a\u00020\u0018X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u001a\"\u0005\b\u0085\u0001\u0010\u001cR\u001d\u0010\u0086\u0001\u001a\u00020\u0018X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0087\u0001\u0010\u001a\"\u0005\b\u0088\u0001\u0010\u001c¨\u0006À\u0001"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$Builder;", "", "activity", "Landroid/app/Activity;", "(Landroid/app/Activity;)V", "getActivity", "()Landroid/app/Activity;", "setActivity", "mAnimTime", "", "getMAnimTime", "()J", "setMAnimTime", "(J)V", "mArrowOffset", "", "getMArrowOffset", "()F", "setMArrowOffset", "(F)V", "mAutoDismissDelayMillis", "getMAutoDismissDelayMillis", "setMAutoDismissDelayMillis", "mBgColor", "", "getMBgColor", "()I", "setMBgColor", "(I)V", "mBorderColor", "getMBorderColor", "setMBorderColor", "mBubbleText", "", "getMBubbleText", "()Ljava/lang/String;", "setMBubbleText", "(Ljava/lang/String;)V", "mBubbleTextMaxWidth", "getMBubbleTextMaxWidth", "setMBubbleTextMaxWidth", "mBubbleTextRes", "getMBubbleTextRes", "setMBubbleTextRes", "mClickListener", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleClickListener;", "getMClickListener", "()Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleClickListener;", "setMClickListener", "(Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleClickListener;)V", "mContentXOffset", "getMContentXOffset", "setMContentXOffset", "mContentYOffset", "getMContentYOffset", "setMContentYOffset", "mDismissListener", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleDismissListener;", "getMDismissListener", "()Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleDismissListener;", "setMDismissListener", "(Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleDismissListener;)V", "mGravity", "getMGravity", "setMGravity", "mHeight", "getMHeight", "setMHeight", "mHideVirtualKey", "", "getMHideVirtualKey", "()Z", "setMHideVirtualKey", "(Z)V", "mNeedAddColor", "getMNeedAddColor", "setMNeedAddColor", "mNeedArrow", "getMNeedArrow", "setMNeedArrow", "mNeedOverShoot", "getMNeedOverShoot", "setMNeedOverShoot", "mNeedPath", "getMNeedPath", "setMNeedPath", "mNeedPressFade", "getMNeedPressFade", "setMNeedPressFade", "mNeedShadow", "getMNeedShadow", "setMNeedShadow", "mOutSideTouchable", "getMOutSideTouchable", "setMOutSideTouchable", "mPadding", "getMPadding", "setMPadding", "mShadowColor", "getMShadowColor", "setMShadowColor", "mShowListener", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleShowListener;", "getMShowListener", "()Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleShowListener;", "setMShowListener", "(Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$OnBubbleShowListener;)V", "mTextColor", "getMTextColor", "setMTextColor", "mTextSize", "getMTextSize", "setMTextSize", "mTypeFace", "Landroid/graphics/Typeface;", "getMTypeFace", "()Landroid/graphics/Typeface;", "setMTypeFace", "(Landroid/graphics/Typeface;)V", "mUseDefaultView", "getMUseDefaultView", "setMUseDefaultView", "mView", "Landroid/view/View;", "getMView", "()Landroid/view/View;", "setMView", "(Landroid/view/View;)V", "mWidth", "getMWidth", "setMWidth", "mXOffset", "getMXOffset", "setMXOffset", "mYOffset", "getMYOffset", "setMYOffset", "build", "Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView;", "setAnimTime", "time", "setArrowOffset", "offset", "setAutoDismissDelayMillis", "setBgColor", "color", "setBorderColor", "setBubbleText", "str", "setBubbleTextMaxWidth", "maxWidth", "setBubbleTextRes", "resId", "setContentXOffset", "xValue", "setContentYOffset", "yValue", "setGravity", "gravity", "setHeight", "height", "setHideVirtualKey", "hide", "setNeedAddColor", "need", "setNeedArrow", "setNeedOverShoot", "setNeedPath", "setNeedPressFade", "setNeedShadow", "setOnClickListener", "listener", "setOnDismissListener", "setOnShowListener", "setOutSideTouchable", "touchable", "setPadding", "padding", "setShadowColor", "setTextColor", "setTextSize", "textSize", "setTypeface", "tf", "setUseDefaultView", "useDefault", "setView", "view", "setWidth", "width", "setXOffset", "setYOffset", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private float A;
        private boolean B;
        private boolean C;
        private int D;
        private boolean E;
        private Activity F;

        /* renamed from: a, reason: collision with root package name */
        private int f3753a;

        /* renamed from: b, reason: collision with root package name */
        private float f3754b;

        /* renamed from: c, reason: collision with root package name */
        private int f3755c;
        private int d;
        private boolean e;
        private boolean f;
        private boolean g;
        private boolean h;
        private int i;
        private int j;
        private long k;
        private long l;
        private boolean m;
        private View n;
        private int o;
        private int p;
        private String q;
        private int r;
        private float s;
        private float t;
        private Typeface u;
        private int v;
        private c w;
        private d x;
        private e y;
        private boolean z;

        public a(Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            l.d(activity2, "activity");
            this.F = ZeusTransformUtils.wrapperContext2Activity(activity2, "com.byted.broadcast.lite");
            this.e = true;
            this.k = 800L;
            this.l = PushUIConfigWrapper.dismissTime;
            this.m = true;
            this.q = "";
            this.s = 197.0f;
            this.t = 13.0f;
            this.z = true;
            this.A = 12.0f;
            this.B = true;
            this.E = true;
        }

        /* renamed from: getActivity, reason: from getter */
        public final Activity getF() {
            return this.F;
        }

        /* renamed from: a, reason: from getter */
        public final int getF3753a() {
            return this.f3753a;
        }

        /* renamed from: b, reason: from getter */
        public final float getF3754b() {
            return this.f3754b;
        }

        public final void a(int i) {
            this.f3755c = i;
        }

        /* renamed from: c, reason: from getter */
        public final int getF3755c() {
            return this.f3755c;
        }

        /* renamed from: d, reason: from getter */
        public final int getD() {
            return this.d;
        }

        public final void a(boolean z) {
            this.e = z;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getE() {
            return this.e;
        }

        /* renamed from: f, reason: from getter */
        public final boolean getF() {
            return this.f;
        }

        /* renamed from: g, reason: from getter */
        public final boolean getG() {
            return this.g;
        }

        /* renamed from: h, reason: from getter */
        public final boolean getH() {
            return this.h;
        }

        /* renamed from: i, reason: from getter */
        public final int getI() {
            return this.i;
        }

        /* renamed from: j, reason: from getter */
        public final int getJ() {
            return this.j;
        }

        /* renamed from: k, reason: from getter */
        public final long getK() {
            return this.k;
        }

        public final void a(long j) {
            this.l = j;
        }

        /* renamed from: l, reason: from getter */
        public final long getL() {
            return this.l;
        }

        public final void b(boolean z) {
            this.m = z;
        }

        /* renamed from: m, reason: from getter */
        public final boolean getM() {
            return this.m;
        }

        /* renamed from: n, reason: from getter */
        public final View getN() {
            return this.n;
        }

        /* renamed from: o, reason: from getter */
        public final int getO() {
            return this.o;
        }

        public final void b(int i) {
            this.p = i;
        }

        /* renamed from: p, reason: from getter */
        public final int getP() {
            return this.p;
        }

        public final void a(String str) {
            l.d(str, "<set-?>");
            this.q = str;
        }

        /* renamed from: q, reason: from getter */
        public final String getQ() {
            return this.q;
        }

        /* renamed from: r, reason: from getter */
        public final int getR() {
            return this.r;
        }

        public final void a(float f) {
            this.s = f;
        }

        /* renamed from: s, reason: from getter */
        public final float getS() {
            return this.s;
        }

        public final void b(float f) {
            this.t = f;
        }

        /* renamed from: t, reason: from getter */
        public final float getT() {
            return this.t;
        }

        /* renamed from: u, reason: from getter */
        public final Typeface getU() {
            return this.u;
        }

        public final void c(int i) {
            this.v = i;
        }

        /* renamed from: v, reason: from getter */
        public final int getV() {
            return this.v;
        }

        /* renamed from: w, reason: from getter */
        public final c getW() {
            return this.w;
        }

        /* renamed from: x, reason: from getter */
        public final d getX() {
            return this.x;
        }

        /* renamed from: y, reason: from getter */
        public final e getY() {
            return this.y;
        }

        /* renamed from: z, reason: from getter */
        public final boolean getZ() {
            return this.z;
        }

        /* renamed from: A, reason: from getter */
        public final float getA() {
            return this.A;
        }

        /* renamed from: B, reason: from getter */
        public final boolean getB() {
            return this.B;
        }

        public final void c(boolean z) {
            this.B = z;
        }

        /* renamed from: C, reason: from getter */
        public final boolean getC() {
            return this.C;
        }

        /* renamed from: D, reason: from getter */
        public final int getD() {
            return this.D;
        }

        /* renamed from: E, reason: from getter */
        public final boolean getE() {
            return this.E;
        }

        public final a d(boolean z) {
            this.B = z;
            return this;
        }

        public final a b(String str) {
            l.d(str, "str");
            this.q = str;
            return this;
        }

        public final a e(boolean z) {
            this.e = z;
            return this;
        }

        public final a d(int i) {
            this.j = i;
            return this;
        }

        public final a b(long j) {
            this.l = j;
            return this;
        }

        public final a f(boolean z) {
            this.m = z;
            return this;
        }

        public final LiveBubbleView F() {
            return new LiveBubbleView(this);
        }
    }

    private final void h() {
        TextView textView = (TextView) ZeusTransformUtils.preCheckCast(new LiveBubbleTextView((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), null, 2, null), TextView.class, "com.byted.broadcast.lite");
        this.I = textView;
        if (this.x != 0) {
            if (textView == null) {
                l.c("mTextView");
            }
            textView.setTextColor(this.x);
        } else {
            if (textView == null) {
                l.c("mTextView");
            }
            textView.setTextColor(ZeusTransformUtils.getResources(this.M, "com.byted.broadcast.lite").getColor(ZeusTransformUtils.mapRes(R.color.ttlive_uikit_const_tInverse2, "color", "ttlive_uikit_const_tInverse2")));
        }
        TextView textView2 = this.I;
        if (textView2 == null) {
            l.c("mTextView");
        }
        textView2.setTextSize(1, 13.0f);
        if (Build.VERSION.SDK_INT >= 17) {
            TextView textView3 = this.I;
            if (textView3 == null) {
                l.c("mTextView");
            }
            textView3.setTextAlignment(5);
        }
        TextView textView4 = this.I;
        if (textView4 == null) {
            l.c("mTextView");
        }
        textView4.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        TextView textView5 = this.I;
        if (textView5 == null) {
            l.c("mTextView");
        }
        textView5.setGravity(17);
        TextView textView6 = this.I;
        if (textView6 == null) {
            l.c("mTextView");
        }
        textView6.setMaxWidth((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), this.v));
        TextView textView7 = this.I;
        if (textView7 == null) {
            l.c("mTextView");
        }
        textView7.setMaxLines(2);
        TextView textView8 = this.I;
        if (textView8 == null) {
            l.c("mTextView");
        }
        a((View) ZeusTransformUtils.preCheckCast(textView8, View.class, "com.byted.broadcast.lite"));
        this.l = true;
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.t, CharSequence.class, "com.byted.broadcast.lite"))) {
            TextView textView9 = this.I;
            if (textView9 == null) {
                l.c("mTextView");
            }
            textView9.setText((CharSequence) ZeusTransformUtils.preCheckCast(this.t, CharSequence.class, "com.byted.broadcast.lite"));
        }
        if (this.u != 0) {
            TextView textView10 = this.I;
            if (textView10 == null) {
                l.c("mTextView");
            }
            textView10.setText(this.u);
        }
        if (this.w != 0.0f) {
            TextView textView11 = this.I;
            if (textView11 == null) {
                l.c("mTextView");
            }
            textView11.setTextSize(1, this.w);
        }
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    private final void a(View view) {
        LiveBubbleLayout liveBubbleLayout = new LiveBubbleLayout((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"));
        this.H = liveBubbleLayout;
        if (liveBubbleLayout == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout.setBackgroundColor(0);
        LiveBubbleLayout liveBubbleLayout2 = this.H;
        if (liveBubbleLayout2 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout2.addView(view);
        LiveBubbleLayout liveBubbleLayout3 = this.H;
        if (liveBubbleLayout3 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout3.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        LiveBubbleLayout liveBubbleLayout4 = this.H;
        if (liveBubbleLayout4 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout4.setLayoutParams((ViewGroup.LayoutParams) ZeusTransformUtils.preCheckCast(marginLayoutParams, ViewGroup.LayoutParams.class, "com.byted.broadcast.lite"));
        LiveBubbleLayout liveBubbleLayout5 = this.H;
        if (liveBubbleLayout5 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout5.setVisibility(8);
        if (this.e != 0) {
            LiveBubbleLayout liveBubbleLayout6 = this.H;
            if (liveBubbleLayout6 == null) {
                l.c("mDmtBubbleLayout");
            }
            liveBubbleLayout6.setMBgColor(this.e);
        }
        LiveBubbleLayout liveBubbleLayout7 = this.H;
        if (liveBubbleLayout7 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout7.setMNeedPath(this.g);
        LiveBubbleLayout liveBubbleLayout8 = this.H;
        if (liveBubbleLayout8 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout8.setMNeedArrow(this.z);
        LiveBubbleLayout liveBubbleLayout9 = this.H;
        if (liveBubbleLayout9 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout9.setMNeedPressFade(this.h);
        LiveBubbleLayout liveBubbleLayout10 = this.H;
        if (liveBubbleLayout10 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout10.setMNeedShadow(this.j);
        LiveBubbleLayout liveBubbleLayout11 = this.H;
        if (liveBubbleLayout11 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout11.setMShadowColor(this.k);
        LiveBubbleLayout liveBubbleLayout12 = this.H;
        if (liveBubbleLayout12 == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout12.setOnClickListener((View.OnClickListener) ZeusTransformUtils.preCheckCast(new h(), View.OnClickListener.class, "com.byted.broadcast.lite"));
        LiveBubbleLayout liveBubbleLayout13 = this.H;
        if (liveBubbleLayout13 == null) {
            l.c("mDmtBubbleLayout");
        }
        setContentView((View) ZeusTransformUtils.preCheckCast(liveBubbleLayout13, View.class, "com.byted.broadcast.lite"));
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            c cVar = LiveBubbleView.this.O;
            if (cVar != null) {
                cVar.a();
            }
            LiveBubbleView.this.dismiss();
        }
    }

    public final void a(View view, int i, float f2, int i2) {
        if (i == 80 || i == 48) {
            this.m = i2;
        }
        this.f3752c = f2;
        a(view, i, false);
    }

    public final void a(View view, int i, boolean z) {
        if (this.M.isFinishing() || view == null || view.getWindowToken() == null) {
            return;
        }
        this.B = view.getMeasuredHeight();
        this.C = view.getMeasuredWidth();
        getContentView().removeCallbacks(this.S);
        this.f3751b = i;
        LiveBubbleLayout liveBubbleLayout = this.H;
        if (liveBubbleLayout == null) {
            l.c("mDmtBubbleLayout");
        }
        this.K = liveBubbleLayout.getPADDING();
        if (!isShowing()) {
            int a2 = a(i);
            int i2 = this.r;
            if (i2 != 0 && this.s != 0) {
                getContentView().measure(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), View.MeasureSpec.makeMeasureSpec(this.s, 1073741824));
            } else {
                getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
            }
            if (z) {
                if (i == 80 || i == 48) {
                    this.f3752c = e() / 2.0f;
                } else {
                    this.f3752c = d() / 2.0f;
                }
            } else if (!this.F) {
                this.d += this.K * 8;
                this.F = true;
            }
            LiveBubbleLayout liveBubbleLayout2 = this.H;
            if (liveBubbleLayout2 == null) {
                l.c("mDmtBubbleLayout");
            }
            liveBubbleLayout2.a(a2, this.f3752c + this.d);
            b(view, i, z);
            this.J = false;
            if (this.p > 0) {
                getContentView().postDelayed(this.S, this.p);
            }
            T++;
            return;
        }
        super.dismiss();
    }

    private final void b(View view, int i, boolean z) {
        int[] iArr = new int[2];
        if (this.R != null && Build.VERSION.SDK_INT >= 24) {
            com.bytedance.android.live.core.widget.bubble.d<Point> dVar = this.R;
            Point point = dVar != null ? (Point) ZeusTransformUtils.preCheckCast(dVar.a(), Point.class, "com.byted.broadcast.lite") : null;
            if (point == null) {
                l.a();
            }
            iArr[0] = point.x;
            iArr[1] = point.y;
        } else {
            view.getLocationOnScreen(iArr);
        }
        if (i == 3) {
            showAtLocation(view, 0, (iArr[0] + this.m) - e(), iArr[1] + this.n + (z ? (view.getMeasuredHeight() - d()) / 2 : 0) + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), 1.3f)));
            return;
        }
        if (i == 5) {
            showAtLocation(view, 0, iArr[0] + this.m + view.getWidth(), iArr[1] + this.n + (z ? (view.getMeasuredHeight() - d()) / 2 : 0) + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), 1.3f)));
            return;
        }
        if (i == 48) {
            showAtLocation(view, 0, iArr[0] + this.m + (z ? (view.getMeasuredWidth() - e()) / 2 : 0) + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), 1.4f)), (iArr[1] - d()) + this.n + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), 1.3f)));
        } else {
            if (i != 80) {
                return;
            }
            showAsDropDown(view, this.m + (z ? (view.getMeasuredWidth() - e()) / 2 : 0) + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), 1.4f)), this.n + ((int) UIUtils.dip2Px((Context) ZeusTransformUtils.preCheckCast(this.M, Context.class, "com.byted.broadcast.lite"), 1.3f)));
            a(true, i);
        }
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View parent, int gravity, int x, int y) {
        l.d(parent, "parent");
        try {
            super.showAtLocation(parent, gravity, x, y);
            a(true, gravity);
        } catch (Exception unused) {
        }
    }

    public final void a() {
        LiveBubbleLayout liveBubbleLayout = this.H;
        if (liveBubbleLayout == null) {
            l.c("mDmtBubbleLayout");
        }
        if (liveBubbleLayout != null) {
            liveBubbleLayout.setVisibility(8);
        }
    }

    private final void i() {
        if (this.l) {
            if (Build.VERSION.SDK_INT < 19) {
                View contentView = getContentView();
                l.b(contentView, "contentView");
                contentView.setSystemUiVisibility(8);
            } else if (Build.VERSION.SDK_INT >= 19) {
                View contentView2 = getContentView();
                l.b(contentView2, "contentView");
                contentView2.setSystemUiVisibility(TTCJPayResult.TT_CJ_PAY_INDEPENDENT_BIND_CARD_RESULT_CANCELED);
            }
        }
    }

    public final void b() {
        int i = this.r;
        if (i != 0 && this.s != 0) {
            getContentView().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.s, 1073741824));
            return;
        }
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void c() {
        AnimatorSet animatorSet = this.L;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.L;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.L = (AnimatorSet) ZeusTransformUtils.preCheckCast((Object) null, AnimatorSet.class, "com.byted.broadcast.lite");
        if (!this.M.isFinishing() && isShowing()) {
            try {
                super.dismiss();
            } catch (Exception unused) {
            }
        }
    }

    public final int d() {
        b();
        View contentView = getContentView();
        l.b(contentView, "contentView");
        return contentView.getMeasuredHeight();
    }

    public final int e() {
        b();
        View contentView = getContentView();
        l.b(contentView, "contentView");
        return contentView.getMeasuredWidth();
    }

    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            LiveBubbleView liveBubbleView = LiveBubbleView.this;
            liveBubbleView.a(false, liveBubbleView.f3751b);
        }
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (this.J) {
            return;
        }
        a(false, this.f3751b);
        getContentView().removeCallbacks(this.S);
        this.m = 0;
        this.n = 0;
    }

    public final void f() {
        if (this.J) {
            return;
        }
        T--;
        LiveBubbleLayout liveBubbleLayout = this.H;
        if (liveBubbleLayout == null) {
            l.c("mDmtBubbleLayout");
        }
        liveBubbleLayout.setVisibility(8);
        c();
        getContentView().removeCallbacks(this.S);
        this.m = 0;
        this.n = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(boolean z, int i) {
        LiveBubbleLayout liveBubbleLayout = this.H;
        if (liveBubbleLayout == null) {
            l.c("mDmtBubbleLayout");
        }
        if (!z) {
            T--;
            this.J = true;
        }
        this.L = new AnimatorSet();
        if (liveBubbleLayout != null) {
            liveBubbleLayout.post((Runnable) ZeusTransformUtils.preCheckCast(new f(liveBubbleLayout, z), Runnable.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ LiveBubbleLayout f3757b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f3758c;

        f(LiveBubbleLayout liveBubbleLayout, boolean z) {
            this.f3757b = liveBubbleLayout;
            this.f3758c = z;
        }

        /* JADX WARN: Removed duplicated region for block: B:106:0x037e  */
        /* JADX WARN: Removed duplicated region for block: B:13:0x00ab  */
        /* JADX WARN: Removed duplicated region for block: B:150:0x01d8  */
        /* JADX WARN: Removed duplicated region for block: B:151:0x01b9  */
        /* JADX WARN: Removed duplicated region for block: B:152:0x019a  */
        /* JADX WARN: Removed duplicated region for block: B:153:0x017d  */
        /* JADX WARN: Removed duplicated region for block: B:154:0x015e  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0142  */
        /* JADX WARN: Removed duplicated region for block: B:156:0x0123  */
        /* JADX WARN: Removed duplicated region for block: B:157:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:158:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:159:0x00d3  */
        /* JADX WARN: Removed duplicated region for block: B:160:0x00b6  */
        /* JADX WARN: Removed duplicated region for block: B:161:0x00ad  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00d9  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0104  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0120  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x013f  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x015b  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x017a  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0197  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x01b6  */
        /* JADX WARN: Removed duplicated region for block: B:46:0x01d5  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x01e8  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0519  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x0531  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0553  */
        /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() {
            /*
                Method dump skipped, instructions count: 1400
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.widget.bubble.LiveBubbleView.f.run():void");
        }
    }

    /* compiled from: LiveBubbleView.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/live/core/widget/bubble/LiveBubbleView$Companion;", "", "()V", "currentShowBubbleNumbers", "", "getCurrentShowBubbleNumbers", "liveui_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.core.widget.a.c$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
