package com.bytedance.android.sodecompress.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Pair<T1, T2> {
    private Object o1;
    private Object o2;

    public Pair(T1 t1, T2 t2) {
        this.o1 = t1;
        this.o2 = t2;
    }

    public T1 getFirst() {
        return (T1) this.o1;
    }

    public T2 getSecond() {
        return (T2) this.o2;
    }
}
