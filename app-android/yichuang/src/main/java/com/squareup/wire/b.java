package com.squareup.wire;

import com.squareup.wire.b;
import com.squareup.wire.b.a;
import java.io.IOException;
import java.io.Serializable;
import java.util.Objects;

/* compiled from: Message.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class b<M extends b<M, B>, B extends a<M, B>> implements Serializable {
    private final transient d<M> a;
    private final transient g.f b;
    transient int n = 0;
    protected transient int o = 0;

    public b(d<M> dVar, g.f fVar) {
        Objects.requireNonNull(dVar, "adapter == null");
        Objects.requireNonNull(fVar, "unknownFields == null");
        this.a = dVar;
        this.b = fVar;
    }

    public final g.f a() {
        g.f fVar = this.b;
        return fVar != null ? fVar : g.f.b_;
    }

    public String toString() {
        return this.a.b((d<M>) this);
    }

    /* compiled from: Message.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static abstract class a<T extends b<T, B>, B extends a<T, B>> {
        g.c h;
        f i;

        public final a<T, B> a(int i, com.squareup.wire.a aVar, Object obj) {
            if (this.i == null) {
                g.c cVar = new g.c();
                this.h = cVar;
                this.i = new f(cVar);
            }
            try {
                aVar.a().a(this.i, i, obj);
                return this;
            } catch (IOException unused) {
                throw new AssertionError();
            }
        }

        public final g.f b() {
            g.c cVar = this.h;
            return cVar != null ? cVar.clone().r() : g.f.b_;
        }
    }
}
