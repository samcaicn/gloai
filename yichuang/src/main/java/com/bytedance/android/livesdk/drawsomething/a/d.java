package com.bytedance.android.livesdk.drawsomething.a;

import com.squareup.wire.WireField;
import com.squareup.wire.b;
import com.squareup.wire.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.f;
import java.io.IOException;
import java.util.List;

/* compiled from: DrawingSEIData.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class d extends com.squareup.wire.b<d, a> {
    public static final com.squareup.wire.d<d> a = new b();
    public static final Integer b = 0;
    public static final Integer c = 0;
    public static final Integer d = 0;
    public static final Integer e = 0;
    public static final Integer f = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer g;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer h;

    @WireField(adapter = "webcast.sei.DrawingLine#ADAPTER", label = WireField.a.REPEATED, tag = 3)
    public final List<com.bytedance.android.livesdk.drawsomething.a.b> i;

    @WireField(adapter = "webcast.sei.DrawingExtra#ADAPTER", tag = 4)
    public final com.bytedance.android.livesdk.drawsomething.a.a j;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer k;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer l;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Integer num, Integer num2, List<com.bytedance.android.livesdk.drawsomething.a.b> list, com.bytedance.android.livesdk.drawsomething.a.a aVar, Integer num3, Integer num4, Integer num5, f fVar) {
        super(a, fVar);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        this.g = num;
        this.h = num2;
        this.i = com.squareup.wire.a_.b.a("lines", list2);
        this.j = aVar;
        this.k = num3;
        this.l = num4;
        this.m = num5;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, d.class)) {
            return false;
        }
        d dVar = (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite");
        return a().equals(dVar.a()) && com.squareup.wire.a_.b.a(this.g, dVar.g) && com.squareup.wire.a_.b.a(this.h, dVar.h) && this.i.equals(dVar.i) && com.squareup.wire.a_.b.a(this.j, dVar.j) && com.squareup.wire.a_.b.a(this.k, dVar.k) && com.squareup.wire.a_.b.a(this.l, dVar.l) && com.squareup.wire.a_.b.a(this.m, dVar.m);
    }

    public int hashCode() {
        int i = ((com.squareup.wire.b) this).o;
        if (i != 0) {
            return i;
        }
        int hashCode = a().hashCode() * 37;
        Integer num = this.g;
        int hashCode2 = (hashCode + (num != null ? num.hashCode() : 0)) * 37;
        Integer num2 = this.h;
        int hashCode3 = (((hashCode2 + (num2 != null ? num2.hashCode() : 0)) * 37) + this.i.hashCode()) * 37;
        com.bytedance.android.livesdk.drawsomething.a.a aVar = this.j;
        int hashCode4 = (hashCode3 + (aVar != null ? aVar.hashCode() : 0)) * 37;
        Integer num3 = this.k;
        int hashCode5 = (hashCode4 + (num3 != null ? num3.hashCode() : 0)) * 37;
        Integer num4 = this.l;
        int hashCode6 = (hashCode5 + (num4 != null ? num4.hashCode() : 0)) * 37;
        Integer num5 = this.m;
        int hashCode7 = hashCode6 + (num5 != null ? num5.hashCode() : 0);
        ((com.squareup.wire.b) this).o = hashCode7;
        return hashCode7;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.g != null) {
            sb.append(", state=");
            sb.append(this.g);
        }
        if (this.h != null) {
            sb.append(", time=");
            sb.append(this.h);
        }
        if (!this.i.isEmpty()) {
            sb.append(", lines=");
            sb.append(this.i);
        }
        if (this.j != null) {
            sb.append(", extra=");
            sb.append(this.j);
        }
        if (this.k != null) {
            sb.append(", duration=");
            sb.append(this.k);
        }
        if (this.l != null) {
            sb.append(", canvasWidth=");
            sb.append(this.l);
        }
        if (this.m != null) {
            sb.append(", canvasHeight=");
            sb.append(this.m);
        }
        StringBuilder replace = sb.replace(0, 2, "DrawingSEIData{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: DrawingSEIData.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class a extends b.a<d, a> {
        public Integer a;
        public Integer b;
        public List<com.bytedance.android.livesdk.drawsomething.a.b> c = com.squareup.wire.a_.b.a();
        public com.bytedance.android.livesdk.drawsomething.a.a d;
        public Integer e;
        public Integer f;
        public Integer g;

        public a a(Integer num) {
            this.a = num;
            return this;
        }

        public a b(Integer num) {
            this.b = num;
            return this;
        }

        public a a(com.bytedance.android.livesdk.drawsomething.a.a aVar) {
            this.d = aVar;
            return this;
        }

        public a c(Integer num) {
            this.e = num;
            return this;
        }

        public a d(Integer num) {
            this.f = num;
            return this;
        }

        public a e(Integer num) {
            this.g = num;
            return this;
        }

        public d a() {
            return new d(this.a, this.b, this.c, this.d, this.e, this.f, this.g, super.b());
        }
    }

    /* compiled from: DrawingSEIData.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends com.squareup.wire.d<d> {
        public /* synthetic */ int a(Object obj) {
            return a((d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ void a(com.squareup.wire.f fVar, Object obj) throws IOException {
            a(fVar, (d) ZeusTransformUtils.preCheckCast(obj, d.class, "com.byted.broadcast.lite"));
        }

        b() {
            super(com.squareup.wire.a_.c, d.class);
        }

        public int a(d dVar) {
            return (dVar.g != null ? com.squareup.wire.d.d.a(1, dVar.g) : 0) + (dVar.h != null ? com.squareup.wire.d.d.a(2, dVar.h) : 0) + com.bytedance.android.livesdk.drawsomething.a.b.a.a().a(3, dVar.i) + (dVar.j != null ? com.bytedance.android.livesdk.drawsomething.a.a.a.a(4, dVar.j) : 0) + (dVar.k != null ? com.squareup.wire.d.d.a(5, dVar.k) : 0) + (dVar.l != null ? com.squareup.wire.d.d.a(6, dVar.l) : 0) + (dVar.m != null ? com.squareup.wire.d.d.a(7, dVar.m) : 0) + dVar.a().g();
        }

        public void a(com.squareup.wire.f fVar, d dVar) throws IOException {
            if (dVar.g != null) {
                com.squareup.wire.d.d.a(fVar, 1, dVar.g);
            }
            if (dVar.h != null) {
                com.squareup.wire.d.d.a(fVar, 2, dVar.h);
            }
            com.bytedance.android.livesdk.drawsomething.a.b.a.a().a(fVar, 3, dVar.i);
            if (dVar.j != null) {
                com.bytedance.android.livesdk.drawsomething.a.a.a.a(fVar, 4, dVar.j);
            }
            if (dVar.k != null) {
                com.squareup.wire.d.d.a(fVar, 5, dVar.k);
            }
            if (dVar.l != null) {
                com.squareup.wire.d.d.a(fVar, 6, dVar.l);
            }
            if (dVar.m != null) {
                com.squareup.wire.d.d.a(fVar, 7, dVar.m);
            }
            fVar.a(dVar.a());
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d b(e eVar) throws IOException {
            a aVar = new a();
            long a = eVar.a();
            while (true) {
                int b = eVar.b();
                if (b != -1) {
                    switch (b) {
                        case 1:
                            aVar.a((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                            break;
                        case 2:
                            aVar.b((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                            break;
                        case 3:
                            aVar.c.add(com.bytedance.android.livesdk.drawsomething.a.b.a.b(eVar));
                            break;
                        case 4:
                            aVar.a((com.bytedance.android.livesdk.drawsomething.a.a) ZeusTransformUtils.preCheckCast(com.bytedance.android.livesdk.drawsomething.a.a.a.b(eVar), com.bytedance.android.livesdk.drawsomething.a.a.class, "com.byted.broadcast.lite"));
                            break;
                        case 5:
                            aVar.c((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                            break;
                        case 6:
                            aVar.d((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                            break;
                        case 7:
                            aVar.e((Integer) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.d.b(eVar), Integer.class, "com.byted.broadcast.lite"));
                            break;
                        default:
                            com.squareup.wire.a c = eVar.c();
                            aVar.a(b, c, c.a().b(eVar));
                            break;
                    }
                } else {
                    eVar.a(a);
                    return aVar.a();
                }
            }
        }
    }
}
