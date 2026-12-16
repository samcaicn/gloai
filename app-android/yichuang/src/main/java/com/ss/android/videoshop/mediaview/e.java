package com.ss.android.videoshop.mediaview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.util.Pair;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ss.android.videoshop.log.VideoLogger;
import com.ss.android.videoshop.widget.VideoViewAnimator;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: SurfaceContainerLayout.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class e extends ViewGroup implements IVideoViewContainer, b {
    protected SurfaceHolder a;
    private h b;
    private f c;

    /* renamed from: d, reason: collision with root package name */
    private ImageView f424d;

    /* renamed from: e, reason: collision with root package name */
    private View f425e;

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void applyOptTextureAlpha() {
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void applyPreTextureAlpha() {
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public b getGestureTargetView() {
        return this;
    }

    @Override // com.ss.android.videoshop.mediaview.b
    public View getGestureView() {
        return this;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public ViewGroup getVideoContainer() {
        return this;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public e(android.content.Context r3) {
        /*
            r2 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            android.content.Context r3 = (android.content.Context) r3
            r2.<init>(r3)
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.mediaview.e.<init>(android.content.Context):void");
    }

    private void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        setClipChildren(false);
        setBackgroundColor(-16777216);
        this.b = new h(this, this);
        f fVar = new f(context2);
        this.c = fVar;
        this.a = fVar.getHolder();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.c, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        View view = new View(context2);
        this.f425e = view;
        view.setBackgroundColor(-16777216);
        layoutParams2.gravity = 17;
        addView(this.f425e, layoutParams2);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
        this.f424d = new ImageView(context2);
        layoutParams3.gravity = 17;
        addView(this.f424d, layoutParams3);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        VideoLogger.v("SurfaceContainerLayout", "widthMeasureSpec:" + View.MeasureSpec.toString(i));
        VideoLogger.v("SurfaceContainerLayout", "heightMeasureSpec:" + View.MeasureSpec.toString(i2));
        Pair<Integer, Integer> a = this.b.a(i, i2, getSuggestedMinimumWidth() + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumHeight() + getPaddingTop() + getPaddingBottom());
        setMeasuredDimension(((Integer) ZeusTransformUtils.preCheckCast(a.first, Integer.class, "com.byted.broadcast.lite")).intValue(), ((Integer) ZeusTransformUtils.preCheckCast(a.second, Integer.class, "com.byted.broadcast.lite")).intValue());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            getChildAt(i5).layout(0, 0, getMeasuredWidth(), getMeasuredHeight());
        }
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void setTextureLayout(int i) {
        this.b.b(i);
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void setTextureLayout(int i, VideoViewAnimator videoViewAnimator) {
        this.b.a(i, videoViewAnimator);
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public int getTextureLayout() {
        return this.b.t();
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void setVideoSize(int i, int i2) {
        this.b.a(i, i2);
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void setCropStrategy(com.ss.android.videoshop.widget.a aVar) {
        this.b.a(aVar);
    }

    public float getCenterCropScaleFactor() {
        return this.b.k();
    }

    public float getCenterInsideScaleFactor() {
        return this.b.j();
    }

    public void setResizeListener(a aVar) {
        this.b.a((a) ZeusTransformUtils.wrapperContextForParams(aVar, a.class, "com.byted.broadcast.lite"));
    }

    public RectF getViewRect() {
        return this.b.F();
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public boolean isZoomingEnabled() {
        return this.b.u();
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void setZoomingEnabled(boolean z) {
        this.b.f(z);
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void setOptimizeBlackSide(boolean z) {
        this.b.g(z);
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void setOptimizeNormalFillScreen(boolean z) {
        this.b.h(z);
    }

    public void setScalable(boolean z) {
        this.b.e(z);
    }

    public void setTranslatable(boolean z) {
        this.b.i(z);
    }

    @Override // com.ss.android.videoshop.mediaview.b
    public void translate(float f2, float f3) {
        this.b.c(f2, f3);
    }

    public void setMaxScaleFactor(float f2) {
        this.b.b(f2);
    }

    public void setMinScaleFactor(float f2) {
        this.b.c(f2);
    }

    @Override // com.ss.android.videoshop.mediaview.b
    public void scale(float f2, float f3, boolean z) {
        this.b.a(f2, f3, z);
    }

    public void setRotatable(boolean z) {
        this.b.j(z);
    }

    @Override // com.ss.android.videoshop.mediaview.b
    public void rotate(float f2, float f3, float f4) {
        this.b.a(f2, f3, f4);
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public View getBlackCoverView() {
        return this.f425e;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public IVideoView getVideoView() {
        return this.c;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public int getVideoViewMarginTop() {
        if (this.c == null) {
            return -1;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (ZeusTransformUtils.instanceOf(layoutParams, ViewGroup.MarginLayoutParams.class)) {
            return ((ViewGroup.MarginLayoutParams) ZeusTransformUtils.preCheckCast(layoutParams, ViewGroup.MarginLayoutParams.class, "com.byted.broadcast.lite")).topMargin;
        }
        return -1;
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public int getVideoWidth() {
        return this.b.G();
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public int getVideoHeight() {
        return this.b.H();
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void dismissCaptureFrame() {
        if (this.f424d.getVisibility() != 8) {
            this.f424d.setVisibility(8);
            this.f424d.setImageBitmap(null);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.IVideoViewContainer
    public void displayCaptureFrame(Bitmap bitmap) {
        if (bitmap != null) {
            this.f424d.setImageBitmap(bitmap);
            this.f424d.setVisibility(0);
        }
    }
}
