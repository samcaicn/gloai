package com.android.internal.graphics.drawable;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.HardwareRenderer;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.Drawable;
import android.os.SystemProperties;
import android.util.ArraySet;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.ViewRootImpl;
import android.view.ViewTreeObserver;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import java.util.Arrays;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public final class BackgroundBlurDrawable extends Drawable {
    private static boolean DEBUG;
    private static final String TAG = BackgroundBlurDrawable.class.getSimpleName();
    private final Aggregator mAggregator;
    private float mAlpha;
    private IBackgroundBlurDrawableExt mBackgroundBlurDrawableExtImpl;
    private IBackgroundBlurDrawableWrapper mBackgroundBlurDrawableWrapper;
    private float[] mBlurColor;
    private int mBlurRadius;
    private float mCornerRadiusBL;
    private float mCornerRadiusBR;
    private float mCornerRadiusTL;
    private float mCornerRadiusTR;
    private final Paint mPaint;
    public final RenderNode.PositionUpdateListener mPositionUpdateListener;
    private final Rect mRect;
    private final Path mRectPath;
    private final RenderNode mRenderNode;
    private final float[] mTmpRadii;
    private boolean mVisible;

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if (android.os.SystemProperties.getBoolean("persist.sys.assert.panic", false) != false) goto L6;
     */
    static {
        /*
            java.lang.Class<com.android.internal.graphics.drawable.BackgroundBlurDrawable> r0 = com.android.internal.graphics.drawable.BackgroundBlurDrawable.class
            java.lang.String r0 = r0.getSimpleName()
            com.android.internal.graphics.drawable.BackgroundBlurDrawable.TAG = r0
            java.lang.String r0 = com.android.internal.graphics.drawable.BackgroundBlurDrawable.TAG
            r1 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r1)
            if (r0 != 0) goto L1a
            java.lang.String r0 = "persist.sys.assert.panic"
            r1 = 0
            boolean r0 = android.os.SystemProperties.getBoolean(r0, r1)
            if (r0 == 0) goto L1b
        L1a:
            r1 = 1
        L1b:
            com.android.internal.graphics.drawable.BackgroundBlurDrawable.DEBUG = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.graphics.drawable.BackgroundBlurDrawable.<clinit>():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.internal.graphics.drawable.BackgroundBlurDrawable$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public class AnonymousClass1 implements RenderNode.PositionUpdateListener {
        AnonymousClass1() {
        }

        public void positionChanged(long frameNumber, final int left, final int top, final int right, final int bottom) {
            BackgroundBlurDrawable.this.mAggregator.onRenderNodePositionChanged(frameNumber, new Runnable() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$1$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BackgroundBlurDrawable.AnonymousClass1.this.lambda$positionChanged$0(left, top, right, bottom);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$positionChanged$0(int left, int top, int right, int bottom) {
            BackgroundBlurDrawable.this.mRect.set(left, top, right, bottom);
        }

        public void positionLost(long frameNumber) {
            BackgroundBlurDrawable.this.mAggregator.onRenderNodePositionChanged(frameNumber, new Runnable() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BackgroundBlurDrawable.AnonymousClass1.this.lambda$positionLost$1();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$positionLost$1() {
            BackgroundBlurDrawable.this.mRect.setEmpty();
        }
    }

    private BackgroundBlurDrawable(Aggregator aggregator) {
        this.mPaint = new Paint();
        this.mRectPath = new Path();
        this.mTmpRadii = new float[8];
        this.mVisible = true;
        this.mAlpha = 1.0f;
        this.mBlurColor = new float[4];
        this.mRect = new Rect();
        this.mPositionUpdateListener = new AnonymousClass1();
        this.mBackgroundBlurDrawableExtImpl = (IBackgroundBlurDrawableExt) ExtLoader.type(IBackgroundBlurDrawableExt.class).base(this).create();
        this.mBackgroundBlurDrawableWrapper = new BackgroundBlurDrawableWrapper();
        DEBUG = DEBUG ? true : SystemProperties.getBoolean("persist.sys.assert.panic", false);
        this.mAggregator = aggregator;
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        this.mPaint.setColor(0);
        this.mPaint.setAntiAlias(true);
        this.mRenderNode = new RenderNode("BackgroundBlurDrawable");
        this.mRenderNode.addPositionUpdateListener(this.mPositionUpdateListener);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.mRectPath.isEmpty() || !isVisible() || getAlpha() == 0) {
            return;
        }
        canvas.drawPath(this.mRectPath, this.mPaint);
        canvas.drawRenderNode(this.mRenderNode);
    }

    public void setColor(int color) {
        this.mPaint.setColor(color);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean visible, boolean restart) {
        boolean changed = super.setVisible(visible, restart);
        if (changed) {
            this.mVisible = visible;
            this.mAggregator.onBlurDrawableUpdated(this);
        }
        return changed;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int alpha) {
        if (this.mAlpha != alpha / 255.0f) {
            this.mAlpha = alpha / 255.0f;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void setBlurRadius(int blurRadius) {
        if (this.mBlurRadius != blurRadius) {
            this.mBlurRadius = blurRadius;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    public void setCornerRadius(float cornerRadius) {
        setCornerRadius(cornerRadius, cornerRadius, cornerRadius, cornerRadius);
    }

    public void setCornerRadius(float cornerRadiusTL, float cornerRadiusTR, float cornerRadiusBL, float cornerRadiusBR) {
        if (this.mCornerRadiusTL != cornerRadiusTL || this.mCornerRadiusTR != cornerRadiusTR || this.mCornerRadiusBL != cornerRadiusBL || this.mCornerRadiusBR != cornerRadiusBR) {
            this.mCornerRadiusTL = cornerRadiusTL;
            this.mCornerRadiusTR = cornerRadiusTR;
            this.mCornerRadiusBL = cornerRadiusBL;
            this.mCornerRadiusBR = cornerRadiusBR;
            updatePath();
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setBounds(int left, int top, int right, int bottom) {
        super.setBounds(left, top, right, bottom);
        this.mRenderNode.setPosition(left, top, right, bottom);
        updatePath();
    }

    public void setBlurColor(float r, float g, float b, float a) {
        boolean changed = (this.mBlurColor[0] == r && this.mBlurColor[1] == g && this.mBlurColor[2] == b && this.mBlurColor[3] == a) ? false : true;
        if (changed) {
            this.mBlurColor[0] = r;
            this.mBlurColor[1] = g;
            this.mBlurColor[2] = b;
            this.mBlurColor[3] = a;
            invalidateSelf();
            this.mAggregator.onBlurDrawableUpdated(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePath() {
        float[] fArr = this.mTmpRadii;
        float[] fArr2 = this.mTmpRadii;
        float f = this.mCornerRadiusTL;
        fArr2[1] = f;
        fArr[0] = f;
        float[] fArr3 = this.mTmpRadii;
        float[] fArr4 = this.mTmpRadii;
        float f2 = this.mCornerRadiusTR;
        fArr4[3] = f2;
        fArr3[2] = f2;
        float[] fArr5 = this.mTmpRadii;
        float[] fArr6 = this.mTmpRadii;
        float f3 = this.mCornerRadiusBL;
        fArr6[5] = f3;
        fArr5[4] = f3;
        float[] fArr7 = this.mTmpRadii;
        float[] fArr8 = this.mTmpRadii;
        float f4 = this.mCornerRadiusBR;
        fArr8[7] = f4;
        fArr7[6] = f4;
        this.mRectPath.reset();
        if (getAlpha() == 0 || !isVisible()) {
            return;
        }
        Rect bounds = getBounds();
        this.mBackgroundBlurDrawableExtImpl.buildRectPathWithSmoothWeight(this.mRectPath, bounds, this.mTmpRadii, Path.Direction.CW);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        throw new IllegalArgumentException("not implemented");
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public String toString() {
        return "BackgroundBlurDrawable{blurRadius=" + this.mBlurRadius + ", corners={" + this.mCornerRadiusTL + "," + this.mCornerRadiusTR + "," + this.mCornerRadiusBL + "," + this.mCornerRadiusBR + "}, color={" + this.mBlurColor[0] + "," + this.mBlurColor[1] + "," + this.mBlurColor[2] + "," + this.mBlurColor[3] + "}, blurParams={" + Arrays.toString(this.mBackgroundBlurDrawableExtImpl.blurParamToFloatArray()) + "}, alpha=" + this.mAlpha + ", visible=" + this.mVisible + "}";
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static final class Aggregator {
        private boolean mHasUiUpdates;
        private ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
        private final ViewRootImpl mViewRoot;
        private final Object mRtLock = new Object();
        private final ArraySet<BackgroundBlurDrawable> mDrawables = new ArraySet<>();
        private final LongSparseArray<ArraySet<Runnable>> mFrameRtUpdates = new LongSparseArray<>();
        private long mLastFrameNumber = 0;
        private BlurRegion[] mLastFrameBlurRegions = null;
        private BlurRegion[] mTmpBlurRegionsForFrame = new BlurRegion[0];

        public Aggregator(ViewRootImpl viewRoot) {
            this.mViewRoot = viewRoot;
        }

        public BackgroundBlurDrawable createBackgroundBlurDrawable(Context context) {
            BackgroundBlurDrawable drawable = new BackgroundBlurDrawable(this);
            drawable.setBlurRadius(context.getResources().getDimensionPixelSize(R.dimen.highlight_alpha_material_colored));
            drawable.getWrapper().getExtImpl().setPackageName(context.getPackageName());
            return drawable;
        }

        void onBlurDrawableUpdated(BackgroundBlurDrawable drawable) {
            boolean shouldBeDrawn = drawable.mAlpha != 0.0f && drawable.mBlurRadius > 0 && drawable.mVisible;
            boolean isDrawn = this.mDrawables.contains(drawable);
            if (shouldBeDrawn) {
                this.mHasUiUpdates = true;
                if (!isDrawn) {
                    this.mDrawables.add(drawable);
                    if (BackgroundBlurDrawable.DEBUG) {
                        Log.d(BackgroundBlurDrawable.TAG, "Add " + drawable);
                    }
                } else if (BackgroundBlurDrawable.DEBUG) {
                    Log.d(BackgroundBlurDrawable.TAG, "Update " + drawable);
                }
            } else if (!shouldBeDrawn && isDrawn) {
                this.mHasUiUpdates = true;
                this.mDrawables.remove(drawable);
                if (BackgroundBlurDrawable.DEBUG) {
                    Log.d(BackgroundBlurDrawable.TAG, "Remove " + drawable);
                }
            }
            if (this.mOnPreDrawListener == null && this.mViewRoot.getView() != null && hasRegions()) {
                registerPreDrawListener();
            }
        }

        private void registerPreDrawListener() {
            this.mOnPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$Aggregator$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    boolean lambda$registerPreDrawListener$1;
                    lambda$registerPreDrawListener$1 = BackgroundBlurDrawable.Aggregator.this.lambda$registerPreDrawListener$1();
                    return lambda$registerPreDrawListener$1;
                }
            };
            this.mViewRoot.getView().getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean lambda$registerPreDrawListener$1() {
            final boolean hasUiUpdates = hasUpdates();
            if (hasUiUpdates || hasRegions()) {
                final BlurRegion[] blurRegionsForNextFrame = getBlurRegionsCopyForRT();
                this.mViewRoot.registerRtFrameCallback(new HardwareRenderer.FrameDrawingCallback() { // from class: com.android.internal.graphics.drawable.BackgroundBlurDrawable$Aggregator$$ExternalSyntheticLambda1
                    public final void onFrameDraw(long j) {
                        BackgroundBlurDrawable.Aggregator.this.lambda$registerPreDrawListener$0(blurRegionsForNextFrame, hasUiUpdates, j);
                    }
                });
            }
            if (!hasRegions() && this.mViewRoot.getView() != null) {
                this.mViewRoot.getView().getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
                this.mOnPreDrawListener = null;
                return true;
            }
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$registerPreDrawListener$0(BlurRegion[] blurRegionsForNextFrame, boolean hasUiUpdates, long frame) {
            synchronized (this.mRtLock) {
                this.mLastFrameNumber = frame;
                this.mLastFrameBlurRegions = blurRegionsForNextFrame;
                handleDispatchBlurTransactionLocked(frame, blurRegionsForNextFrame, hasUiUpdates);
            }
        }

        void onRenderNodePositionChanged(long frameNumber, Runnable update) {
            synchronized (this.mRtLock) {
                ArraySet<Runnable> frameRtUpdates = this.mFrameRtUpdates.get(frameNumber);
                if (frameRtUpdates == null) {
                    frameRtUpdates = new ArraySet<>();
                    this.mFrameRtUpdates.put(frameNumber, frameRtUpdates);
                }
                frameRtUpdates.add(update);
                if (this.mLastFrameNumber == frameNumber) {
                    handleDispatchBlurTransactionLocked(frameNumber, this.mLastFrameBlurRegions, true);
                }
            }
        }

        public boolean hasUpdates() {
            return this.mHasUiUpdates;
        }

        public boolean hasRegions() {
            return this.mDrawables.size() > 0;
        }

        public BlurRegion[] getBlurRegionsCopyForRT() {
            if (this.mHasUiUpdates) {
                this.mTmpBlurRegionsForFrame = new BlurRegion[this.mDrawables.size()];
                for (int i = 0; i < this.mDrawables.size(); i++) {
                    this.mTmpBlurRegionsForFrame[i] = new BlurRegion(this.mDrawables.valueAt(i));
                }
                this.mHasUiUpdates = false;
            }
            if (this.mDrawables != null && this.mDrawables.size() > 0) {
                BackgroundBlurDrawable singleDrawable = this.mDrawables.valueAt(0);
                this.mTmpBlurRegionsForFrame = singleDrawable.getWrapper().getExtImpl().sortBlurRegionsIfNeeded(this.mTmpBlurRegionsForFrame);
            }
            return this.mTmpBlurRegionsForFrame;
        }

        public float[][] getBlurRegionsForFrameLocked(long frameNumber, BlurRegion[] blurRegionsForFrame, boolean forceUpdate) {
            if (!forceUpdate && (this.mFrameRtUpdates.size() == 0 || this.mFrameRtUpdates.keyAt(0) > frameNumber)) {
                this.mFrameRtUpdates.clear();
                return null;
            }
            while (this.mFrameRtUpdates.size() != 0 && this.mFrameRtUpdates.keyAt(0) <= frameNumber) {
                ArraySet<Runnable> frameUpdates = this.mFrameRtUpdates.valueAt(0);
                this.mFrameRtUpdates.removeAt(0);
                for (int i = 0; i < frameUpdates.size(); i++) {
                    frameUpdates.valueAt(i).run();
                }
            }
            if (BackgroundBlurDrawable.DEBUG) {
                Log.d(BackgroundBlurDrawable.TAG, "Dispatching " + blurRegionsForFrame.length + " blur regions:");
            }
            float[][] blurRegionsArray = new float[blurRegionsForFrame.length];
            for (int i2 = 0; i2 < blurRegionsArray.length; i2++) {
                blurRegionsArray[i2] = blurRegionsForFrame[i2].toFloatArray();
            }
            return blurRegionsArray;
        }

        private void handleDispatchBlurTransactionLocked(long frameNumber, BlurRegion[] blurRegions, boolean forceUpdate) {
            float[][] blurRegionsArray = getBlurRegionsForFrameLocked(frameNumber, blurRegions, forceUpdate);
            if (blurRegionsArray != null) {
                this.mViewRoot.dispatchBlurRegions(blurRegionsArray, frameNumber);
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static final class BlurRegion {
        public final float alpha;
        public final float blurColorA;
        public final float blurColorB;
        public final float blurColorG;
        public final float blurColorR;
        public final float[] blurParams;
        public final int blurRadius;
        public final float cornerRadiusBL;
        public final float cornerRadiusBR;
        public final float cornerRadiusTL;
        public final float cornerRadiusTR;
        public final Rect rect;

        BlurRegion(BackgroundBlurDrawable drawable) {
            this.alpha = drawable.mAlpha;
            this.blurRadius = drawable.mBlurRadius;
            this.cornerRadiusTL = drawable.mCornerRadiusTL;
            this.cornerRadiusTR = drawable.mCornerRadiusTR;
            this.cornerRadiusBL = drawable.mCornerRadiusBL;
            this.cornerRadiusBR = drawable.mCornerRadiusBR;
            this.rect = drawable.mRect;
            this.blurColorR = drawable.mBlurColor[0];
            this.blurColorG = drawable.mBlurColor[1];
            this.blurColorB = drawable.mBlurColor[2];
            this.blurColorA = drawable.mBlurColor[3];
            this.blurParams = drawable.getWrapper().getExtImpl().blurParamToFloatArray();
        }

        float[] toFloatArray() {
            float[] floatArray = new float[this.blurParams.length + 14];
            floatArray[0] = this.blurRadius;
            floatArray[1] = this.alpha;
            floatArray[2] = this.rect.left;
            floatArray[3] = this.rect.top;
            floatArray[4] = this.rect.right;
            floatArray[5] = this.rect.bottom;
            floatArray[6] = this.cornerRadiusTL;
            floatArray[7] = this.cornerRadiusTR;
            floatArray[8] = this.cornerRadiusBL;
            floatArray[9] = this.cornerRadiusBR;
            floatArray[10] = this.blurColorR;
            floatArray[11] = this.blurColorG;
            floatArray[12] = this.blurColorB;
            floatArray[13] = this.blurColorA;
            System.arraycopy(this.blurParams, 0, floatArray, 14, this.blurParams.length);
            return floatArray;
        }

        public String toString() {
            return "BlurRegion{blurRadius=" + this.blurRadius + ", corners={" + this.cornerRadiusTL + "," + this.cornerRadiusTR + "," + this.cornerRadiusBL + "," + this.cornerRadiusBR + "}, alpha=" + this.alpha + ", rect=" + this.rect + ", blurColor[" + this.blurColorR + " " + this.blurColorG + " " + this.blurColorB + " " + this.blurColorA + "], blurParams=" + Arrays.toString(this.blurParams) + "}";
        }
    }

    public IBackgroundBlurDrawableWrapper getWrapper() {
        return this.mBackgroundBlurDrawableWrapper;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    private class BackgroundBlurDrawableWrapper implements IBackgroundBlurDrawableWrapper {
        private BackgroundBlurDrawableWrapper() {
        }

        @Override // com.android.internal.graphics.drawable.IBackgroundBlurDrawableWrapper
        public IBackgroundBlurDrawableExt getExtImpl() {
            return BackgroundBlurDrawable.this.mBackgroundBlurDrawableExtImpl;
        }

        @Override // com.android.internal.graphics.drawable.IBackgroundBlurDrawableWrapper
        public Aggregator getAggregator() {
            return BackgroundBlurDrawable.this.mAggregator;
        }

        @Override // com.android.internal.graphics.drawable.IBackgroundBlurDrawableWrapper
        public void updatePathWhenWeightChange() {
            BackgroundBlurDrawable.this.updatePath();
        }
    }
}
