package com.squareup.wire;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okio.ByteString;
import p.k;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class ProtoAdapter<E> {
    public static final ProtoAdapter<Integer> d;
    public static final ProtoAdapter<Integer> e;
    public static final ProtoAdapter<Long> f;
    public static final ProtoAdapter<Long> g;
    public static final ProtoAdapter<Float> h;
    public static final ProtoAdapter<String> i;
    public static final ProtoAdapter<ByteString> j;
    public final FieldEncoding a;
    public final Class<?> b;
    public ProtoAdapter<List<E>> c;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class EnumConstantNotFoundException extends IllegalArgumentException {
        public final int value;

        public EnumConstantNotFoundException(int i, Class<?> cls) {
            super("Unknown enum tag " + i + " for " + cls.getCanonicalName());
            this.value = i;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class a extends ProtoAdapter<Float> {
        public a(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Float c(glide.x_.a.c cVar) {
            return Float.valueOf(Float.intBitsToFloat(cVar.i()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, Float f) {
            dVar.h(Float.floatToIntBits(glide.floatValue()));
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Float f) {
            return 4;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class b extends ProtoAdapter<String> {
        public b(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public String c(glide.x_.a.c cVar) {
            return cVar.k();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, String str) {
            dVar.k(str);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(String str) {
            return glide.x_.a.d.d(str);
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class c extends ProtoAdapter<ByteString> {
        public c(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public ByteString c(glide.x_.a.c cVar) {
            return cVar.h();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, ByteString byteString) {
            dVar.g(byteString);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(ByteString byteString) {
            return byteString.size();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class d extends ProtoAdapter<List<E>> {
        public d(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void g(glide.x_.a.d dVar, Object obj) {
            s(dVar, (List) obj);
            throw null;
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int l(Object obj) {
            u((List) obj);
            throw null;
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public List<E> c(glide.x_.a.c cVar) {
            return Collections.singletonList(ProtoAdapter.this.c(cVar));
        }

        public void s(glide.x_.a.d dVar, List<E> list) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public void k(glide.x_.a.d dVar, int i, List<E> list) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ProtoAdapter.this.k(dVar, i, list.get(i2));
            }
        }

        public int u(List<E> list) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public int m(int i, List<E> list) {
            int size = list.size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                i2 += ProtoAdapter.this.m(i, list.get(i3));
            }
            return i2;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class e extends ProtoAdapter<Integer> {
        public e(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Integer c(glide.x_.a.c cVar) {
            return Integer.valueOf(cVar.l());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, Integer num) {
            dVar.j(num.intValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Integer num) {
            return glide.x_.a.d.a(num.intValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class f extends ProtoAdapter<Integer> {
        public f(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Integer c(glide.x_.a.c cVar) {
            return Integer.valueOf(cVar.i());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, Integer num) {
            dVar.h(num.intValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Integer num) {
            return 4;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class g extends ProtoAdapter<Long> {
        public g(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Long c(glide.x_.a.c cVar) {
            return Long.valueOf(cVar.m());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, Long l) {
            dVar.n(l.longValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Long l) {
            return glide.x_.a.d.f(l.longValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public class h extends ProtoAdapter<Long> {
        public h(FieldEncoding fieldEncoding, Class cls) {
            super(fieldEncoding, cls);
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Long c(glide.x_.a.c cVar) {
            return Long.valueOf(cVar.j());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, Long l) {
            dVar.i(l.longValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Long l) {
            return 8;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class i<K, V> extends ProtoAdapter<Map.Entry<K, V>> {
        public final ProtoAdapter<K> k;
        public final ProtoAdapter<V> l;

        public i(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.k = protoAdapter;
            this.l = protoAdapter2;
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ Object c(glide.x_.a.c cVar) {
            r(cVar);
            throw null;
        }

        public Map.Entry<K, V> r(glide.x_.a.c cVar) {
            throw new UnsupportedOperationException();
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void g(glide.x_.a.d dVar, Map.Entry<K, V> entry) {
            this.k.k(dVar, 1, entry.getKey());
            this.l.k(dVar, 2, entry.getValue());
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public int l(Map.Entry<K, V> entry) {
            return this.k.m(1, entry.getKey()) + this.l.m(2, entry.getValue());
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static final class j<K, V> extends ProtoAdapter<Map<K, V>> {
        public final i<K, V> k;

        public j(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
            super(FieldEncoding.LENGTH_DELIMITED, null);
            this.k = new i<>(protoAdapter, protoAdapter2);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ void g(glide.x_.a.d dVar, Object obj) {
            s(dVar, (Map) obj);
            throw null;
        }

        @Override // com.squareup.wire.ProtoAdapter
        public /* bridge */ /* synthetic */ int l(Object obj) {
            u((Map) obj);
            throw null;
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public Map<K, V> c(glide.x_.a.c cVar) {
            long c = cVar.c();
            K k = null;
            V v = null;
            while (true) {
                int f = cVar.f();
                if (f == -1) {
                    break;
                }
                if (f == 1) {
                    k = this.k.k.c(cVar);
                } else if (f == 2) {
                    v = this.k.l.c(cVar);
                }
            }
            cVar.d(c);
            if (k == null) {
                throw new IllegalStateException("Map entry with null key");
            }
            if (v != null) {
                return Collections.singletonMap(k, v);
            }
            throw new IllegalStateException("Map entry with null value");
        }

        public void s(glide.x_.a.d dVar, Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public void k(glide.x_.a.d dVar, int i, Map<K, V> map) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                this.k.k(dVar, i, it.next());
            }
        }

        public int u(Map<K, V> map) {
            throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
        }

        @Override // com.squareup.wire.ProtoAdapter
        /* renamed from: v, reason: merged with bridge method [inline-methods] */
        public int m(int i, Map<K, V> map) {
            Iterator<Map.Entry<K, V>> it = map.entrySet().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                i2 += this.k.m(i, it.next());
            }
            return i2;
        }
    }

    static {
        FieldEncoding fieldEncoding = FieldEncoding.VARINT;
        d = new e(fieldEncoding, Integer.class);
        FieldEncoding fieldEncoding2 = FieldEncoding.FIXED32;
        e = new f(fieldEncoding2, Integer.class);
        f = new g(fieldEncoding, Long.class);
        g = new h(FieldEncoding.FIXED64, Long.class);
        h = new a(fieldEncoding2, Float.class);
        FieldEncoding fieldEncoding3 = FieldEncoding.LENGTH_DELIMITED;
        i = new b(fieldEncoding3, String.class);
        j = new c(fieldEncoding3, ByteString.class);
    }

    public ProtoAdapter(FieldEncoding fieldEncoding, Class<?> cls) {
        this.a = fieldEncoding;
        this.b = cls;
    }

    public static <M> ProtoAdapter<M> n(Class<M> cls) {
        try {
            return (ProtoAdapter) cls.getField("ADAPTER").get(null);
        } catch (IllegalAccessException | NoSuchFieldException e2) {
            throw new IllegalArgumentException("failed to access " + cls.getName() + "#ADAPTER", e2);
        }
    }

    public static <E extends glide.x_.a.f> glide.x_.a.e<E> o(Class<E> cls) {
        return new glide.x_.a.e<>(cls);
    }

    public static <K, V> ProtoAdapter<Map<K, V>> p(ProtoAdapter<K> protoAdapter, ProtoAdapter<V> protoAdapter2) {
        return new j(protoAdapter, protoAdapter2);
    }

    public final ProtoAdapter<List<E>> a() {
        ProtoAdapter<List<E>> protoAdapter = this.c;
        if (protoAdapter != null) {
            return protoAdapter;
        }
        ProtoAdapter<List<E>> b2 = b();
        this.c = b2;
        return b2;
    }

    public final ProtoAdapter<List<E>> b() {
        return new d(this.a, List.class);
    }

    public abstract E c(glide.x_.a.c cVar);

    public final E d(InputStream inputStream) {
        glide.x_.a.b.a(inputStream, "stream == null");
        return e(k.d(k.k(inputStream)));
    }

    public final E e(p.e eVar) {
        glide.x_.a.b.a(eVar, "source == null");
        return c(new glide.x_.a.c(eVar));
    }

    public final E f(byte[] bArr) {
        glide.x_.a.b.a(bArr, "bytes == null");
        p.c cVar = new p.c();
        cVar.j0(bArr);
        return e(cVar);
    }

    public abstract void g(glide.x_.a.d dVar, E e2);

    public final void h(OutputStream outputStream, E e2) {
        glide.x_.a.b.a(e2, "value == null");
        glide.x_.a.b.a(outputStream, "stream == null");
        p.d c2 = k.c(k.g(outputStream));
        i(c2, e2);
        c2.i();
    }

    public final void i(p.d dVar, E e2) {
        glide.x_.a.b.a(e2, "value == null");
        glide.x_.a.b.a(dVar, "sink == null");
        g(new glide.x_.a.d(dVar), e2);
    }

    public final byte[] j(E e2) {
        glide.x_.a.b.a(e2, "value == null");
        p.c cVar = new p.c();
        try {
            i(cVar, e2);
            return cVar.X();
        } catch (IOException e3) {
            throw new AssertionError(e3);
        }
    }

    public void k(glide.x_.a.d dVar, int i2, E e2) {
        if (e2 == null) {
            return;
        }
        dVar.l(i2, this.a);
        if (this.a == FieldEncoding.LENGTH_DELIMITED) {
            dVar.m(l(e2));
        }
        g(dVar, e2);
    }

    public abstract int l(E e2);

    public int m(int i2, E e2) {
        if (e2 == null) {
            return 0;
        }
        int l = l(e2);
        if (this.a == FieldEncoding.LENGTH_DELIMITED) {
            l += glide.x_.a.d.e(l);
        }
        return l + glide.x_.a.d.c(i2);
    }

    public String q(E e2) {
        return e2.toString();
    }
}
