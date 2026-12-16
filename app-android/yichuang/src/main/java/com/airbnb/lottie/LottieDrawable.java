package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import com.airbnb.lottie.asyncdraw.LAsyncDrawComponent;
import com.airbnb.lottie.manager.FontAssetManager;
import com.airbnb.lottie.manager.ImageAssetManager;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.opt.DrawFpsTracer;
import com.airbnb.lottie.opt.DrawFpsTracerHelper;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.parser.LayerParser;
import com.airbnb.lottie.utils.LottieValueAnimator;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.LottieValueCallback;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieDrawable extends Drawable implements Animatable, Drawable.Callback {
    public static final int INFINITE = -1;
    public static final int RESTART = 1;
    public static final int REVERSE = 2;
    private static final String TAG = "LottieDrawable";
    private int alpha;
    private final LottieValueAnimator animator;
    private Animator.AnimatorListener animatorListener;
    private LAsyncDrawComponent asyncDrawComponent;
    private boolean asyncDrawEnabled;
    public Object asyncLock;
    private int bitmapSize;
    private final Set<ColorFilterData> colorFilterData;
    private LottieComposition composition;
    private CompositionLayer compositionLayer;
    private boolean disableRecycleBitmaps;
    public DrawFpsTracer drawFpsTracer;
    private boolean enableMergePaths;
    FontAssetDelegate fontAssetDelegate;
    private FontAssetManager fontAssetManager;
    private float frameWhenAnimationStart;
    private ImageAssetDelegate imageAssetDelegate;
    private ImageAssetManager imageAssetManager;
    private String imageAssetsFolder;
    private boolean isDirty;
    private boolean isExtraScaleEnabled;
    private boolean isJustAfterAnimationStart;
    public int layoutHeight;
    public int layoutWidth;
    private final ArrayList<LazyCompositionTask> lazyCompositionTasks;
    private WeakReference<LottieAnimationView> mHost;
    private Bitmap mLastBitmap;
    private final Matrix matrix = new Matrix();
    private boolean performanceTrackingEnabled;
    private final ValueAnimator.AnimatorUpdateListener progressUpdateListener;
    private boolean safeMode;
    private float scale;
    TextDelegate textDelegate;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface LazyCompositionTask {
        void run(LottieComposition lottieComposition);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public @interface RepeatMode {
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public LottieDrawable() {
        LottieValueAnimator lottieValueAnimator = new LottieValueAnimator();
        this.animator = lottieValueAnimator;
        this.scale = 1.0f;
        this.colorFilterData = new HashSet();
        this.lazyCompositionTasks = new ArrayList<>();
        this.isDirty = false;
        this.safeMode = false;
        this.isExtraScaleEnabled = true;
        this.alpha = 255;
        this.disableRecycleBitmaps = false;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: com.airbnb.lottie.LottieDrawable.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                DrawFpsTracerHelper.onAnimatorDoFrame(LottieDrawable.this);
                if (LottieDrawable.this.compositionLayer != null) {
                    OptConfig.traceUpdateAnimation(LottieDrawable.this);
                    if (!OptConfig.AB.optSwitch || !LottieDrawable.this.canAsyncBitmapDraw()) {
                        if (!LottieDrawable.this.asyncDrawEnabled) {
                            LottieDrawable.this.compositionLayer.setProgress(LottieDrawable.this.animator.getAnimatedValueAbsolute());
                            return;
                        }
                        synchronized (LottieDrawable.this.asyncLock) {
                            LottieDrawable.this.compositionLayer.setProgress(LottieDrawable.this.animator.getAnimatedValueAbsolute());
                        }
                        return;
                    }
                    LottieDrawable.this.asyncDrawComponent.drawBitmapAhead(LottieDrawable.this.animator);
                }
            }
        };
        this.progressUpdateListener = animatorUpdateListener;
        this.bitmapSize = 0;
        this.isJustAfterAnimationStart = false;
        this.asyncLock = new Object();
        this.asyncDrawEnabled = false;
        this.mLastBitmap = null;
        this.layoutWidth = 0;
        this.layoutHeight = 0;
        lottieValueAnimator.addUpdateListener(animatorUpdateListener);
        OptConfig.traceLottieDrawableCreate(this);
    }

    public boolean hasMasks() {
        CompositionLayer compositionLayer = this.compositionLayer;
        return compositionLayer != null && compositionLayer.hasMasks();
    }

    public boolean hasMatte() {
        CompositionLayer compositionLayer = this.compositionLayer;
        return compositionLayer != null && compositionLayer.hasMatte();
    }

    public boolean enableMergePathsForKitKatAndAbove() {
        return this.enableMergePaths;
    }

    public void enableMergePathsForKitKatAndAbove(boolean z) {
        if (this.enableMergePaths == z) {
            return;
        }
        if (Build.VERSION.SDK_INT < 19) {
            Log.w(TAG, "Merge paths are not supported pre-Kit Kat.");
            return;
        }
        this.enableMergePaths = z;
        if (this.composition != null) {
            buildCompositionLayer();
        }
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.enableMergePaths;
    }

    public void setImagesAssetsFolder(String str) {
        this.imageAssetsFolder = str;
    }

    public String getImageAssetsFolder() {
        return this.imageAssetsFolder;
    }

    public void recycleBitmaps() {
        if (this.asyncDrawEnabled) {
            LAsyncDrawComponent lAsyncDrawComponent = this.asyncDrawComponent;
            if (lAsyncDrawComponent != null) {
                lAsyncDrawComponent.cancelAnimation();
                this.asyncDrawComponent.recycle();
            }
            this.mLastBitmap = null;
            ImageAssetManager imageAssetManager = this.imageAssetManager;
            if (imageAssetManager != null) {
                imageAssetManager.recycleBitmapsAsync();
                return;
            }
            return;
        }
        ImageAssetManager imageAssetManager2 = this.imageAssetManager;
        if (imageAssetManager2 != null) {
            imageAssetManager2.recycleBitmaps();
        }
    }

    public boolean setComposition(LottieComposition lottieComposition) {
        OptConfig.traceDrawableSetComposition(this);
        if (this.composition == lottieComposition) {
            return false;
        }
        if (OptConfig.AB.optSwitch) {
            this.isDirty = false;
        }
        clearComposition();
        this.composition = lottieComposition;
        configErrorReportResId();
        buildCompositionLayer();
        setCompositionCompositionLayerAfter();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCompositionCompositionLayerAfter() {
        this.animator.setComposition(this.composition);
        setProgress(this.animator.getAnimatedFraction());
        setScale(this.scale);
        updateBounds();
        Iterator it = new ArrayList(this.lazyCompositionTasks).iterator();
        while (it.hasNext()) {
            LazyCompositionTask lazyCompositionTask = (LazyCompositionTask) ZeusTransformUtils.preCheckCast(it.next(), LazyCompositionTask.class, "com.byted.broadcast.lite");
            if (lazyCompositionTask != null) {
                lazyCompositionTask.run(this.composition);
            }
            it.remove();
        }
        this.lazyCompositionTasks.clear();
        this.composition.setPerformanceTrackingEnabled(this.performanceTrackingEnabled);
    }

    public void setPerformanceTrackingEnabled(boolean z) {
        this.performanceTrackingEnabled = z;
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            lottieComposition.setPerformanceTrackingEnabled(z);
        }
    }

    public PerformanceTracker getPerformanceTracker() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            return lottieComposition.getPerformanceTracker();
        }
        return null;
    }

    public void disableExtraScaleModeInFitXY() {
        this.isExtraScaleEnabled = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void buildCompositionLayer() {
        this.compositionLayer = new CompositionLayer(this, LayerParser.parse(this.composition), this.composition.getLayers(), this.composition);
        if (OptConfig.AB.optSwitch) {
            checkLottieSize();
        }
    }

    public void disableRecycleBitmaps() {
        this.disableRecycleBitmaps = true;
    }

    public void clearComposition() {
        clearCompositionWithoutInvalidateSelf();
        invalidateSelf();
    }

    public void setSafeMode(boolean z) {
        this.safeMode = z;
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        Drawable.Callback callback = getCallback();
        if (!OptConfig.AB.optSwitch && !this.asyncDrawEnabled) {
            if (callback != null) {
                callback.invalidateDrawable(this);
                if (OptConfig.DEBUG) {
                    DrawFpsTracerHelper.onDrawableInvalidate(this);
                    return;
                }
                return;
            }
            return;
        }
        if (this.isDirty) {
            return;
        }
        this.isDirty = true;
        if (callback != null) {
            try {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    callback.invalidateDrawable(this);
                    if (OptConfig.DEBUG) {
                        DrawFpsTracerHelper.onDrawableInvalidate(this);
                    }
                } else if (ZeusTransformUtils.instanceOf(callback, View.class)) {
                    ((View) ZeusTransformUtils.preCheckCast(callback, View.class, "com.byted.broadcast.lite")).postInvalidate();
                    if (OptConfig.DEBUG) {
                        DrawFpsTracerHelper.onDrawableInvalidate(this);
                    }
                }
            } catch (Throwable th) {
                Log.e(L.TAG, "invalidateSelf error!", th);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.alpha = i;
        if (OptConfig.AB.optSwitch) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.alpha;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        Log.w(L.TAG, "Use addColorFilter instead.");
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.isDirty = false;
        if (OptConfig.AB.optSwitch) {
            drawNewVersion(canvas);
        } else {
            drawOldVersion(canvas);
        }
        DrawFpsTracerHelper.onDrawableDraw(this);
    }

    public void drawOldVersion(Canvas canvas) {
        float f;
        L.beginSection("Drawable#draw");
        if (this.compositionLayer == null) {
            return;
        }
        float f2 = this.scale;
        float maxScale = getMaxScale(canvas);
        if (f2 > maxScale) {
            f = this.scale / maxScale;
        } else {
            maxScale = f2;
            f = 1.0f;
        }
        if (f > 1.0f) {
            canvas.save();
            float width = this.composition.getBounds().width() / 2.0f;
            float height = this.composition.getBounds().height() / 2.0f;
            float f3 = width * maxScale;
            float f4 = height * maxScale;
            canvas.translate((getScale() * width) - f3, (getScale() * height) - f4);
            canvas.scale(f, f, f3, f4);
        }
        this.matrix.reset();
        this.matrix.preScale(maxScale, maxScale);
        this.compositionLayer.draw(canvas, this.matrix, this.alpha);
        L.endSection("Drawable#draw");
        if (f > 1.0f) {
            canvas.restore();
        }
    }

    public void drawNewVersion(Canvas canvas) {
        L.beginSection("Drawable#draw");
        if (this.compositionLayer == null) {
            return;
        }
        L.beginSection("Drawable#draw");
        if (this.safeMode || OptConfig.AB.optSafeMode) {
            try {
                drawInternal(canvas);
            } catch (Throwable th) {
                Log.e(L.TAG, "Lottie crashed in draw!", th);
            }
        } else {
            drawInternal(canvas);
        }
        L.endSection("Drawable#draw");
    }

    public void drawInternal(Canvas canvas) {
        if (this.asyncDrawEnabled) {
            synchronized (this.asyncLock) {
                if (!boundsMatchesCompositionAspectRatio()) {
                    drawWithNewAspectRatio(canvas);
                } else {
                    drawWithOriginalAspectRatio(canvas);
                }
            }
            return;
        }
        if (!boundsMatchesCompositionAspectRatio()) {
            drawWithNewAspectRatio(canvas);
        } else {
            drawWithOriginalAspectRatio(canvas);
        }
    }

    private boolean boundsMatchesCompositionAspectRatio() {
        LottieComposition lottieComposition = this.composition;
        return lottieComposition == null || getBounds().isEmpty() || lottieComposition.getBounds().isEmpty() || aspectRatio(getBounds()) == aspectRatio(lottieComposition.getBounds());
    }

    private float aspectRatio(Rect rect) {
        return rect.width() / rect.height();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (OptConfig.AB.optSwitch) {
            Drawable.Callback callback = getCallback();
            if (!ZeusTransformUtils.instanceOf(callback, View.class) || ((View) ZeusTransformUtils.preCheckCast(callback, View.class, "com.byted.broadcast.lite")).isInEditMode()) {
                return;
            }
            playAnimation();
            return;
        }
        playAnimation();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        endAnimation();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return isAnimating();
    }

    public void playAnimation() {
        OptConfig.tracePlayAnimation(this);
        if (this.compositionLayer == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.2
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition) {
                    LottieDrawable.this.playAnimation();
                }
            });
        } else {
            this.animator.playAnimation();
        }
    }

    public void endAnimation() {
        OptConfig.traceEndAnimation(this);
        this.lazyCompositionTasks.clear();
        this.animator.endAnimation();
    }

    public void resumeAnimation() {
        OptConfig.traceResumeAnimation(this);
        if (this.compositionLayer == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.3
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition) {
                    LottieDrawable.this.resumeAnimation();
                }
            });
        } else {
            this.animator.resumeAnimation();
        }
    }

    public void setMinFrame(final int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.4
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition) {
                    LottieDrawable.this.setMinFrame(i);
                }
            });
        } else {
            this.animator.setMinFrame(i);
        }
    }

    public float getMinFrame() {
        return this.animator.getMinFrame();
    }

    public void setMinProgress(final float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.5
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition2) {
                    LottieDrawable.this.setMinProgress(f);
                }
            });
        } else {
            setMinFrame((int) MiscUtils.lerp(lottieComposition.getStartFrame(), this.composition.getEndFrame(), f));
        }
    }

    public void setMaxFrame(final int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.6
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition) {
                    LottieDrawable.this.setMaxFrame(i);
                }
            });
        } else {
            this.animator.setMaxFrame(i);
        }
    }

    public float getMaxFrame() {
        return this.animator.getMaxFrame();
    }

    public void setMaxProgress(final float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.7
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition2) {
                    LottieDrawable.this.setMaxProgress(f);
                }
            });
        } else {
            setMaxFrame((int) MiscUtils.lerp(lottieComposition.getStartFrame(), this.composition.getEndFrame(), f));
        }
    }

    public void setMinAndMaxFrame(final int i, final int i2) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.8
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition) {
                    LottieDrawable.this.setMinAndMaxFrame(i, i2);
                }
            });
        } else {
            this.animator.setMinAndMaxFrames(i, i2);
        }
    }

    public void setMinAndMaxProgress(final float f, final float f2) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.9
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition2) {
                    LottieDrawable.this.setMinAndMaxProgress(f, f2);
                }
            });
        } else {
            setMinAndMaxFrame((int) MiscUtils.lerp(lottieComposition.getStartFrame(), this.composition.getEndFrame(), f), (int) MiscUtils.lerp(this.composition.getStartFrame(), this.composition.getEndFrame(), f2));
        }
    }

    public void reverseAnimationSpeed() {
        this.animator.reverseAnimationSpeed();
    }

    public void setSpeed(float f) {
        this.animator.setSpeed(f);
    }

    public float getSpeed() {
        return this.animator.getSpeed();
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.animator.addUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.wrapperContextForParams(animatorUpdateListener, ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
    }

    public void removeAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.animator.removeUpdateListener((ValueAnimator.AnimatorUpdateListener) ZeusTransformUtils.wrapperContextForParams(animatorUpdateListener, ValueAnimator.AnimatorUpdateListener.class, "com.byted.broadcast.lite"));
    }

    public void removeAllUpdateListeners() {
        this.animator.removeAllUpdateListeners();
        this.animator.addUpdateListener(this.progressUpdateListener);
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.animator.addListener((Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.animator.removeListener((Animator.AnimatorListener) ZeusTransformUtils.wrapperContextForParams(animatorListener, Animator.AnimatorListener.class, "com.byted.broadcast.lite"));
    }

    public void removeAllAnimatorListeners() {
        this.animator.removeAllListeners();
        Animator.AnimatorListener animatorListener = this.animatorListener;
        if (animatorListener != null) {
            this.animator.addListener(animatorListener);
        }
    }

    public void setFrame(final int i) {
        if (this.composition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.10
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition) {
                    LottieDrawable.this.setFrame(i);
                }
            });
        } else {
            this.animator.setFrame(i);
        }
    }

    public int getFrame() {
        return (int) this.animator.getFrame();
    }

    public void setProgress(final float f) {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.11
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition2) {
                    LottieDrawable.this.setProgress(f);
                }
            });
        } else {
            setFrame((int) MiscUtils.lerp(lottieComposition.getStartFrame(), this.composition.getEndFrame(), f));
        }
    }

    @Deprecated
    public void loop(boolean z) {
        this.animator.setRepeatCount(z ? -1 : 0);
    }

    public void setRepeatMode(int i) {
        this.animator.setRepeatMode(i);
    }

    public int getRepeatMode() {
        return this.animator.getRepeatMode();
    }

    public void setRepeatCount(int i) {
        this.animator.setRepeatCount(i);
    }

    public int getRepeatCount() {
        return this.animator.getRepeatCount();
    }

    public boolean isLooping() {
        return this.animator.getRepeatCount() == -1;
    }

    public boolean isAnimating() {
        LottieValueAnimator lottieValueAnimator = this.animator;
        if (lottieValueAnimator == null) {
            return false;
        }
        return lottieValueAnimator.isRunning();
    }

    public void setScale(float f) {
        this.scale = f;
        updateBounds();
    }

    public void setImageAssetDelegate(ImageAssetDelegate imageAssetDelegate) {
        ImageAssetDelegate imageAssetDelegate2 = (ImageAssetDelegate) ZeusTransformUtils.wrapperContextForParams(imageAssetDelegate, ImageAssetDelegate.class, "com.byted.broadcast.lite");
        this.imageAssetDelegate = imageAssetDelegate2;
        ImageAssetManager imageAssetManager = this.imageAssetManager;
        if (imageAssetManager != null) {
            imageAssetManager.setDelegate(imageAssetDelegate2);
        }
    }

    public void setFontAssetDelegate(FontAssetDelegate fontAssetDelegate) {
        this.fontAssetDelegate = fontAssetDelegate;
        FontAssetManager fontAssetManager = this.fontAssetManager;
        if (fontAssetManager != null) {
            fontAssetManager.setDelegate(fontAssetDelegate);
        }
    }

    public void setTextDelegate(TextDelegate textDelegate) {
        this.textDelegate = textDelegate;
    }

    public TextDelegate getTextDelegate() {
        return this.textDelegate;
    }

    public boolean useTextGlyphs() {
        return this.textDelegate == null && this.composition.getCharacters().size() > 0;
    }

    public float getScale() {
        return this.scale;
    }

    public LottieComposition getComposition() {
        return this.composition;
    }

    private void updateBounds() {
        if (OptConfig.AB.optSwitch || this.composition == null) {
            return;
        }
        float scale = getScale();
        setBounds(0, 0, (int) (this.composition.getBounds().width() * scale), (int) (this.composition.getBounds().height() * scale));
    }

    public void cancelAnimation() {
        OptConfig.traceCancelAnimation(this);
        if (this.asyncDrawEnabled) {
            LAsyncDrawComponent lAsyncDrawComponent = this.asyncDrawComponent;
            if (lAsyncDrawComponent != null) {
                lAsyncDrawComponent.cancelAnimation();
                this.asyncDrawComponent.recycle();
            }
            this.mLastBitmap = null;
        }
        this.lazyCompositionTasks.clear();
        this.animator.cancel();
    }

    public void pauseAnimation() {
        OptConfig.tracePauseAnimation(this);
        this.lazyCompositionTasks.clear();
        this.animator.pauseAnimation();
    }

    public float getProgress() {
        return this.animator.getAnimatedValueAbsolute();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.composition == null) {
            return -1;
        }
        return (int) (r0.getBounds().width() * getScale());
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.composition == null) {
            return -1;
        }
        return (int) (r0.getBounds().height() * getScale());
    }

    public List<KeyPath> resolveKeyPath(KeyPath keyPath) {
        if (this.compositionLayer == null) {
            Log.w(L.TAG, "Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.compositionLayer.resolveKeyPath(keyPath, 0, arrayList, new KeyPath(new String[0]));
        return arrayList;
    }

    public <T> void addValueCallback(final KeyPath keyPath, final T t, final LottieValueCallback<T> lottieValueCallback) {
        if (this.compositionLayer == null) {
            this.lazyCompositionTasks.add(new LazyCompositionTask() { // from class: com.airbnb.lottie.LottieDrawable.12
                @Override // com.airbnb.lottie.LottieDrawable.LazyCompositionTask
                public void run(LottieComposition lottieComposition) {
                    LottieDrawable.this.addValueCallback(keyPath, (KeyPath) t, (LottieValueCallback<KeyPath>) lottieValueCallback);
                }
            });
            return;
        }
        boolean z = true;
        if (keyPath.getResolvedElement() != null) {
            keyPath.getResolvedElement().addValueCallback(t, lottieValueCallback);
        } else {
            List<KeyPath> resolveKeyPath = resolveKeyPath(keyPath);
            for (int i = 0; i < resolveKeyPath.size(); i++) {
                ((KeyPath) ZeusTransformUtils.preCheckCast(resolveKeyPath.get(i), KeyPath.class, "com.byted.broadcast.lite")).getResolvedElement().addValueCallback(t, lottieValueCallback);
            }
            z = true ^ resolveKeyPath.isEmpty();
        }
        if (z) {
            invalidateSelf();
            if (t == LottieProperty.TIME_REMAP) {
                setProgress(getProgress());
            }
        }
    }

    public <T> void addValueCallback(KeyPath keyPath, T t, SimpleLottieValueCallback<T> simpleLottieValueCallback) {
        addValueCallback(keyPath, (KeyPath) t, (LottieValueCallback<KeyPath>) new LottieValueCallback<T>(this, (SimpleLottieValueCallback) ZeusTransformUtils.wrapperContextForParams(simpleLottieValueCallback, SimpleLottieValueCallback.class, "com.byted.broadcast.lite")) { // from class: com.airbnb.lottie.LottieDrawable.13
            final /* synthetic */ LottieDrawable this$0;
            final /* synthetic */ SimpleLottieValueCallback val$callback;

            {
                SimpleLottieValueCallback simpleLottieValueCallback2 = (SimpleLottieValueCallback) ZeusTransformUtils.wrapperContextForParams(r4, SimpleLottieValueCallback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$callback = simpleLottieValueCallback2;
            }

            @Override // com.airbnb.lottie.value.LottieValueCallback
            public T getValue(LottieFrameInfo<T> lottieFrameInfo) {
                return (T) this.val$callback.getValue(lottieFrameInfo);
            }
        });
    }

    public Bitmap updateBitmap(String str, Bitmap bitmap) {
        ImageAssetManager imageAssetManager = getImageAssetManager();
        if (imageAssetManager == null) {
            Log.w(L.TAG, "Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap updateBitmap = imageAssetManager.updateBitmap(str, bitmap);
        invalidateSelf();
        return updateBitmap;
    }

    public Bitmap getImageAsset(String str) {
        ImageAssetManager imageAssetManager = getImageAssetManager();
        if (imageAssetManager == null) {
            return null;
        }
        if (OptConfig.AB.optSwitch) {
            try {
                return imageAssetManager.bitmapForId(str);
            } catch (IllegalStateException e) {
                Drawable.Callback callback = getCallback();
                String animationName = (callback == null || !ZeusTransformUtils.instanceOf(callback, LottieAnimationView.class)) ? null : ((LottieAnimationView) ZeusTransformUtils.preCheckCast(callback, LottieAnimationView.class, "com.byted.broadcast.lite")).getAnimationName();
                if (this.safeMode || OptConfig.AB.optSafeMode || (OptConfig.AB.optSwitch && !OptConfig.DEBUG)) {
                    Log.w(L.TAG, "getImageAsset bitmapForId exception, animName:" + animationName, e);
                    return null;
                }
                throw new IllegalStateException("animName:" + animationName + " message:" + e.getMessage());
            }
        }
        return imageAssetManager.bitmapForId(str);
    }

    private ImageAssetManager getImageAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        ImageAssetManager imageAssetManager = this.imageAssetManager;
        if (imageAssetManager != null && !imageAssetManager.hasSameContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")) && !this.disableRecycleBitmaps) {
            if (this.asyncDrawEnabled) {
                this.imageAssetManager.recycleBitmapsAsync();
            } else {
                this.imageAssetManager.recycleBitmaps();
            }
            this.imageAssetManager = null;
        }
        if (this.imageAssetManager == null) {
            if (this.asyncDrawEnabled) {
                synchronized (this.asyncLock) {
                    if (this.imageAssetManager == null) {
                        OptConfig.Settings.checkAndInitIsLowPixelsDevice((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                        this.imageAssetManager = new ImageAssetManager(getCallback(), this.imageAssetsFolder, this.imageAssetDelegate, this.composition.getImages(), this.disableRecycleBitmaps);
                    }
                }
            } else {
                OptConfig.Settings.checkAndInitIsLowPixelsDevice((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
                this.imageAssetManager = new ImageAssetManager(getCallback(), this.imageAssetsFolder, this.imageAssetDelegate, this.composition.getImages(), this.disableRecycleBitmaps);
            }
        }
        return this.imageAssetManager;
    }

    public Typeface getTypeface(String str, String str2) {
        FontAssetManager fontAssetManager = getFontAssetManager();
        if (fontAssetManager != null) {
            return fontAssetManager.getTypeface(str, str2);
        }
        return null;
    }

    private FontAssetManager getFontAssetManager() {
        if (getCallback() == null) {
            return null;
        }
        if (this.fontAssetManager == null) {
            this.fontAssetManager = new FontAssetManager(getCallback(), this.fontAssetDelegate);
        }
        return this.fontAssetManager;
    }

    private Context getContext() {
        Drawable.Callback callback = getCallback();
        if (callback != null && ZeusTransformUtils.instanceOf(callback, View.class)) {
            return (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((View) ZeusTransformUtils.preCheckCast(callback, View.class, "com.byted.broadcast.lite")).getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(this, runnable2, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        Drawable.Callback callback = getCallback();
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(this, runnable2);
    }

    private float getMaxScale(Canvas canvas) {
        return Math.min(canvas.getWidth() / this.composition.getBounds().width(), canvas.getHeight() / this.composition.getBounds().height());
    }

    private void drawWithNewAspectRatio(Canvas canvas) {
        float f;
        if (this.compositionLayer == null) {
            return;
        }
        int i = -1;
        Rect bounds = getBounds();
        float width = bounds.width() / this.composition.getBounds().width();
        float height = bounds.height() / this.composition.getBounds().height();
        if (this.isExtraScaleEnabled) {
            float min = Math.min(width, height);
            if (min < 1.0f) {
                f = 1.0f / min;
                width /= f;
                height /= f;
            } else {
                f = 1.0f;
            }
            if (f > 1.0f) {
                i = canvas.save();
                float width2 = bounds.width() / 2.0f;
                float height2 = bounds.height() / 2.0f;
                float f2 = width2 * min;
                float f3 = min * height2;
                canvas.translate(width2 - f2, height2 - f3);
                canvas.scale(f, f, f2, f3);
            }
        }
        this.matrix.reset();
        this.matrix.preScale(width, height);
        this.compositionLayer.draw(canvas, this.matrix, this.alpha);
        if (i > 0) {
            canvas.restoreToCount(i);
        }
    }

    private void drawWithOriginalAspectRatio(Canvas canvas) {
        float f;
        if (this.compositionLayer == null) {
            return;
        }
        float f2 = this.scale;
        float maxScale = getMaxScale(canvas);
        if (f2 > maxScale) {
            f = this.scale / maxScale;
        } else {
            maxScale = f2;
            f = 1.0f;
        }
        int i = -1;
        if (f > 1.0f) {
            i = canvas.save();
            float width = this.composition.getBounds().width() / 2.0f;
            float height = this.composition.getBounds().height() / 2.0f;
            float f3 = width * maxScale;
            float f4 = height * maxScale;
            canvas.translate((getScale() * width) - f3, (getScale() * height) - f4);
            canvas.scale(f, f, f3, f4);
        }
        this.matrix.reset();
        this.matrix.preScale(maxScale, maxScale);
        this.compositionLayer.draw(canvas, this.matrix, this.alpha);
        if (i > 0) {
            canvas.restoreToCount(i);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private static class ColorFilterData {
        final ColorFilter colorFilter;
        final String contentName;
        final String layerName;

        ColorFilterData(String str, String str2, ColorFilter colorFilter) {
            this.layerName = str;
            this.contentName = str2;
            this.colorFilter = colorFilter;
        }

        public int hashCode() {
            String str = this.layerName;
            int hashCode = str != null ? 527 * str.hashCode() : 17;
            String str2 = this.contentName;
            return str2 != null ? hashCode * 31 * str2.hashCode() : hashCode;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(obj, ColorFilterData.class)) {
                return false;
            }
            ColorFilterData colorFilterData = (ColorFilterData) ZeusTransformUtils.preCheckCast(obj, ColorFilterData.class, "com.byted.broadcast.lite");
            return hashCode() == colorFilterData.hashCode() && this.colorFilter == colorFilterData.colorFilter;
        }
    }

    private void configErrorReportResId() {
        LottieComposition lottieComposition = this.composition;
        if (lottieComposition != null) {
            String str = this.imageAssetsFolder;
            if (str != null) {
                lottieComposition.errorReportResId = str;
            }
            ImageAssetDelegate imageAssetDelegate = this.imageAssetDelegate;
            if (imageAssetDelegate != null) {
                this.composition.errorReportResId = imageAssetDelegate.getClass().getName();
            }
        }
    }

    public boolean setCompositionAsync(LottieComposition lottieComposition, OptConfig.ICompositionAsyncCallback iCompositionAsyncCallback) {
        OptConfig.ICompositionAsyncCallback iCompositionAsyncCallback2 = (OptConfig.ICompositionAsyncCallback) ZeusTransformUtils.wrapperContextForParams(iCompositionAsyncCallback, OptConfig.ICompositionAsyncCallback.class, "com.byted.broadcast.lite");
        OptConfig.traceDrawableSetCompositionAsync(this);
        if (this.composition == lottieComposition) {
            if (iCompositionAsyncCallback2 != null) {
                iCompositionAsyncCallback2.onCompleted(false);
            }
            return false;
        }
        if (OptConfig.AB.optSwitch) {
            this.isDirty = false;
        }
        clearCompositionWithoutInvalidateSelf();
        this.composition = lottieComposition;
        configErrorReportResId();
        buildCompositionLayerAsync(lottieComposition, new OptConfig.ICompositionLayerAsyncCallback(this, lottieComposition, iCompositionAsyncCallback2) { // from class: com.airbnb.lottie.LottieDrawable.14
            final /* synthetic */ LottieDrawable this$0;
            final /* synthetic */ OptConfig.ICompositionAsyncCallback val$callback;
            final /* synthetic */ LottieComposition val$composition;

            {
                OptConfig.ICompositionAsyncCallback iCompositionAsyncCallback3 = (OptConfig.ICompositionAsyncCallback) ZeusTransformUtils.wrapperContextForParams(iCompositionAsyncCallback2, OptConfig.ICompositionAsyncCallback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$callback = iCompositionAsyncCallback3;
            }

            @Override // com.airbnb.lottie.opt.OptConfig.ICompositionLayerAsyncCallback
            public void onCompleted(CompositionLayer compositionLayer) {
                if (this.this$0.checkCompositionChanged(this.val$composition)) {
                    return;
                }
                this.this$0.invalidateSelf();
                if (compositionLayer != null) {
                    this.this$0.compositionLayer = compositionLayer;
                    if (OptConfig.AB.optSwitch) {
                        this.this$0.checkLottieSize();
                    }
                } else {
                    this.this$0.buildCompositionLayer();
                }
                this.this$0.setCompositionCompositionLayerAfter();
                OptConfig.ICompositionAsyncCallback iCompositionAsyncCallback3 = this.val$callback;
                if (iCompositionAsyncCallback3 != null) {
                    iCompositionAsyncCallback3.onCompleted(true);
                }
            }
        });
        return true;
    }

    private void clearCompositionWithoutInvalidateSelf() {
        recycleBitmaps();
        if (this.animator.isRunning()) {
            this.animator.cancel();
        }
        this.composition = null;
        this.compositionLayer = null;
        this.imageAssetManager = null;
        this.animator.clearComposition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkCompositionChanged(LottieComposition lottieComposition) {
        LottieComposition lottieComposition2 = this.composition;
        return lottieComposition2 == null || lottieComposition2 != lottieComposition;
    }

    private void buildCompositionLayerAsync(LottieComposition lottieComposition, OptConfig.ICompositionLayerAsyncCallback iCompositionLayerAsyncCallback) {
        LottieTask.EXECUTOR.execute(new Runnable(this, lottieComposition, (OptConfig.ICompositionLayerAsyncCallback) ZeusTransformUtils.wrapperContextForParams(iCompositionLayerAsyncCallback, OptConfig.ICompositionLayerAsyncCallback.class, "com.byted.broadcast.lite")) { // from class: com.airbnb.lottie.LottieDrawable.15
            final /* synthetic */ LottieDrawable this$0;
            final /* synthetic */ OptConfig.ICompositionLayerAsyncCallback val$callback;
            final /* synthetic */ LottieComposition val$varComposition;

            {
                OptConfig.ICompositionLayerAsyncCallback iCompositionLayerAsyncCallback2 = (OptConfig.ICompositionLayerAsyncCallback) ZeusTransformUtils.wrapperContextForParams(r5, OptConfig.ICompositionLayerAsyncCallback.class, "com.byted.broadcast.lite");
                this.this$0 = this;
                this.val$callback = iCompositionLayerAsyncCallback2;
            }

            @Override // java.lang.Runnable
            public void run() {
                final CompositionLayer compositionLayer;
                if (this.this$0.checkCompositionChanged(this.val$varComposition)) {
                    return;
                }
                try {
                    compositionLayer = new CompositionLayer(this.this$0, LayerParser.parse(this.val$varComposition), this.val$varComposition.getLayers(), this.val$varComposition);
                } catch (Throwable th) {
                    if (OptConfig.DEBUG) {
                        Log.e(L.TAG, "buildCompositionLayerAsync error:", th);
                    }
                    compositionLayer = null;
                }
                if (this.this$0.checkCompositionChanged(this.val$varComposition)) {
                    return;
                }
                OptConfig.getUiHandler().post(new Runnable() { // from class: com.airbnb.lottie.LottieDrawable.15.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass15.this.val$callback.onCompleted(compositionLayer);
                    }
                });
            }
        });
    }

    public boolean canAsyncBitmapDraw() {
        boolean z = this.asyncDrawEnabled && isLottieDrawableInUse() && isRunning();
        if (this.isJustAfterAnimationStart) {
            if (!z) {
                this.isJustAfterAnimationStart = false;
            } else {
                if (this.animator.getFrame() == this.frameWhenAnimationStart) {
                    return false;
                }
                this.isJustAfterAnimationStart = false;
            }
        }
        return z;
    }

    private boolean isLottieDrawableInUse() {
        LottieAnimationView host = getHost();
        return host != null && host.getDrawable() == this;
    }

    public LottieAnimationView getHost() {
        WeakReference<LottieAnimationView> weakReference = this.mHost;
        if (weakReference != null) {
            return (LottieAnimationView) ZeusTransformUtils.preCheckCast(weakReference.get(), LottieAnimationView.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    public void setHost(LottieAnimationView lottieAnimationView) {
        if (OptConfig.AB.optSwitch && OptConfig.AB.optAsyncDraw) {
            this.asyncDrawEnabled = true;
            this.mHost = new WeakReference<>(lottieAnimationView);
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(lottieAnimationView.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            this.asyncDrawComponent = new LAsyncDrawComponent(this, context != null ? ZeusTransformUtils.getResources(context, "com.byted.broadcast.lite").getDisplayMetrics() : null);
            Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: com.airbnb.lottie.LottieDrawable.16
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    LottieDrawable.this.isJustAfterAnimationStart = true;
                    LottieDrawable lottieDrawable = LottieDrawable.this;
                    lottieDrawable.frameWhenAnimationStart = lottieDrawable.animator.getSpeed() > 0.0f ? LottieDrawable.this.animator.getMinFrame() : LottieDrawable.this.animator.getMaxFrame();
                }
            };
            this.animatorListener = animatorListener;
            this.animator.addListener(animatorListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkLottieSize() {
        CompositionLayer compositionLayer;
        if (OptConfig.AB.optSwitch && OptConfig.AB.optAsyncDraw && this.asyncDrawEnabled && (compositionLayer = this.compositionLayer) != null) {
            int w = compositionLayer.getW();
            int h = this.compositionLayer.getH();
            int i = OptConfig.Settings.MAX_OPT_ASYNC_DRAW_SIZE;
            if (OptConfig.Settings.isLowDevice) {
                i = OptConfig.Settings.MAX_OPT_ASYNC_DRAW_SIZE_FOR_LOW;
            }
            if (w <= 0 || h <= 0 || w * h < i) {
                return;
            }
            disableAsyncDraw();
        }
    }

    public void disableAsyncDraw() {
        LottieAnimationView lottieAnimationView;
        if (this.asyncDrawEnabled) {
            this.asyncDrawEnabled = false;
            WeakReference<LottieAnimationView> weakReference = this.mHost;
            if (weakReference != null && (lottieAnimationView = (LottieAnimationView) ZeusTransformUtils.preCheckCast(weakReference.get(), LottieAnimationView.class, "com.byted.broadcast.lite")) != null) {
                lottieAnimationView.onAsyncDrawEnableChanged();
            }
            LAsyncDrawComponent lAsyncDrawComponent = this.asyncDrawComponent;
            if (lAsyncDrawComponent != null) {
                lAsyncDrawComponent.cancelAnimation();
                this.asyncDrawComponent.recycle();
            }
            if (this.mLastBitmap != null) {
                this.mLastBitmap = null;
            }
        }
    }

    public boolean isAsyncDrawEnabled() {
        return this.asyncDrawEnabled;
    }

    public Bitmap getDrawingBitmap() {
        LAsyncDrawComponent lAsyncDrawComponent = this.asyncDrawComponent;
        if (lAsyncDrawComponent == null) {
            return null;
        }
        Bitmap drawingBitmap = lAsyncDrawComponent.getDrawingBitmap(this.mLastBitmap);
        this.mLastBitmap = drawingBitmap;
        this.isDirty = false;
        return drawingBitmap;
    }

    public void setLayoutSize(int i, int i2) {
        OptConfig.traceSetLayoutSize(this, i, i2);
        this.layoutWidth = i;
        this.layoutHeight = i2;
    }

    public CompositionLayer getCompositionLayer() {
        return this.compositionLayer;
    }
}
