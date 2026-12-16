package android.view;

import android.content.Context;
import android.graphics.Region;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IOplusSystemUINavigationGestureExt {
    default void registerSmartSideBarRegion(Context context) {
    }

    default void unregisterSmartSideBarRegion() {
    }

    default Region getSmartSideBarRegion() {
        return new Region();
    }
}
