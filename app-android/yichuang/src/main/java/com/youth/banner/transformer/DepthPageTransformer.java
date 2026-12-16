package com.youth.banner.transformer;

import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public class DepthPageTransformer extends BasePageTransformer {
    private static final float DEFAULT_MIN_SCALE = 0.75f;
    private float mMinScale;

    public DepthPageTransformer() {
        this.mMinScale = DEFAULT_MIN_SCALE;
    }

    public void transformPage(View view, float f2) {
        int width = view.getWidth();
        if (f2 < -1.0f) {
            view.setAlpha(0.0f);
            return;
        }
        if (f2 <= 0.0f) {
            view.setAlpha(1.0f);
            view.setTranslationX(0.0f);
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
            return;
        }
        if (f2 <= 1.0f) {
            view.setVisibility(0);
            view.setAlpha(1.0f - f2);
            view.setTranslationX(width * (-f2));
            float f3 = this.mMinScale;
            float abs = f3 + ((1.0f - f3) * (1.0f - Math.abs(f2)));
            view.setScaleX(abs);
            view.setScaleY(abs);
            if (f2 == 1.0f) {
                view.setVisibility(4);
                return;
            }
            return;
        }
        view.setAlpha(0.0f);
    }

    public DepthPageTransformer(float f2) {
        this.mMinScale = DEFAULT_MIN_SCALE;
        this.mMinScale = f2;
    }
}
