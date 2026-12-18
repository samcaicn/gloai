package com.bytedance.android.livesdk.drawsomething.a;

import com.squareup.wire.WireField;
import com.squareup.wire.b;
import com.squareup.wire.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.f;
import java.io.IOException;
import java.util.List;

/* compiled from: DrawingLine.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class b extends com.squareup.wire.b<b, a> {
    public static final com.squareup.wire.d<b> a = new C0093b();
    public static final Long b = 0L;
    public static final Integer c = 0;

    @WireField(adapter = "webcast.sei.DrawingPoint#ADAPTER", label = WireField.a.REPEATED, tag = 1)
    public final List<c> d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long e;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List<c> list, Long l, Integer num, f fVar) {
        super(a, fVar);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.d = com.squareup.wire.a_.b.a("points", list2);
        this.e = l;
        this.f = num;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, b.class)) {
            return false;
        }
        b bVar = (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite");
        return a().equals(bVar.a()) && this.d.equals(bVar.d) && com.squareup.wire.a_.b.a(this.e, bVar.e) && com.squareup.wire.a_.b.a(this.f, bVar.f);
    }

    public int hashCode() {
        int i = ((com.squareup.wire.b) this).o;
        if (i != 0) {
            return i;
        }
        int hashCode = ((a().hashCode() * 37) + this.d.hashCode()) * 37;
        Long l = this.e;
        int hashCode2 = (hashCode + (l != null ? l.hashCode() : 0)) * 37;
        Integer num = this.f;
        int hashCode3 = hashCode2 + (num != null ? num.hashCode() : 0);
        ((com.squareup.wire.b) this).o = hashCode3;
        return hashCode3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.d.isEmpty()) {
            sb.append(", points=");
            sb.append(this.d);
        }
        if (this.e != null) {
            sb.append(", color=");
            sb.append(this.e);
        }
        if (this.f != null) {
            sb.append(", lineWidth=");
            sb.append(this.f);
        }
        StringBuilder replace = sb.replace(0, 2, "DrawingLine{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: DrawingLine.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends b.a<b, a> {
        public List<c> a = com.squareup.wire.a_.b.a();
        public Long b;
        public Integer c;

        public a a(Long l) {
            this.b = l;
            return this;
        }

        public a a(Integer num) {
            this.c = num;
            return this;
        }

        public b a() {
            return new b(this.a, this.b, this.c, super.b());
        }
    }

    /* compiled from: DrawingLine.java */
    /* renamed from: com.bytedance.android.livesdk.drawsomething.a.b$b, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class C0093b extends com.squareup.wire.d<b> {
        public /* synthetic */ int a(Object obj) {
            return a((b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ void a(com.squareup.wire.f fVar, Object obj) throws IOException {
            a(fVar, (b) ZeusTransformUtils.preCheckCast(obj, b.class, "com.byted.broadcast.lite"));
        }

        C0093b() {
            super(com.squareup.wire.a_.c, b.class);
        }

        public int a(b bVar) {
            return c.a.a().a(1, bVar.d) + (bVar.e != null ? com.squareup.wire.d.i.a(2, bVar.e) : 0) + (bVar.f != null ? com.squareup.wire.d.d.a(3, bVar.f) : 0) + bVar.a().g();
        }

        public void a(com.squareup.wire.f fVar, b bVar) throws IOException {
            c.a.a().a(fVar, 1, bVar.d);
            if (bVar.e != null) {
                com.squareup.wire.d.i.a(fVar, 2, bVar.e);
            }
            if (bVar.f != null) {
                com.squareup.wire.d.d.a(fVar, 3, bVar.f);
            }
            fVar.a(bVar.a());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b b(e eVar) throws IOException {
            a aVar = new a();
            long a = eVar.a();
            while (true) {
                int b = eVar.b();
                if (b == -1) {
                    eVar.a(a);
                    return aVar.a();
                }
                if (b == 1) {
                    aVar.a.add(c.a.b(eVar));
                } else if (b == 2) {
                    aVar.a((Long) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.i.b(eVar), Long.class, "com.byted.broadcast.lite"));
                } else if (b == 3) {
                    aVar.a((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                } else {
                    com.squareup.wire.a c = eVar.c();
                    aVar.a(b, c, c.a().b(eVar));
                }
            }
        }
    }
}
