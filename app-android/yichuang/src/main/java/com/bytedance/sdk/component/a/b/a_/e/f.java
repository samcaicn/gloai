package com.bytedance.sdk.component.a.b.a_.e;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.sdk.component.a.a.r;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.ab;
import com.bytedance.sdk.component.a.b.r;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.v;
import com.bytedance.sdk.component.a.b.w;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: Http2Codec.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class f implements com.bytedance.sdk.component.a.b.a_.c_.c {
    private static final com.bytedance.sdk.component.a.a.f b;
    private static final com.bytedance.sdk.component.a.a.f c;
    private static final com.bytedance.sdk.component.a.a.f d;
    private static final com.bytedance.sdk.component.a.a.f e;
    private static final com.bytedance.sdk.component.a.a.f f;
    private static final com.bytedance.sdk.component.a.a.f g;
    private static final com.bytedance.sdk.component.a.a.f h;
    private static final com.bytedance.sdk.component.a.a.f i;
    private static final List<com.bytedance.sdk.component.a.a.f> j;
    private static final List<com.bytedance.sdk.component.a.a.f> k;
    final com.bytedance.sdk.component.a.b.a_.b_.g a;
    private final v l;
    private final t.a m;
    private final g n;
    private i o;

    static {
        com.bytedance.sdk.component.a.a.f a2 = com.bytedance.sdk.component.a.a.f.a("connection");
        b = a2;
        com.bytedance.sdk.component.a.a.f a3 = com.bytedance.sdk.component.a.a.f.a("host");
        c = a3;
        com.bytedance.sdk.component.a.a.f a4 = com.bytedance.sdk.component.a.a.f.a("keep-alive");
        d = a4;
        com.bytedance.sdk.component.a.a.f a5 = com.bytedance.sdk.component.a.a.f.a("proxy-connection");
        e = a5;
        com.bytedance.sdk.component.a.a.f a6 = com.bytedance.sdk.component.a.a.f.a("transfer-encoding");
        f = a6;
        com.bytedance.sdk.component.a.a.f a7 = com.bytedance.sdk.component.a.a.f.a("te");
        g = a7;
        com.bytedance.sdk.component.a.a.f a8 = com.bytedance.sdk.component.a.a.f.a("encoding");
        h = a8;
        com.bytedance.sdk.component.a.a.f a9 = com.bytedance.sdk.component.a.a.f.a("upgrade");
        i = a9;
        j = com.bytedance.sdk.component.a.b.a_.c_.a(a2, a3, a4, a5, a7, a6, a8, a9, c.c, c.d, c.e, c.f);
        k = com.bytedance.sdk.component.a.b.a_.c_.a(a2, a3, a4, a5, a7, a6, a8, a9);
    }

    public f(v vVar, t.a aVar, com.bytedance.sdk.component.a.b.a_.b_.g gVar, g gVar2) {
        t.a aVar2 = (t.a) ZeusTransformUtils.wrapperContextForParams(aVar, t.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.l = vVar;
        this.m = aVar2;
        this.a = gVar;
        this.n = gVar2;
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public r a(y yVar, long j2) {
        return this.o.h();
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public void a(y yVar) throws IOException {
        if (this.o != null) {
            return;
        }
        i a2 = this.n.a(b(yVar), yVar.d() != null);
        this.o = a2;
        a2.e().a(this.m.c(), TimeUnit.MILLISECONDS);
        this.o.f().a(this.m.d(), TimeUnit.MILLISECONDS);
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public void a() throws IOException {
        this.n.b();
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public void b() throws IOException {
        this.o.h().close();
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public aa.a a(boolean z) throws IOException {
        aa.a a2 = a(this.o.d());
        if (z && com.bytedance.sdk.component.a.b.a_.a_.a.a(a2) == 100) {
            return null;
        }
        return a2;
    }

    public static List<c> b(y yVar) {
        com.bytedance.sdk.component.a.b.r c2 = yVar.c();
        ArrayList arrayList = new ArrayList(c2.a() + 4);
        arrayList.add(new c(c.c, yVar.b()));
        arrayList.add(new c(c.d, com.bytedance.sdk.component.a.b.a_.c_.i.a(yVar.a())));
        String a2 = yVar.a("Host");
        if (a2 != null) {
            arrayList.add(new c(c.f, a2));
        }
        arrayList.add(new c(c.e, yVar.a().c()));
        int a3 = c2.a();
        for (int i2 = 0; i2 < a3; i2++) {
            com.bytedance.sdk.component.a.a.f a4 = com.bytedance.sdk.component.a.a.f.a(c2.a(i2).toLowerCase(Locale.US));
            if (!j.contains(a4)) {
                arrayList.add(new c(a4, c2.b(i2)));
            }
        }
        return arrayList;
    }

    public static aa.a a(List<c> list) throws IOException {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        r.a aVar = new r.a();
        int size = list2.size();
        com.bytedance.sdk.component.a.b.a_.c_.k kVar = null;
        for (int i2 = 0; i2 < size; i2++) {
            c cVar = (c) ZeusTransformUtils.preCheckCast(list2.get(i2), c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (cVar == null) {
                if (kVar != null && kVar.b == 100) {
                    aVar = new r.a();
                    kVar = null;
                }
            } else {
                com.bytedance.sdk.component.a.a.f fVar = cVar.g;
                String a2 = cVar.h.a();
                if (fVar.equals(c.b)) {
                    kVar = com.bytedance.sdk.component.a.b.a_.c_.k.a("HTTP/1.1 " + a2);
                } else if (!k.contains(fVar)) {
                    com.bytedance.sdk.component.a.b.a_.a_.a.a(aVar, fVar.a(), a2);
                }
            }
        }
        if (kVar == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        return new aa.a().a(w.HTTP_2).a(kVar.b).a(kVar.c).a(aVar.a());
    }

    @Override // com.bytedance.sdk.component.a.b.a_.c_.c
    public ab a(aa aaVar) throws IOException {
        this.a.c.f(this.a.b);
        return new com.bytedance.sdk.component.a.b.a_.c_.h(aaVar.a(UrlUtils.CONTENT_TYPE), com.bytedance.sdk.component.a.b.a_.c_.e.a(aaVar), com.bytedance.sdk.component.a.a.l.a(new a(this, this.o.g())));
    }

    /* compiled from: Http2Codec.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    class a extends com.bytedance.sdk.component.a.a.h {
        boolean a;
        long b;
        final /* synthetic */ f c;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        a(com.bytedance.sdk.component.a.b.a_.e.f r3, com.bytedance.sdk.component.a.a.s r4) {
            /*
                r2 = this;
                java.lang.Class<com.bytedance.sdk.component.a.a.s> r0 = com.bytedance.sdk.component.a.a.s.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                com.bytedance.sdk.component.a.a.s r4 = (com.bytedance.sdk.component.a.a.s) r4
                r2.c = r3
                r2.<init>(r4)
                r3 = 0
                r2.a = r3
                r3 = 0
                r2.b = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.a.b.a_.e.f.a_.<init>(com.bytedance.sdk.component.a.b.a_.e.f, com.bytedance.sdk.component.a.a.s):void");
        }

        @Override // com.bytedance.sdk.component.a.a.h, com.bytedance.sdk.component.a.a.s
        public long a(com.bytedance.sdk.component.a.a.c cVar, long j) throws IOException {
            try {
                long a = b().a(cVar, j);
                if (a > 0) {
                    this.b += a;
                }
                return a;
            } catch (IOException e) {
                a(e);
                throw e;
            }
        }

        @Override // com.bytedance.sdk.component.a.a.h, com.bytedance.sdk.component.a.a.s, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            a(null);
        }

        private void a(IOException iOException) {
            if (this.a) {
                return;
            }
            this.a = true;
            this.c.a.a(false, (com.bytedance.sdk.component.a.b.a_.c_.c) this.c, this.b, iOException);
        }
    }
}
