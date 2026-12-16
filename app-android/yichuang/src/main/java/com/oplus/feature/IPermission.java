package com.oplus.feature;

import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IPermission {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Dummy implements IPermission {
    }

    default boolean isPermit(String feature) {
        return true;
    }

    default boolean isDebug() {
        return false;
    }

    default boolean isCryptoEnable() {
        return false;
    }

    default void permissionsFilter(Map<String, ? extends Object> systemConfig) {
    }
}
