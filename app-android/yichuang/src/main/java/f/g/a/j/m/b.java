package f.g.a.j.m;

import androidx.annotation.NonNull;
import f.g.a.j.k.s;
import f.g.a.p.i;

/* compiled from: SimpleResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b<T> implements s<T> {
    public final T a;

    public b(@NonNull T t) {
        i.d(t);
        this.a = t;
    }

    @Override // f.g.a.j.k.s
    public void a() {
    }

    @Override // f.g.a.j.k.s
    @NonNull
    public Class<T> c() {
        return (Class<T>) this.a.getClass();
    }

    @Override // f.g.a.j.k.s
    @NonNull
    public final T get() {
        return this.a;
    }

    @Override // f.g.a.j.k.s
    public final int getSize() {
        return 1;
    }
}
