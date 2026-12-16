package com.android.internal.telephony.common;

import com.android.internal.telephony.common.OplusFeatureList;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface IOplusCommonFactory {
    boolean isValid(int i);

    default <T extends IOplusCommonFeature> T getFeature(T t, Object... objArr) {
        verityParams(t);
        return t;
    }

    default <T extends IOplusCommonFeature> T getFeatureInCache(int i, T t) {
        verityParams(t);
        return t;
    }

    default <T extends IOplusCommonFeature> void verityParams(T t) throws IllegalArgumentException {
        if (t == null) {
            throw new IllegalArgumentException("def can not be null");
        }
        if (t.index() != OplusFeatureList.OplusIndex.End) {
            return;
        }
        throw new IllegalArgumentException(t + "must override index() method");
    }

    default void verityParamsType(String str, Object[] objArr, int i, Class... clsArr) throws IllegalArgumentException {
        if (objArr == null || clsArr == null || objArr.length != i || clsArr.length != i) {
            throw new IllegalArgumentException(str + " need +" + i + " params");
        }
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (obj != null && !clsArr[i2].isInstance(obj)) {
                throw new IllegalArgumentException(clsArr[i2].getName() + " is not instance " + objArr[i2]);
            }
        }
    }
}
