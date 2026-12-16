package com.oplus.autolayout;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IAutoLayoutAdapterExt {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Dummy implements IAutoLayoutAdapterExt {
    }

    default void onAttachedToWindow(View recyclerView, Object layoutManager) {
    }

    default int getSpanSize(Object obj, int in) {
        return in;
    }

    default boolean checkFindItemPositions(Object obj, int[] iArr) {
        return false;
    }

    default int[] findFirstVisibleItemPositions(Object obj, int[] iArr) {
        return iArr;
    }

    default int[] findFirstCompletelyVisibleItemPositions(Object obj, int[] iArr) {
        return iArr;
    }

    default int[] findLastVisibleItemPositions(Object obj, int[] iArr) {
        return iArr;
    }

    default int[] findLastCompletelyVisibleItemPositions(Object obj, int[] iArr) {
        return iArr;
    }

    default void getItemOffsets(Rect outRect, View view, View parent, Object state) {
    }

    default void attachViewPagerToWindow(View viewPager) {
    }

    default DisplayMetrics setDisplayMetrics(DisplayMetrics dm) {
        return dm;
    }

    default void onTinkerSuccess(Object obj) {
    }
}
