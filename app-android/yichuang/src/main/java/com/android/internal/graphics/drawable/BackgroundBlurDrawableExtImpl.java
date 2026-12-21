package com.android.internal.graphics.drawable;

import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Log;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.oplus.graphics.OplusBlurParam;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BackgroundBlurDrawableExtImpl implements IBackgroundBlurDrawableExt {
    private static final String TAG = BackgroundBlurDrawableExtImpl.class.getSimpleName();
    private BackgroundBlurDrawable mBase;
    private OplusBlurParam mBlurParams = new OplusBlurParam();
    private String mPackageName;

    public BackgroundBlurDrawableExtImpl(Object object) {
        if (object != null && (object instanceof BackgroundBlurDrawable)) {
            this.mBase = (BackgroundBlurDrawable) object;
        }
    }

    public BackgroundBlurDrawable.BlurRegion[] sortBlurRegionsIfNeeded(BackgroundBlurDrawable.BlurRegion[] tmpBlurRegions) {
        if (!"com.oplus.secondaryhome".equals(this.mPackageName)) {
            return tmpBlurRegions;
        }
        int length = tmpBlurRegions.length;
        for (int left = 0; left < length; left++) {
            for (int right = left + 1; right < length; right++) {
                int leftValue = tmpBlurRegions[left].blurRadius;
                int rightValue = tmpBlurRegions[right].blurRadius;
                if (leftValue > rightValue) {
                    BackgroundBlurDrawable.BlurRegion tmpRegion = tmpBlurRegions[left];
                    tmpBlurRegions[left] = tmpBlurRegions[right];
                    tmpBlurRegions[right] = tmpRegion;
                }
            }
        }
        Log.d(TAG, "resort background blur drawable regions for secondaryhome");
        return tmpBlurRegions;
    }

    public void setPackageName(String packageName) {
        this.mPackageName = packageName;
    }

    public void setBlurParams(Object blur) {
        if (!(blur instanceof OplusBlurParam)) {
            Log.d(TAG, "blurParams is not instance of OplusBlurParam");
            return;
        }
        OplusBlurParam blurParams = (OplusBlurParam) blur;
        boolean changed = !this.mBlurParams.equals(blurParams);
        if (changed) {
            this.mBlurParams.fromFloatArray(blurParams.toFloatArray());
            this.mBase.getWrapper().updatePathWhenWeightChange();
            this.mBase.invalidateSelf();
            this.mBase.getWrapper().getAggregator().onBlurDrawableUpdated(this.mBase);
        }
    }

    public float[] blurParamToFloatArray() {
        return this.mBlurParams.toFloatArray();
    }

    public void buildRectPathWithSmoothWeight(Path path, Rect bounds, float[] tmpRadii, Path.Direction dir) {
        float weightParam = this.mBlurParams.getSmoothCornerWeight();
        if (weightParam != 2.0f) {
            RectF rectF = new RectF();
            rectF.set(bounds);
            path.addSmoothRoundRect(rectF, tmpRadii, dir, weightParam);
            return;
        }
        path.addRoundRect(bounds.left, bounds.top, bounds.right, bounds.bottom, tmpRadii, Path.Direction.CW);
    }
}
