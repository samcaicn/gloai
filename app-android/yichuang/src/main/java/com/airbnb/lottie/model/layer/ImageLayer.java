package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.opt.OptConfig;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class ImageLayer extends BaseLayer {
    private LottieImageAsset asset;
    private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
    private final Rect dst;
    private final Paint paint;
    private final Rect src;

    /* JADX INFO: Access modifiers changed from: package-private */
    public ImageLayer(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        this.src = new Rect();
        this.dst = new Rect();
        if (OptConfig.AB.optSwitch) {
            if (OptConfig.AB.optBitmapDrawFlagInLowDevice && OptConfig.Settings.isLowDevice) {
                this.paint = new LPaint(1);
            } else {
                this.paint = new LPaint(3);
            }
        } else {
            this.paint = new Paint(3);
        }
        if (layer == null || layer.getComposition() == null || layer.getComposition().getImages() == null) {
            return;
        }
        this.asset = (LottieImageAsset) ZeusTransformUtils.preCheckCast(layer.getComposition().getImages().get(layer.getRefId()), LottieImageAsset.class, "com.byted.broadcast.lite");
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void drawLayer(Canvas canvas, Matrix matrix, int i) {
        Bitmap bitmap = getBitmap();
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        float dpScale = Utils.dpScale();
        this.paint.setAlpha(i);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.colorFilterAnimation;
        if (baseKeyframeAnimation != null) {
            this.paint.setColorFilter((ColorFilter) ZeusTransformUtils.preCheckCast(baseKeyframeAnimation.getValue(), ColorFilter.class, "com.byted.broadcast.lite"));
        }
        canvas.save();
        canvas.concat(matrix);
        this.src.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        this.dst.set(0, 0, (int) (getDrawBitmapTargetWidth(bitmap) * dpScale), (int) (getDrawBitmapTargetHeight(bitmap) * dpScale));
        canvas.drawBitmap(bitmap, this.src, this.dst, this.paint);
        canvas.restore();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.animation.content.DrawingContent
    public void getBounds(RectF rectF, Matrix matrix) {
        super.getBounds(rectF, matrix);
        getBoundsInner(rectF, matrix);
    }

    private void getBoundsInner(RectF rectF, Matrix matrix) {
        if (getBitmap() != null) {
            if (OptConfig.AB.optSwitch) {
                rectF.set(0.0f, 0.0f, getDrawBitmapTargetWidth(r6) * Utils.dpScale(), getDrawBitmapTargetHeight(r6) * Utils.dpScale());
            } else {
                rectF.set(rectF.left, rectF.top, Math.min(rectF.right, r6.getWidth()), Math.min(rectF.bottom, r6.getHeight()));
            }
            this.boundsMatrix.mapRect(rectF);
        }
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer
    public void getBoundsApplyParent(RectF rectF, Matrix matrix) {
        super.getBoundsApplyParent(rectF, matrix);
        getBoundsInner(rectF, matrix);
    }

    private Bitmap getBitmap() {
        return this.lottieDrawable.getImageAsset(this.layerModel.getRefId());
    }

    private int getDrawBitmapTargetWidth(Bitmap bitmap) {
        LottieImageAsset lottieImageAsset = this.asset;
        if (lottieImageAsset != null && lottieImageAsset.bitmapHasBeenOptMemory) {
            return this.asset.getWidth();
        }
        return bitmap.getWidth();
    }

    private int getDrawBitmapTargetHeight(Bitmap bitmap) {
        LottieImageAsset lottieImageAsset = this.asset;
        if (lottieImageAsset != null && lottieImageAsset.bitmapHasBeenOptMemory) {
            return this.asset.getHeight();
        }
        return bitmap.getHeight();
    }

    @Override // com.airbnb.lottie.model.layer.BaseLayer, com.airbnb.lottie.model.KeyPathElement
    public <T> void addValueCallback(T t, LottieValueCallback<T> lottieValueCallback) {
        super.addValueCallback(t, lottieValueCallback);
        if (t == LottieProperty.COLOR_FILTER) {
            if (lottieValueCallback == null) {
                this.colorFilterAnimation = null;
            } else {
                this.colorFilterAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            }
        }
    }
}
