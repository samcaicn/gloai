package com.android.internal.policy;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Set;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IAttributeCacheExt {
    default void initCacheSize(int cacheSize) {
    }

    default void updatePackages(Set<String> packageSet, ArrayList<String> skipPackages, ArrayList<String> protectPackages, long maxCacheTime) {
    }

    default void removePackage(String packageName) {
    }

    default void evictAll() {
    }

    default void getCache(String packageName) {
    }

    default boolean putCache(String packageName) {
        return true;
    }

    default void dump(PrintWriter pw) {
    }
}
