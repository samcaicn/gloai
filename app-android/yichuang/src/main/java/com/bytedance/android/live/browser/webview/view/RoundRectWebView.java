package com.bytedance.android.live.browser.webview.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.browser.IRoundRectWebView;
import com.bytedance.android.live.browser.mointor.LiveWebViewMonitorInnerHelper;
import com.bytedance.android.live.browser.webview.SSWebView;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoundRectWebView extends SSWebView implements IRoundRectWebView {
    private boolean clampedY;
    private boolean enableTouchEventCheck;
    private boolean enableTouchEventSpeedCheck;
    private ViewParent interceptParent;
    private boolean needCleanRadius;
    private Paint paint;
    private Path path;
    private float radius;
    private float radiusBottomLeft;
    private float radiusBottomRight;
    private float radiusTopLeft;
    private float radiusTopRight;
    private RectF rect;
    private a scrollChangeListener;
    private float velocityThreshold;
    private VelocityTracker velocityTracker;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface a {
        void onScrollChange(WebView webView, int i, int i2, int i3, int i4);
    }

    public RoundRectWebView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.needCleanRadius = false;
        this.enableTouchEventCheck = false;
        this.clampedY = true;
        this.enableTouchEventSpeedCheck = false;
        this.interceptParent = null;
        this.velocityThreshold = 0.0f;
    }

    public RoundRectWebView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.needCleanRadius = false;
        this.enableTouchEventCheck = false;
        this.clampedY = true;
        this.enableTouchEventSpeedCheck = false;
        this.interceptParent = null;
        this.velocityThreshold = 0.0f;
    }

    public RoundRectWebView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.needCleanRadius = false;
        this.enableTouchEventCheck = false;
        this.clampedY = true;
        this.enableTouchEventSpeedCheck = false;
        this.interceptParent = null;
        this.velocityThreshold = 0.0f;
    }

    @Override // com.bytedance.android.live.browser.webview.SSWebView
    public void init() {
        super.init();
        this.path = new Path();
        this.rect = new RectF();
        Paint paint = new Paint(1);
        this.paint = paint;
        paint.setStyle(Paint.Style.FILL);
        this.paint.setColor(0);
        this.paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        LiveWebViewMonitorInnerHelper.f2460b.a().a(this);
    }

    @Override // com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public void loadUrl(String str) {
        LiveWebViewMonitorInnerHelper.f2460b.a().a(this, str);
        super.loadUrl(str);
    }

    @Override // com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        LiveWebViewMonitorInnerHelper.f2460b.a().a(this, str);
        super.loadUrl(str, map2);
    }

    @Override // com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public void goBack() {
        LiveWebViewMonitorInnerHelper.f2460b.a().d(this);
        super.goBack();
    }

    @Override // com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public void reload() {
        LiveWebViewMonitorInnerHelper.f2460b.a().c(this);
        super.reload();
    }

    @Override // android.webkit.WebView
    public void destroy() {
        LiveWebViewMonitorInnerHelper.f2460b.a().e(this);
        super.destroy();
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        LiveWebViewMonitorInnerHelper.f2460b.a().f(this);
    }

    public void setRadius(float f) {
        this.radius = f;
        this.needCleanRadius = true;
        invalidate();
    }

    public void setRadius(float f, float f2, float f3, float f4) {
        this.radius = 0.0f;
        this.radiusTopLeft = f;
        this.radiusTopRight = f2;
        this.radiusBottomRight = f3;
        this.radiusBottomLeft = f4;
        this.needCleanRadius = true;
        invalidate();
    }

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.radius != 0.0f) {
            this.rect.set(getScrollX(), getScrollY(), getScrollX() + getWidth(), getScrollY() + getHeight());
            this.path.reset();
            this.path.setFillType(Path.FillType.INVERSE_WINDING);
            Path path = this.path;
            RectF rectF = this.rect;
            float f = this.radius;
            path.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.drawPath(this.path, this.paint);
            return;
        }
        if (this.radiusTopLeft != 0.0f || this.radiusTopRight != 0.0f || this.radiusBottomRight != 0.0f || this.radiusBottomLeft != 0.0f) {
            this.rect.set(getScrollX(), getScrollY(), getScrollX() + getWidth(), getScrollY() + getHeight());
            this.path.reset();
            this.path.setFillType(Path.FillType.INVERSE_WINDING);
            float f2 = this.radiusTopLeft;
            float f3 = this.radiusTopRight;
            float f4 = this.radiusBottomRight;
            float f5 = this.radiusBottomLeft;
            this.path.addRoundRect(this.rect, new float[]{f2, f2, f3, f3, f4, f4, f5, f5}, Path.Direction.CW);
            canvas.drawPath(this.path, this.paint);
            return;
        }
        if (this.needCleanRadius) {
            this.rect.set(getScrollX(), getScrollY(), getScrollX() + getWidth(), getScrollY() + getHeight());
            this.path.reset();
            this.path.setFillType(Path.FillType.INVERSE_WINDING);
            this.path.addRoundRect(this.rect, 0.0f, 0.0f, Path.Direction.CW);
            canvas.drawPath(this.path, this.paint);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0011, code lost:
    
        if (r0 != 3) goto L26;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r4) {
        /*
            r3 = this;
            boolean r0 = r3.enableTouchEventSpeedCheck
            if (r0 == 0) goto L67
            int r0 = r4.getAction()
            r1 = 1
            if (r0 == 0) goto L56
            if (r0 == r1) goto L49
            r2 = 2
            if (r0 == r2) goto L14
            r1 = 3
            if (r0 == r1) goto L49
            goto L67
        L14:
            android.view.VelocityTracker r0 = r3.velocityTracker
            r0.addMovement(r4)
            android.view.VelocityTracker r0 = r3.velocityTracker
            r2 = 1000(0x3e8, float:1.401E-42)
            r0.computeCurrentVelocity(r2)
            android.view.VelocityTracker r0 = r3.velocityTracker
            float r0 = r0.getYVelocity()
            float r0 = java.lang.Math.abs(r0)
            float r2 = r3.velocityThreshold
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L3d
            android.view.ViewParent r0 = r3.findViewParentIfNeeds(r3)
            r3.interceptParent = r0
            if (r0 == 0) goto L67
            r1 = 0
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L67
        L3d:
            android.view.ViewParent r0 = r3.findViewParentIfNeeds(r3)
            r3.interceptParent = r0
            if (r0 == 0) goto L67
            r0.requestDisallowInterceptTouchEvent(r1)
            goto L67
        L49:
            android.view.VelocityTracker r0 = r3.velocityTracker
            if (r0 == 0) goto L67
            r0.clear()
            android.view.VelocityTracker r0 = r3.velocityTracker
            r0.recycle()
            goto L67
        L56:
            android.view.VelocityTracker r0 = android.view.VelocityTracker.obtain()
            r3.velocityTracker = r0
            android.view.ViewParent r0 = r3.findViewParentIfNeeds(r3)
            r3.interceptParent = r0
            if (r0 == 0) goto L67
            r0.requestDisallowInterceptTouchEvent(r1)
        L67:
            boolean r4 = super.dispatchTouchEvent(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.webview.view.RoundRectWebView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.webkit.WebView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.enableTouchEventCheck && motionEvent.getAction() == 0 && !this.clampedY) {
            ViewParent findViewParentIfNeeds = findViewParentIfNeeds(this);
            this.interceptParent = findViewParentIfNeeds;
            if (findViewParentIfNeeds != null) {
                findViewParentIfNeeds.requestDisallowInterceptTouchEvent(true);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        if (this.enableTouchEventCheck) {
            if (i2 == 0) {
                this.clampedY = true;
                ViewParent findViewParentIfNeeds = findViewParentIfNeeds(this);
                if (findViewParentIfNeeds != null) {
                    findViewParentIfNeeds.requestDisallowInterceptTouchEvent(false);
                }
            } else {
                this.clampedY = false;
            }
        }
        a aVar = this.scrollChangeListener;
        if (aVar != null) {
            aVar.onScrollChange(this, i, i2, i3, i4);
        }
        super.onScrollChanged(i, i2, i3, i4);
    }

    public void setOnScrollChangeListener(a aVar) {
        this.scrollChangeListener = (a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite");
    }

    private ViewParent findViewParentIfNeeds(View view) {
        ViewParent viewParent = this.interceptParent;
        if (viewParent != null) {
            return viewParent;
        }
        ViewParent parent = view.getParent();
        if (parent == null) {
            return null;
        }
        return (ZeusTransformUtils.instanceOf(parent, CoordinatorLayout.class) || ZeusTransformUtils.instanceOf(parent, ViewPager.class) || ZeusTransformUtils.instanceOf(parent, AbsListView.class) || ZeusTransformUtils.instanceOf(parent, ScrollView.class) || ZeusTransformUtils.instanceOf(parent, LiveVerticalViewPager.class) || !ZeusTransformUtils.instanceOf(parent, View.class)) ? parent : findViewParentIfNeeds((View) ZeusTransformUtils.preCheckCast(parent, View.class, "com.byted.broadcast.lite"));
    }

    public void setEnableTouchEventCheck(boolean z) {
        this.enableTouchEventCheck = z;
        if (z) {
            this.clampedY = true;
        }
    }

    public void setEnableTouchEventSpeedCheck(boolean z, float f) {
        this.enableTouchEventSpeedCheck = z;
        this.velocityThreshold = f;
    }
}
