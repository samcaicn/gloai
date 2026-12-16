package android.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IGradientDrawableExt {
    default void drawRoundRect(boolean smoothRound, Canvas canvas, RectF rect, float rad, boolean haveStroke, Paint fillPaint, Paint strokePaint) {
    }

    default void drawRoundRect(boolean smoothRound, boolean isSmooth, Canvas canvas, RectF rect, float rad, float weight, boolean haveStroke, Paint fillPaint, Paint strokePaint) {
    }

    default boolean checkElementsName(String name) {
        return false;
    }

    default void inflateChildElements(String name, Resources res, Resources.Theme theme, AttributeSet set) {
    }

    default void setSmoothRoundStyle(boolean smooth) {
    }

    default void setSmoothRoundStyle(boolean smooth, float smoothWeight, boolean smoothStyle) {
    }

    default boolean getSmoothRoundStyle() {
        return false;
    }

    default boolean getGradientStateSmoothRoundStyle() {
        return false;
    }

    default float getSmoothWeight() {
        return 0.0f;
    }

    default boolean getGradientStateSmoothWeightStyle() {
        return false;
    }
}
