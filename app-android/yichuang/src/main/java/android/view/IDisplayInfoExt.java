package android.view;

import android.content.res.Configuration;
import android.graphics.Rect;
import android.util.DisplayMetrics;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IDisplayInfoExt {
    default boolean supportDisplayCompat() {
        return false;
    }

    default void overrideDisplayMetricsIfNeed(DisplayMetrics outMetrics) {
    }

    default void overrideDisplayMetricsIfNeed(DisplayMetrics inoutMetrics, Configuration configuration, int logicalDensityDpi, float physicalXDpi, float physicalYDpi) {
    }

    default void modifyMaxBoundsIfNeed(Rect bounds, Configuration configuration) {
    }
}
