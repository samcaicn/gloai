package com.mediatek.internal.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface AppDispatchPolicy {
    public static final int EXCLUDED_RUNTIME_FLAGS = 33161;

    boolean checkPackageName(String str);

    default boolean checkZygotePolicy(int zygotePolicyFlags) {
        return (Integer.MIN_VALUE & zygotePolicyFlags) != 0;
    }

    default boolean checkruntimeFlags(int runtimeFlags) {
        return (33161 & runtimeFlags) == 0;
    }
}
