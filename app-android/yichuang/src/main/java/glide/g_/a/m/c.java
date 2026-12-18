package glide.g_.a.m;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import glide.g_.a.j.k.g;
import glide.g_.a.j.k.q;
import glide.g_.a.p.h;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: LoadPathCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {

    /* renamed from: c, reason: collision with root package name */
    public static final q<?, ?, ?> f1266c = new q<>(Object.class, Object.class, Object.class, Collections.singletonList(new g(Object.class, Object.class, Object.class, Collections.emptyList(), new glide.g_.a.j.m.i.g(), null)), null);
    public final ArrayMap<h, q<?, ?, ?>> a = new ArrayMap<>();
    public final AtomicReference<h> b = new AtomicReference<>();

    @Nullable
    public <Data, TResource, Transcode> q<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        q<Data, TResource, Transcode> qVar;
        h b = b(cls, cls2, cls3);
        synchronized (this.a) {
            qVar = (q) this.a.get(b);
        }
        this.b.set(b);
        return qVar;
    }

    public final h b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        h andSet = this.b.getAndSet(null);
        if (andSet == null) {
            andSet = new h();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public boolean c(@Nullable q<?, ?, ?> qVar) {
        return f1266c.equals(qVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, @Nullable q<?, ?, ?> qVar) {
        synchronized (this.a) {
            ArrayMap<h, q<?, ?, ?>> arrayMap = this.a;
            h hVar = new h(cls, cls2, cls3);
            if (qVar == null) {
                qVar = f1266c;
            }
            arrayMap.put(hVar, qVar);
        }
    }
}
