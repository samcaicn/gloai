package com.squareup.wire;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* compiled from: ProtoAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public abstract class d<E> {
    public static final d<Boolean> c = new d<Boolean>(a.VARINT, Boolean.class) { // from class: com.squareup.wire.d.1
        /* renamed from: a, reason: avoid collision after fix types in other method */
        public int a2(Boolean bool) {
            return 1;
        }

        @Override // com.squareup.wire.d
        public /* synthetic */ int a(Boolean bool) {
            return a2((Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"));
        }

        @Override // com.squareup.wire.d
        public /* synthetic */ void a(f fVar, Boolean bool) throws IOException {
            a2(fVar, (Boolean) ZeusTransformUtils.preCheckCast(bool, Boolean.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(f fVar, Boolean bool) throws IOException {
            fVar.g(bool.booleanValue() ? 1 : 0);
        }

        @Override // com.squareup.wire.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean b(e eVar) throws IOException {
            int f2 = eVar.f();
            if (f2 == 0) {
                return Boolean.FALSE;
            }
            if (f2 == 1) {
                return Boolean.TRUE;
            }
            throw new IOException(String.format("Invalid boolean value 0x%02x", Integer.valueOf(f2)));
        }
    };

    /* renamed from: d, reason: collision with root package name */
    public static final d<Integer> f161d = new d<Integer>(a.VARINT, Integer.class) { // from class: com.squareup.wire.d.7
        @Override // com.squareup.wire.d
        public /* synthetic */ int a(Integer num) {
            return a2((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        @Override // com.squareup.wire.d
        public /* synthetic */ void a(f fVar, Integer num) throws IOException {
            a2(fVar, (Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public int a2(Integer num) {
            return glide.b(num.intValue());
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(f fVar, Integer num) throws IOException {
            fVar.f(num.intValue());
        }

        @Override // com.squareup.wire.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer b(e eVar) throws IOException {
            return Integer.valueOf(eVar.f());
        }
    };

    /* renamed from: e, reason: collision with root package name */
    public static final d<Integer> f162e = new d<Integer>(a.VARINT, Integer.class) { // from class: com.squareup.wire.d.8
        @Override // com.squareup.wire.d
        public /* synthetic */ int a(Integer num) {
            return a2((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        @Override // com.squareup.wire.d
        public /* synthetic */ void a(f fVar, Integer num) throws IOException {
            a2(fVar, (Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public int a2(Integer num) {
            return glide.c(num.intValue());
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(f fVar, Integer num) throws IOException {
            fVar.g(num.intValue());
        }

        @Override // com.squareup.wire.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer b(e eVar) throws IOException {
            return Integer.valueOf(eVar.f());
        }
    };

    /* renamed from: f, reason: collision with root package name */
    public static final d<Integer> f163f = new d<Integer>(a.VARINT, Integer.class) { // from class: com.squareup.wire.d.9
        @Override // com.squareup.wire.d
        public /* synthetic */ int a(Integer num) {
            return a2((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        @Override // com.squareup.wire.d
        public /* synthetic */ void a(f fVar, Integer num) throws IOException {
            a2(fVar, (Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public int a2(Integer num) {
            return glide.c(glide.d(num.intValue()));
        }

        /* renamed from: a, reason: avoid collision after fix types in other method */
        public void a2(f fVar, Integer num) throws IOException {
            fVar.g(glide.d(num.intValue()));
        }

        @Override // com.squareup.wire.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer b(e eVar) throws IOException {
            return Integer.valueOf(glide.e(eVar.f()));
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public static final d<Integer> f164g;
    public static final d<Integer> h;
    public static final d<Long> i;
    public static final d<Long> j;
    public static final d<Long> k;
    public static final d<Long> l;
    public static final d<Long> m;
    public static final d<Float> n;
    public static final d<Double> o;
    public static final d<String> p;
    public static final d<g.f> q;
    final Class<?> a;
    d<List<E>> b;
    private final a r;

    public abstract int a(E e2);

    public abstract void a(f fVar, E e2) throws IOException;

    public abstract E b(e eVar) throws IOException;

    public d(a aVar, Class<?> cls) {
        this.r = aVar;
        this.a = cls;
    }

    public int a(int i2, E e2) {
        int a = a((d<E>) e2);
        if (this.r == a.LENGTH_DELIMITED) {
            a += glide.c(a);
        }
        return a + glide.a(i2);
    }

    public void a(f fVar, int i2, E e2) throws IOException {
        fVar.a(i2, this.r);
        if (this.r == a.LENGTH_DELIMITED) {
            fVar.g(a((d<E>) e2));
        }
        a(fVar, (f) e2);
    }

    public final E a(byte[] bArr) throws IOException {
        c.a(bArr, "bytes == null");
        return a((g.e) new g.c().c(bArr));
    }

    public final E a(g.e eVar) throws IOException {
        g.e eVar2 = (g.e) ZeusTransformUtils.wrapperContextForParams(eVar, g.e.class, "com.byted.broadcast.lite");
        c.a(eVar2, "source == null");
        return b(new e(eVar2));
    }

    public String b(E e2) {
        return e2.toString();
    }

    static {
        d<Integer> dVar = new d<Integer>(a.FIXED32, Integer.class) { // from class: com.squareup.wire.d.10
            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(Integer num) {
                return 4;
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Integer num) {
                return a2((Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Integer num) throws IOException {
                a2(fVar, (Integer) ZeusTransformUtils.preCheckCast(num, Integer.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, Integer num) throws IOException {
                fVar.h(num.intValue());
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Integer b(e eVar) throws IOException {
                return Integer.valueOf(eVar.h());
            }
        };
        f164g = dVar;
        h = dVar;
        i = new d<Long>(a.VARINT, Long.class) { // from class: com.squareup.wire.d.11
            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Long l2) {
                return a2((Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Long l2) throws IOException {
                a2(fVar, (Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(Long l2) {
                return glide.a(l2.longValue());
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, Long l2) throws IOException {
                fVar.d(l2.longValue());
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long b(e eVar) throws IOException {
                return Long.valueOf(eVar.g());
            }
        };
        j = new d<Long>(a.VARINT, Long.class) { // from class: com.squareup.wire.d.12
            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Long l2) {
                return a2((Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Long l2) throws IOException {
                a2(fVar, (Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(Long l2) {
                return glide.a(l2.longValue());
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, Long l2) throws IOException {
                fVar.d(l2.longValue());
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long b(e eVar) throws IOException {
                return Long.valueOf(eVar.g());
            }
        };
        k = new d<Long>(a.VARINT, Long.class) { // from class: com.squareup.wire.d.13
            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Long l2) {
                return a2((Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Long l2) throws IOException {
                a2(fVar, (Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(Long l2) {
                return glide.a(glide.b(l2.longValue()));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, Long l2) throws IOException {
                fVar.d(glide.b(l2.longValue()));
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long b(e eVar) throws IOException {
                return Long.valueOf(glide.c(eVar.g()));
            }
        };
        d<Long> dVar2 = new d<Long>(a.FIXED64, Long.class) { // from class: com.squareup.wire.d.14
            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(Long l2) {
                return 8;
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Long l2) {
                return a2((Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Long l2) throws IOException {
                a2(fVar, (Long) ZeusTransformUtils.preCheckCast(l2, Long.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, Long l2) throws IOException {
                fVar.e(l2.longValue());
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Long b(e eVar) throws IOException {
                return Long.valueOf(eVar.i());
            }
        };
        l = dVar2;
        m = dVar2;
        n = new d<Float>(a.FIXED32, Float.class) { // from class: com.squareup.wire.d.2
            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(Float f2) {
                return 4;
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Float f2) {
                return a2((Float) ZeusTransformUtils.preCheckCast(f2, Float.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Float f2) throws IOException {
                a2(fVar, (Float) ZeusTransformUtils.preCheckCast(f2, Float.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, Float f2) throws IOException {
                fVar.h(Float.floatToIntBits(f2.floatValue()));
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Float b(e eVar) throws IOException {
                return Float.valueOf(Float.intBitsToFloat(eVar.h()));
            }
        };
        o = new d<Double>(a.FIXED64, Double.class) { // from class: com.squareup.wire.d.3
            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(Double d2) {
                return 8;
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Double d2) {
                return a2((Double) ZeusTransformUtils.preCheckCast(d2, Double.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Double d2) throws IOException {
                a2(fVar, (Double) ZeusTransformUtils.preCheckCast(d2, Double.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, Double d2) throws IOException {
                fVar.e(Double.doubleToLongBits(d2.doubleValue()));
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Double b(e eVar) throws IOException {
                return Double.valueOf(Double.longBitsToDouble(eVar.i()));
            }
        };
        p = new d<String>(a.LENGTH_DELIMITED, String.class) { // from class: com.squareup.wire.d.4
            @Override // com.squareup.wire.d
            public /* synthetic */ int a(String str) {
                return a2((String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, String str) throws IOException {
                a2(fVar, (String) ZeusTransformUtils.preCheckCast(str, String.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(String str) {
                return glide.a(str);
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, String str) throws IOException {
                fVar.b(str);
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public String b(e eVar) throws IOException {
                return eVar.e();
            }
        };
        q = new d<g.f>(a.LENGTH_DELIMITED, g.f.class) { // from class: com.squareup.wire.d.5
            @Override // com.squareup.wire.d
            public /* synthetic */ int a(g.f fVar) {
                return a2((g.f) ZeusTransformUtils.preCheckCast(fVar, g.f.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, g.f fVar2) throws IOException {
                a2(fVar, (g.f) ZeusTransformUtils.preCheckCast(fVar2, g.f.class, "com.byted.broadcast.lite"));
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public int a2(g.f fVar) {
                return fVar.g();
            }

            /* renamed from: a, reason: avoid collision after fix types in other method */
            public void a2(f fVar, g.f fVar2) throws IOException {
                fVar.a(fVar2);
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public g.f b(e eVar) throws IOException {
                return eVar.d();
            }
        };
    }

    public final d<List<E>> a() {
        d<List<E>> dVar = this.b;
        if (dVar != null) {
            return dVar;
        }
        d<List<E>> b = b();
        this.b = b;
        return b;
    }

    private d<List<E>> b() {
        return new d<List<E>>(this.r, List.class) { // from class: com.squareup.wire.d.6
            @Override // com.squareup.wire.d
            public /* synthetic */ int a(int i2, Object obj) {
                return a(i2, (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ int a(Object obj) {
                return a((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, int i2, Object obj) throws IOException {
                a(fVar, i2, (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
            }

            @Override // com.squareup.wire.d
            public /* synthetic */ void a(f fVar, Object obj) throws IOException {
                a(fVar, (List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite"));
            }

            public int a(List<E> list) {
                throw new UnsupportedOperationException("Repeated values can only be sized with a tag.");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public int a(int i2, List<E> list) {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                int size = list2.size();
                int i3 = 0;
                for (int i4 = 0; i4 < size; i4++) {
                    i3 += d.this.a(i2, (int) list2.get(i4));
                }
                return i3;
            }

            public void a(f fVar, List<E> list) {
                throw new UnsupportedOperationException("Repeated values can only be encoded with a tag.");
            }

            /* JADX WARN: Multi-variable type inference failed */
            public void a(f fVar, int i2, List<E> list) throws IOException {
                List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
                int size = list2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    d.this.a(fVar, i2, list2.get(i3));
                }
            }

            @Override // com.squareup.wire.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public List<E> b(e eVar) throws IOException {
                return Collections.singletonList(d.this.b(eVar));
            }
        };
    }
}
