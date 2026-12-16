package android.graphics.drawable;

import android.common.OplusFeatureCache;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.drawable.IOplusGradientHooks;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.android.internal.R;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusGradientDrawableExtImpl implements IGradientDrawableExt {
    private GradientDrawable mBase;
    private boolean mGradientStateSmoothRound;
    private boolean mGradientStateSmoothWeight;
    private boolean mSmoothRound;
    private float mSmoothWeight;

    public OplusGradientDrawableExtImpl(Object base) {
        this.mBase = (GradientDrawable) base;
    }

    public void drawRoundRect(boolean smoothRound, Canvas canvas, RectF rect, float rad, boolean haveStroke, Paint fillPaint, Paint strokePaint) {
        ((IOplusGradientHooks) OplusFeatureCache.getOrCreate(IOplusGradientHooks.DEFAULT, new Object[0])).drawRoundRect(smoothRound, canvas, rect, rad, haveStroke, fillPaint, strokePaint);
    }

    public void drawRoundRect(boolean smoothRound, boolean isSmooth, Canvas canvas, RectF rect, float rad, float weight, boolean haveStroke, Paint fillPaint, Paint strokePaint) {
        ((IOplusGradientHooks) OplusFeatureCache.getOrCreate(IOplusGradientHooks.DEFAULT, new Object[0])).drawRoundRect(smoothRound, isSmooth, canvas, rect, rad, weight, haveStroke, fillPaint, strokePaint);
    }

    public boolean checkElementsName(String name) {
        if (name.trim().equals("smooth-rect")) {
            this.mSmoothRound = true;
            this.mGradientStateSmoothRound = true;
            return true;
        }
        return false;
    }

    public void inflateChildElements(String name, Resources res, Resources.Theme theme, AttributeSet set) {
        if (!name.equals("smooth-weight")) {
            if (name.trim().equals("smooth-rect")) {
                this.mSmoothRound = true;
                this.mGradientStateSmoothRound = true;
                return;
            } else {
                Log.w("drawable", "Bad element under <shape>: " + name);
                return;
            }
        }
        TypedArray a = GradientDrawable.obtainAttributes(res, theme, set, R.styleable.GradientDrawableGradient);
        TypedValue tv = a.peekValue(7);
        if (tv != null) {
            this.mGradientStateSmoothWeight = true;
            this.mSmoothWeight = tv.getFloat();
        }
        a.recycle();
    }

    public void setSmoothRoundStyle(boolean smooth) {
        this.mSmoothRound = smooth;
    }

    public void setSmoothRoundStyle(boolean smooth, float smoothWeight, boolean smoothStyle) {
        this.mSmoothRound = smooth;
        this.mGradientStateSmoothWeight = smoothStyle;
        this.mSmoothWeight = smoothWeight;
    }

    public boolean getSmoothRoundStyle() {
        return this.mSmoothRound;
    }

    public boolean getGradientStateSmoothRoundStyle() {
        return this.mGradientStateSmoothRound;
    }

    public boolean getGradientStateSmoothWeightStyle() {
        return this.mGradientStateSmoothWeight;
    }

    public float getSmoothWeight() {
        return this.mSmoothWeight;
    }
}
