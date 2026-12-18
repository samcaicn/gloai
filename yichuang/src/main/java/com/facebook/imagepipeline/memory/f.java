package com.facebook.imagepipeline.memory;

import java.util.LinkedList;
import java.util.Queue;
import javax.annotation.Nullable;

/* compiled from: Bucket.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
class f<V> {
    public final int a;
    public final int b;
    final Queue c;
    private final boolean d;
    private int e;

    public f(int i, int i2, int i3, boolean z) {
        com.facebook.common.internal.h.b(i > 0);
        com.facebook.common.internal.h.b(i2 >= 0);
        com.facebook.common.internal.h.b(i3 >= 0);
        this.a = i;
        this.b = i2;
        this.c = new LinkedList();
        this.e = i3;
        this.d = z;
    }

    public boolean a() {
        return this.e + b() > this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.c.size();
    }

    @Nullable
    @Deprecated
    public V c() {
        V d = d();
        if (d != null) {
            this.e++;
        }
        return d;
    }

    @Nullable
    public V d() {
        return (V) this.c.poll();
    }

    public void e() {
        this.e++;
    }

    public void a(V v) {
        com.facebook.common.internal.h.a(v);
        if (this.d) {
            com.facebook.common.internal.h.b(this.e > 0);
            this.e--;
            b(v);
        } else {
            int i = this.e;
            if (i > 0) {
                this.e = i - 1;
                b(v);
            } else {
                com.facebook.common.d.a_.c("BUCKET", "Tried to release value %s from an empty bucket!", v);
            }
        }
    }

    void b(V v) {
        this.c.add(v);
    }

    public void f() {
        com.facebook.common.internal.h.b(this.e > 0);
        this.e--;
    }

    public int g() {
        return this.e;
    }
}
