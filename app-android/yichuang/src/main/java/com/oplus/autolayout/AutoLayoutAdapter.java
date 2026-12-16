package com.oplus.autolayout;

import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import system.ext.loader.core.ExtLoader;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class AutoLayoutAdapter {
    private static volatile AutoLayoutAdapter sInstance = null;
    public IAutoLayoutAdapterExt mOplusAutoLayoutAdapterExt = (IAutoLayoutAdapterExt) ExtLoader.type(IAutoLayoutAdapterExt.class).base(this).create();

    private AutoLayoutAdapter() {
    }

    public static AutoLayoutAdapter getInstance() {
        if (sInstance == null) {
            synchronized (AutoLayoutAdapter.class) {
                if (sInstance == null) {
                    sInstance = new AutoLayoutAdapter();
                }
            }
        }
        return sInstance;
    }

    public static void onAttachedToWindow(View recyclerView, Object layoutManager) {
        getInstance().mOplusAutoLayoutAdapterExt.onAttachedToWindow(recyclerView, layoutManager);
    }

    public static int getSpanSize(Object obj, int in) {
        return getInstance().mOplusAutoLayoutAdapterExt.getSpanSize(obj, in);
    }

    public static boolean checkFindItemPositions(Object obj, int[] iArr) {
        return getInstance().mOplusAutoLayoutAdapterExt.checkFindItemPositions(obj, iArr);
    }

    public static int[] findFirstVisibleItemPositions(Object obj, int[] iArr) {
        return getInstance().mOplusAutoLayoutAdapterExt.findFirstVisibleItemPositions(obj, iArr);
    }

    public static int[] findFirstCompletelyVisibleItemPositions(Object obj, int[] iArr) {
        return getInstance().mOplusAutoLayoutAdapterExt.findFirstCompletelyVisibleItemPositions(obj, iArr);
    }

    public static int[] findLastVisibleItemPositions(Object obj, int[] iArr) {
        return getInstance().mOplusAutoLayoutAdapterExt.findLastVisibleItemPositions(obj, iArr);
    }

    public static int[] findLastCompletelyVisibleItemPositions(Object obj, int[] iArr) {
        return getInstance().mOplusAutoLayoutAdapterExt.findLastCompletelyVisibleItemPositions(obj, iArr);
    }

    public static void getItemOffsets(Rect outRect, View view, View parent, Object state) {
        getInstance().mOplusAutoLayoutAdapterExt.getItemOffsets(outRect, view, parent, state);
    }

    public static void attachViewPagerToWindow(View viewPager) {
        getInstance().mOplusAutoLayoutAdapterExt.attachViewPagerToWindow(viewPager);
    }

    public static DisplayMetrics setDisplayMetrics(DisplayMetrics dm) {
        return getInstance().mOplusAutoLayoutAdapterExt.setDisplayMetrics(dm);
    }

    public static void onTinkerSuccess(Object obj) {
        getInstance().mOplusAutoLayoutAdapterExt.onTinkerSuccess(obj);
    }
}
