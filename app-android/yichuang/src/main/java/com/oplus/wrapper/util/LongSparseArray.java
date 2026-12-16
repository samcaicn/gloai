package com.oplus.wrapper.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class LongSparseArray<E> {
    private final android.util.LongSparseArray<E> mLongSparseArray;

    public LongSparseArray(android.util.LongSparseArray<E> longSparseArray) {
        this.mLongSparseArray = longSparseArray;
    }

    public int indexOfValueByValue(E value) {
        return this.mLongSparseArray.indexOfValueByValue(value);
    }
}
