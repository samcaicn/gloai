package k.a;

import jxl.biff.BaseCompoundFile;

/* compiled from: Flowable.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class d<T> {
    public static final int a = Math.max(1, Integer.getInteger("rx2.buffer-size", BaseCompoundFile.PROPERTY_STORAGE_BLOCK_SIZE).intValue());

    public static int a() {
        return a;
    }

    public final d<T> b() {
        return c(a(), false, true);
    }

    public final d<T> c(int i2, boolean z, boolean z2) {
        k.a.t.b.b.e(i2, "bufferSize");
        return k.a.v.a.k(new k.a.t.e.a.c(this, i2, z2, z, k.a.t.b.a.b));
    }

    public final d<T> d() {
        return k.a.v.a.k(new k.a.t.e.a.d(this));
    }

    public final d<T> e() {
        return k.a.v.a.k(new k.a.t.e.a.f(this));
    }
}
