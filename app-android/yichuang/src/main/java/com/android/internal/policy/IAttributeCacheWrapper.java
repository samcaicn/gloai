package com.android.internal.policy;

import java.io.PrintWriter;
import java.util.ArrayList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IAttributeCacheWrapper {
    default void setOptimize(boolean needOptimize, ArrayList<String> skipPackages, ArrayList<String> protectPackages, long maxCacheTime) {
    }

    default ArrayList<String> getPackages() {
        return new ArrayList<>();
    }

    default IAttributeCacheExt getExtImpl() {
        return new IAttributeCacheExt() { // from class: com.android.internal.policy.IAttributeCacheWrapper.1
        };
    }

    default void removePackageInternal(String packageName) {
    }

    default void dump(PrintWriter pw) {
    }
}
