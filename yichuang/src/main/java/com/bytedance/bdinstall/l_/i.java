package com.bytedance.bdinstall.l_;

/* compiled from: InstanceHolder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class i<T> {
    private volatile T a;

    public abstract T b(Object... objArr);

    public final T c(Object... objArr) {
        if (this.a == null) {
            synchronized (this) {
                if (this.a == null) {
                    this.a = b(objArr);
                }
            }
        }
        return this.a;
    }
}
