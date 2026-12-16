package com.bytedance.android.annie.card.web.view;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.card.web.base.IRoundRectHandler;
import com.bytedance.android.annie.card.web.base.IScrollChangeHandler;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;

/* compiled from: RoundRectWebView.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#H\u0016J\u0012\u0010$\u001a\u0004\u0018\u00010\u000f2\u0006\u0010%\u001a\u00020&H\u0002J\u0010\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020)H\u0014J(\u0010*\u001a\u00020 2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,H\u0014J\u0010\u00100\u001a\u00020\b2\u0006\u0010\"\u001a\u00020#H\u0016J\u000e\u00101\u001a\u00020 2\u0006\u00102\u001a\u00020\bJ\u0018\u00103\u001a\u00020 2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\nH\u0016J\u0010\u00104\u001a\u00020 2\u0006\u00105\u001a\u00020\u0019H\u0016J\u0010\u00106\u001a\u00020 2\u0006\u00107\u001a\u00020\nH\u0016J(\u00106\u001a\u00020 2\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006<"}, d2 = {"Lcom/bytedance/android/annie/card/web/view/RoundRectWebView;", "Lcom/bytedance/android/annie/card/web/view/SSWebView;", "Lcom/bytedance/android/annie/card/web/base/IRoundRectHandler;", "Lcom/bytedance/android/annie/card/web/base/IScrollChangeHandler;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "enableTouchEventSpeedCheck", "", "mBottomLeftRadius", "", "mBottomRightRadius", "mClampedY", "mEnableTouchEventCheck", "mInterceptParent", "Landroid/view/ViewParent;", "mNeedCleanRadius", "mPaint", "Landroid/graphics/Paint;", "mPath", "Landroid/graphics/Path;", "mRadius", "mRect", "Landroid/graphics/RectF;", "mScrollChangeListener", "Lcom/bytedance/android/annie/card/web/base/IScrollChangeHandler$OnScrollChangeListener;", "mTopLeftRadius", "mTopRightRadius", "velocityThreshold", "velocityTracker", "Landroid/view/VelocityTracker;", "configRect", "", "dispatchTouchEvent", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "findViewParentIfNeeds", "view", "Landroid/view/View;", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onScrollChanged", "l", "", "t", "oldl", "oldt", "onTouchEvent", "setEnableTouchEventCheck", "enableTouchEventCheck", "setEnableTouchEventSpeedCheck", "setOnScrollChangeListener", "listener", "setRadius", "radius", "topLeft", "topRight", "bottomRight", "bottomLeft", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoundRectWebView extends SSWebView implements IRoundRectHandler, IScrollChangeHandler {

    /* renamed from: a, reason: collision with root package name */
    private final Path f1424a;

    /* renamed from: b, reason: collision with root package name */
    private final RectF f1425b;

    /* renamed from: c, reason: collision with root package name */
    private final Paint f1426c;
    private float d;
    private float e;
    private float f;
    private float g;
    private float h;
    private boolean i;
    private IScrollChangeHandler.a j;
    private boolean k;
    private boolean l;
    private ViewParent m;
    private boolean n;
    private float o;
    private VelocityTracker p;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public RoundRectWebView(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.d(r4, r0)
            r3.<init>(r4)
            android.graphics.Path r4 = new android.graphics.Path
            r4.<init>()
            r3.f1424a = r4
            android.graphics.RectF r4 = new android.graphics.RectF
            r4.<init>()
            r3.f1425b = r4
            android.graphics.Paint r4 = new android.graphics.Paint
            r0 = 1
            r4.<init>(r0)
            r3.f1426c = r4
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.FILL
            r4.setStyle(r0)
            r0 = 0
            r4.setColor(r0)
            android.graphics.PorterDuffXfermode r0 = new android.graphics.PorterDuffXfermode
            android.graphics.PorterDuff$Mode r2 = android.graphics.PorterDuff.Mode.CLEAR
            r0.<init>(r2)
            java.lang.Class<android.graphics.Xfermode> r2 = android.graphics.Xfermode.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r1)
            android.graphics.Xfermode r0 = (android.graphics.Xfermode) r0
            r4.setXfermode(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.view.RoundRectWebView.<init>(android.content.Context):void");
    }

    @Override // com.bytedance.android.annie.card.web.base.IRoundRectHandler
    public void setRadius(float radius) {
        this.d = radius;
        this.i = true;
        invalidate();
    }

    @Override // com.bytedance.android.annie.card.web.base.IRoundRectHandler
    public void a(float f, float f2, float f3, float f4) {
        this.d = 0.0f;
        this.e = f;
        this.f = f2;
        this.g = f4;
        this.h = f3;
        this.i = true;
        invalidate();
    }

    @Override // com.bytedance.android.annie.card.web.base.IRoundRectHandler
    public void a(boolean z, float f) {
        this.n = z;
        this.o = f;
    }

    public final void setEnableTouchEventCheck(boolean enableTouchEventCheck) {
        this.k = enableTouchEventCheck;
        if (enableTouchEventCheck) {
            this.l = true;
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        l.d(event, NotificationCompat.CATEGORY_EVENT);
        if (this.k && event.getAction() == 0 && !this.l) {
            ViewParent a2 = a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"));
            this.m = a2;
            if (a2 != null) {
                a2.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.onTouchEvent(event);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
    
        if (r0 != 3) goto L36;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.d(r5, r0)
            boolean r0 = r4.n
            if (r0 == 0) goto L8d
            int r0 = r5.getAction()
            java.lang.String r1 = "com.byted.broadcast.lite"
            r2 = 1
            if (r0 == 0) goto L74
            if (r0 == r2) goto L69
            r3 = 2
            if (r0 == r3) goto L1c
            r1 = 3
            if (r0 == r1) goto L69
            goto L8d
        L1c:
            android.view.VelocityTracker r0 = r4.p
            if (r0 == 0) goto L23
            r0.addMovement(r5)
        L23:
            android.view.VelocityTracker r0 = r4.p
            if (r0 == 0) goto L2c
            r3 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r3)
        L2c:
            android.view.VelocityTracker r0 = r4.p
            if (r0 == 0) goto L35
            float r0 = r0.getYVelocity()
            goto L36
        L35:
            r0 = 0
        L36:
            float r0 = java.lang.Math.abs(r0)
            float r3 = r4.o
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L55
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r0 = r4.a(r0)
            r4.m = r0
            if (r0 == 0) goto L8d
            r1 = 0
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L8d
        L55:
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r0 = r4.a(r0)
            r4.m = r0
            if (r0 == 0) goto L8d
            r0.requestDisallowInterceptTouchEvent(r2)
            goto L8d
        L69:
            android.view.VelocityTracker r0 = r4.p
            if (r0 == 0) goto L8d
            r0.clear()
            r0.recycle()
            goto L8d
        L74:
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r4.p = r0
            java.lang.Class<android.view.View> r0 = android.view.View.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r0, r1)
            android.view.View r0 = (android.view.View) r0
            android.view.ViewParent r0 = r4.a(r0)
            r4.m = r0
            if (r0 == 0) goto L8d
            r0.requestDisallowInterceptTouchEvent(r2)
        L8d:
            boolean r5 = super.dispatchTouchEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.view.RoundRectWebView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int l, int t, int oldl, int oldt) {
        if (this.k) {
            if (t == 0) {
                this.l = true;
                ViewParent a2 = a((View) ZeusTransformUtils.preCheckCast(this, View.class, "com.byted.broadcast.lite"));
                if (a2 != null) {
                    a2.requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.l = false;
            }
        }
        IScrollChangeHandler.a aVar = this.j;
        if (aVar != null) {
            aVar.a((WebView) ZeusTransformUtils.preCheckCast(this, WebView.class, "com.byted.broadcast.lite"), l, t, oldl, oldt);
        }
        super.onScrollChanged(l, t, oldl, oldt);
    }

    @Override // com.bytedance.android.annie.card.web.base.IScrollChangeHandler
    public void setOnScrollChangeListener(IScrollChangeHandler.a aVar) {
        IScrollChangeHandler.a aVar2 = (IScrollChangeHandler.a) ZeusTransformUtils.wrapperContextForParams(aVar, IScrollChangeHandler.a.class, "com.byted.broadcast.lite");
        l.d(aVar2, "listener");
        this.j = aVar2;
    }

    private final ViewParent a(View view) {
        ViewParent viewParent = this.m;
        if (viewParent != null) {
            return viewParent;
        }
        ViewParent parent = view.getParent();
        if (parent == null) {
            return null;
        }
        if (ZeusTransformUtils.instanceOf(parent, CoordinatorLayout.class) || ZeusTransformUtils.instanceOf(parent, ViewPager.class) || ZeusTransformUtils.instanceOf(parent, AbsListView.class) || ZeusTransformUtils.instanceOf(parent, ScrollView.class)) {
            return parent;
        }
        Function1<ViewParent, Boolean> e = AnnieEnv.f1249c.c().e();
        return ((e == null || !((Boolean) ZeusTransformUtils.preCheckCast(e.invoke(parent), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) && ZeusTransformUtils.instanceOf(parent, View.class)) ? a((View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite")) : parent;
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        l.d(canvas, "canvas");
        super.onDraw(canvas);
        if (this.d != 0.0f) {
            a();
            Path path = this.f1424a;
            RectF rectF = this.f1425b;
            float f = this.d;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.drawPath(this.f1424a, this.f1426c);
            return;
        }
        float f2 = this.e;
        if (f2 != 0.0f || f2 != 0.0f || this.g != 0.0f || this.h != 0.0f) {
            a();
            float f3 = this.e;
            float f4 = this.f;
            float f5 = this.h;
            float f6 = this.g;
            this.f1424a.addRoundRect(this.f1425b, new float[]{f3, f3, f4, f4, f5, f5, f6, f6}, Path.Direction.CW);
            canvas.drawPath(this.f1424a, this.f1426c);
            return;
        }
        if (this.i) {
            a();
            this.f1424a.addRoundRect(this.f1425b, 0.0f, 0.0f, Path.Direction.CW);
            canvas.drawPath(this.f1424a, this.f1426c);
        }
    }

    private final void a() {
        this.f1425b.set(getScrollX(), getScrollY(), getScrollX() + getWidth(), getScrollY() + getHeight());
        this.f1424a.reset();
        this.f1424a.setFillType(Path.FillType.INVERSE_WINDING);
    }
}
