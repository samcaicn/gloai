package com.airbnb.lottie.asyncdraw;

import android.graphics.Bitmap;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.cache.LBitmapCache;
import com.airbnb.lottie.cache.LBitmapFactory;
import com.airbnb.lottie.model.layer.CompositionLayer;
import com.airbnb.lottie.opt.DrawFpsTracerHelper;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.LExecutor;
import com.airbnb.lottie.utils.LottieValueAnimator;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LAsyncDrawComponent {
    private final LottieDrawable mLottieDrawable;
    private DisplayMetrics metrics;
    private Handler mWorker = null;
    private Float mProgressValue = null;
    private Runnable mDrawRunnable = new Runnable() { // from class: com.airbnb.lottie.asyncdraw.LAsyncDrawComponent.2
        @Override // java.lang.Runnable
        public void run() {
            if (LAsyncDrawComponent.this.mWorker != null) {
                LAsyncDrawComponent.this.mWorker.removeCallbacks(LAsyncDrawComponent.this.mDrawRunnable);
            }
            Float f = LAsyncDrawComponent.this.mProgressValue;
            CompositionLayer compositionLayer = LAsyncDrawComponent.this.mLottieDrawable.getCompositionLayer();
            if (f == null || compositionLayer == null) {
                return;
            }
            synchronized (LAsyncDrawComponent.this.mLottieDrawable.asyncLock) {
                compositionLayer.setProgress(glide.floatValue());
                try {
                    if (LAsyncDrawComponent.this.mLottieDrawable.canAsyncBitmapDraw()) {
                        DrawFpsTracerHelper.onAsyncDraw(LAsyncDrawComponent.this.mLottieDrawable, LBitmapFactory.INSTANCE.draw(LAsyncDrawComponent.this.mLottieDrawable, LAsyncDrawComponent.this.metrics));
                    }
                } catch (Throwable th) {
                    if (OptConfig.DEBUG) {
                        Log.e(L.TAG, "drawBitmapAhead error:", th);
                    }
                }
            }
        }
    };
    private Runnable mRecycleRunnable = new Runnable() { // from class: com.airbnb.lottie.asyncdraw.LAsyncDrawComponent.3
        @Override // java.lang.Runnable
        public void run() {
            LBitmapCache.INSTANCE.recycle(LAsyncDrawComponent.this.mLottieDrawable);
            LBitmapFactory.INSTANCE.recycle(LAsyncDrawComponent.this.mLottieDrawable);
        }
    };

    public LAsyncDrawComponent(LottieDrawable lottieDrawable, DisplayMetrics displayMetrics) {
        this.mLottieDrawable = lottieDrawable;
        this.metrics = displayMetrics;
    }

    public Bitmap getDrawingBitmap(Bitmap bitmap) {
        Bitmap first = LBitmapFactory.INSTANCE.first(this.mLottieDrawable);
        if (first != null) {
            if (bitmap != null) {
                release(bitmap);
            }
            DrawFpsTracerHelper.onAsyncGetDrawingBitmap(this.mLottieDrawable, true);
            return first;
        }
        DrawFpsTracerHelper.onAsyncGetDrawingBitmap(this.mLottieDrawable, false);
        return bitmap;
    }

    public void drawBitmapAhead(LottieValueAnimator lottieValueAnimator) {
        this.mProgressValue = Float.valueOf(lottieValueAnimator.getAnimatedValueAbsolute());
        this.mLottieDrawable.invalidateSelf();
        if (this.mWorker == null) {
            this.mWorker = LExecutor.INSTANCE.work(this.mLottieDrawable);
        }
        this.mWorker.post(this.mDrawRunnable);
    }

    public void recycle() {
        Handler handler = this.mWorker;
        if (handler != null) {
            handler.post(this.mRecycleRunnable);
        }
    }

    public void release(final Bitmap bitmap) {
        Handler handler = this.mWorker;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.airbnb.lottie.asyncdraw.LAsyncDrawComponent.1
                @Override // java.lang.Runnable
                public void run() {
                    LBitmapCache.INSTANCE.release(LAsyncDrawComponent.this.mLottieDrawable, bitmap);
                }
            });
        }
    }

    public void cancelAnimation() {
        this.mProgressValue = null;
        Handler handler = this.mWorker;
        if (handler != null) {
            handler.removeCallbacks(this.mDrawRunnable);
        }
    }
}
