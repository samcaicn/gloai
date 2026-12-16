package com.bytedance.android.sodecompress.model;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class Trouple<T1, T2, T3> {
    private Object o1;
    private Object o2;
    private Object o3;

    public Trouple(T1 t1, T2 t2, T3 t3) {
        this.o1 = t1;
        this.o2 = t2;
        this.o3 = t3;
    }

    public T1 getFirst() {
        return (T1) this.o1;
    }

    public T2 getSecond() {
        return (T2) this.o2;
    }

    public T3 getThird() {
        return (T3) this.o3;
    }
}
