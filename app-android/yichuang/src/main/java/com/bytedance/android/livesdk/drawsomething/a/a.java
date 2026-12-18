package com.bytedance.android.livesdk.drawsomething.a;

import com.squareup.wire.WireField;
import com.squareup.wire.b;
import com.squareup.wire.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import g.f;
import java.io.IOException;

/* compiled from: DrawingExtra.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public final class a extends com.squareup.wire.b<a, C0092a> {
    public static final com.squareup.wire.d<a> a = new b();

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String b;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String c;

    public a(String str, String str2, f fVar) {
        super(a, fVar);
        this.b = str;
        this.c = str2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ZeusTransformUtils.instanceOf(obj, a.class)) {
            return false;
        }
        a aVar = (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite");
        return a().equals(aVar.a()) && com.squareup.wire.a_.b.a(this.b, aVar.b) && com.squareup.wire.a_.b.a(this.c, aVar.c);
    }

    public int hashCode() {
        int i = ((com.squareup.wire.b) this).o;
        if (i != 0) {
            return i;
        }
        int hashCode = a().hashCode() * 37;
        String str = this.b;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 37;
        String str2 = this.c;
        int hashCode3 = hashCode2 + (str2 != null ? str2.hashCode() : 0);
        ((com.squareup.wire.b) this).o = hashCode3;
        return hashCode3;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.b != null) {
            sb.append(", hint=");
            sb.append(this.b);
        }
        if (this.c != null) {
            sb.append(", answer=");
            sb.append(this.c);
        }
        StringBuilder replace = sb.replace(0, 2, "DrawingExtra{");
        replace.append('}');
        return replace.toString();
    }

    /* compiled from: DrawingExtra.java */
    /* renamed from: com.bytedance.android.livesdk.drawsomething.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    public static final class C0092a extends b.a<a, C0092a> {
        public String a;
        public String b;

        public C0092a a(String str) {
            this.a = str;
            return this;
        }

        public C0092a b(String str) {
            this.b = str;
            return this;
        }

        public a a() {
            return new a(this.a, this.b, super.b());
        }
    }

    /* compiled from: DrawingExtra.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
    private static final class b extends com.squareup.wire.d<a> {
        public /* synthetic */ int a(Object obj) {
            return a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
        }

        public /* synthetic */ void a(com.squareup.wire.f fVar, Object obj) throws IOException {
            a(fVar, (a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"));
        }

        b() {
            super(com.squareup.wire.a_.c, a.class);
        }

        public int a(a aVar) {
            return (aVar.b != null ? com.squareup.wire.d.p.a(1, aVar.b) : 0) + (aVar.c != null ? com.squareup.wire.d.p.a(2, aVar.c) : 0) + aVar.a().g();
        }

        public void a(com.squareup.wire.f fVar, a aVar) throws IOException {
            if (aVar.b != null) {
                com.squareup.wire.d.p.a(fVar, 1, aVar.b);
            }
            if (aVar.c != null) {
                com.squareup.wire.d.p.a(fVar, 2, aVar.c);
            }
            fVar.a(aVar.a());
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public a b(e eVar) throws IOException {
            C0092a c0092a = new C0092a();
            long a = eVar.a();
            while (true) {
                int b = eVar.b();
                if (b == -1) {
                    eVar.a(a);
                    return c0092a.a();
                }
                if (b == 1) {
                    c0092a.a((String) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.p.b(eVar), String.class, "com.byted.broadcast.lite"));
                } else if (b == 2) {
                    c0092a.b((String) ZeusTransformUtils.preCheckCast(com.squareup.wire.d.p.b(eVar), String.class, "com.byted.broadcast.lite"));
                } else {
                    com.squareup.wire.a c = eVar.c();
                    c0092a.a(b, c, c.a().b(eVar));
                }
            }
        }
    }
}
