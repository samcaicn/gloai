package com.facebook.imagepipeline.memory;

import java.util.HashSet;
import java.util.Set;

/* compiled from: LruBucketsPoolBackend.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class s<T> implements ac<T> {
    private final Set<T> a = new HashSet();
    private final g<T> b = new g<>();

    @Override // com.facebook.imagepipeline.memory.ac
    public T b(int i) {
        return c(this.b.a(i));
    }

    @Override // com.facebook.imagepipeline.memory.ac
    public void a(T t) {
        boolean add;
        synchronized (this) {
            add = this.a.add(t);
        }
        if (add) {
            this.b.a(b((s<T>) t), t);
        }
    }

    @Override // com.facebook.imagepipeline.memory.ac
    public T a() {
        return c(this.b.a());
    }

    private T c(T t) {
        if (t != null) {
            synchronized (this) {
                this.a.remove(t);
            }
        }
        return t;
    }
}
