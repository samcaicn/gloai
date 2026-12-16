package com.android.internal.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IZygoteArgumentsExt {
    default boolean canParseArg(String arg) {
        return false;
    }

    default void doParseArg(String arg) throws IllegalArgumentException {
    }

    default String[] getOplusHiddenApiExemptions() {
        return null;
    }
}
