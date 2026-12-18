package com.bytedance.android.livesdk.drawsomething.a;

import com.squareup.wire.WireField;
import com.squareup.wire.b;
import com.squareup.wire.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.f;
import java.io.IOException;

/* compiled from: DrawingPoint.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class c extends com.squareup.wire.b<c, a> {
    public static final com.squareup.wire.d<c> a = new b();
    public static final Integer b = 0;
    public static final Integer c = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer d;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer e;

    public c(Integer num, Integer num2, f fVar) {
        super(a, fVar);
        this.d = num;
        this.e = num2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, c.class)) {
            return false;
        }
        c cVar = (c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite");
        return a().equals(cVar.a()) && com.squareup.wire.a_.b.a(this.d, cVar.d) && com.squareup.wire.a_.b.a(this.e, cVar.e);
    }

    public int hashCode() {
        int i = ((com.squareup.wire.b) this).o;
        if (i != 0) {
            return i;
        }
        int hashCode = a().hashCode() * 37;
        Integer num = this.d;
        int hashCode2 = (hashCode + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.e;
        int hashCode3 = hashCode2 + (num2 != null ? num2.hashCode() : 0);
        ((com.squareup.wire.b) this).o = hashCode3;
        return hashCode3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.d != null) {
            sb.append(", x=");
            sb.append(this.d);
        }
        if (this.e != null) {
            sb.append(", y=");
            sb.append(this.e);
        }
        StringBuilder replace = sb.replace(0, 2, "DrawingPoint{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: DrawingPoint.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends b.a<c, a> {
        public Integer a;
        public Integer b;

        public a a(Integer num) {
            this.a = num;
            return this;
        }

        public a b(Integer num) {
            this.b = num;
            return this;
        }

        public c a() {
            return new c(this.a, this.b, super.b());
        }
    }

    /* compiled from: DrawingPoint.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends com.squareup.wire.d<c> {
        public /* synthetic */ int a(Object obj) {
            return a((c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ void a(com.squareup.wire.f fVar, Object obj) throws IOException {
            a(fVar, (c) ZeusTransformUtils.preCheckCast(obj, c.class, "com.byted.broadcast.lite"));
        }

        b() {
            super(com.squareup.wire.a_.c, c.class);
        }

        public int a(c cVar) {
            return (cVar.d != null ? com.squareup.wire.d.d.a(1, cVar.d) : 0) + (cVar.e != null ? com.squareup.wire.d.d.a(2, cVar.e) : 0) + cVar.a().g();
        }

        public void a(com.squareup.wire.f fVar, c cVar) throws IOException {
            if (cVar.d != null) {
                com.squareup.wire.d.d.a(fVar, 1, cVar.d);
            }
            if (cVar.e != null) {
                com.squareup.wire.d.d.a(fVar, 2, cVar.e);
            }
            fVar.a(cVar.a());
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c b(e eVar) throws IOException {
            a aVar = new a();
            long a = eVar.a();
            while (true) {
                int b = eVar.b();
                if (b == -1) {
                    eVar.a(a);
                    return aVar.a();
                }
                if (b == 1) {
                    aVar.a((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                } else if (b == 2) {
                    aVar.b((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                } else {
                    com.squareup.wire.a c = eVar.c();
                    aVar.a(b, c, c.a().b(eVar));
                }
            }
        }
    }
}
