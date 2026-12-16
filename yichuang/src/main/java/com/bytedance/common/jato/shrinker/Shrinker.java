package com.bytedance.common.jato.shrinker;

import android.os.Build;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Shrinker {
    public static final int DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O = 2048;
    public static final int DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O = 512;
    private static Shrinker sInstance;

    public static synchronized Shrinker getInstance() {
        Shrinker shrinker;
        synchronized (Shrinker.class) {
            if (sInstance == null) {
                sInstance = new Shrinker();
            }
            shrinker = sInstance;
        }
        return shrinker;
    }

    @Deprecated
    public int doShrink() {
        return doShrink(DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_PRE_O, DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O);
    }

    @Deprecated
    public int doShrinkRegion(int i) {
        if (Build.VERSION.SDK_INT < 26 || !ShrinkerNativeHolder.a()) {
            return 0;
        }
        return ShrinkerNativeHolder.shrinkRegionNative(i);
    }

    @Deprecated
    public int doShrink(int i) {
        return doShrink(i, DEFAULT_DESIRABLE_LOWEST_HEAP_SIZE_POST_O);
    }

    public int doShrink(int i, int i2) {
        if (Build.VERSION.SDK_INT > 23 && Build.VERSION.SDK_INT <= 29 && ShrinkerNativeHolder.a()) {
            ShrinkerNativeHolder.shrinkMallocNative(2, 16);
        }
        if (Build.VERSION.SDK_INT <= 19 || !ShrinkerNativeHolder.a()) {
            return -1;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return ShrinkerNativeHolder.shrinkHeapNative(i);
        }
        return ShrinkerNativeHolder.shrinkRegionNative(i2);
    }

    @Deprecated
    public int shrinkWebviewNative() {
        return ShrinkerNativeHolder.shrinkWebviewNative();
    }
}
