package com.oplus.screenshot;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusLongshotController {
    boolean findInfo(OplusLongshotViewInfo oplusLongshotViewInfo);

    default boolean overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent, int oldScrollY, boolean result) {
        return false;
    }

    default boolean isLongshotConnected() {
        return false;
    }

    default int getOverScrollMode(int overScrollMode) {
        return overScrollMode;
    }
}
