package com.oplus.wrapper.util;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SparseArray<E> {
    private final android.util.SparseArray mSparseArray;

    public SparseArray(android.util.SparseArray sparseArray) {
        this.mSparseArray = sparseArray;
    }

    public E removeReturnOld(int i) {
        return (E) this.mSparseArray.removeReturnOld(i);
    }
}
