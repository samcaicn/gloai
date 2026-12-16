package com.android.internal.os;

import java.util.HashMap;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IPowerProfileExt {
    default boolean readPowerValuesFromXml(HashMap<String, Double[]> powerArrayMap, HashMap<String, Double> powerItemMap) {
        return false;
    }
}
