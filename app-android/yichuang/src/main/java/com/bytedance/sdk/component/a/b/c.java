package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.net.Api;
import com.bytedance.sdk.component.a.b.a.a.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.List;

/* compiled from: Cache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class c implements Closeable, Flushable {
    final com.bytedance.sdk.component.a.b.a.a.f a;
    final com.bytedance.sdk.component.a.b.a.a.d b;

    void update(aa aaVar, aa aaVar2) {
        d.a aVar;
        b bVar = new b(aaVar2);
        try {
            aVar = ((a) ZeusTransformUtils.preCheckCast(aaVar.h(), a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a.a();
            if (aVar != null) {
                try {
                    bVar.a(aVar);
                    aVar.b();
                } catch (IOException unused) {
                    a(aVar);
                }
            }
        } catch (IOException unused2) {
            aVar = null;
        }
    }

    private void a(d.a aVar) {
        if (aVar != null) {
            try {
                aVar.c();
            } catch (IOException unused) {
            }
        }
    }

    public void delete() throws IOException {
        this.b.delete();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.b.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.b.close();
    }

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static final class b {
        private static final String a = com.bytedance.sdk.component.a.b.a.g.e.b().c() + "-Sent-Millis";
        private static final String b = com.bytedance.sdk.component.a.b.a.g.e.b().c() + "-Received-Millis";
        private final String c;
        private final r d;
        private final String e;
        private final w f;
        private final int g;
        private final String h;
        private final r i;
        private final q j;
        private final long k;
        private final long l;

        b(aa aaVar) {
            this.c = aaVar.a().a().toString();
            this.d = com.bytedance.sdk.component.a.b.a.c.e.b(aaVar);
            this.e = aaVar.a().b();
            this.f = aaVar.b();
            this.g = aaVar.c();
            this.h = aaVar.e();
            this.i = aaVar.g();
            this.j = aaVar.f();
            this.k = aaVar.m();
            this.l = aaVar.n();
        }

        public void a(d.a aVar) throws IOException {
            com.bytedance.sdk.component.a.a.d a2 = com.bytedance.sdk.component.a.a.l.a(aVar.a(0));
            a2.b(this.c).i(10);
            a2.b(this.e).i(10);
            a2.l(this.d.a()).i(10);
            int a3 = this.d.a();
            for (int i = 0; i < a3; i++) {
                a2.b(this.d.a(i)).b(": ").b(this.d.b(i)).i(10);
            }
            a2.b(new com.bytedance.sdk.component.a.b.a.c.k(this.f, this.g, this.h).toString()).i(10);
            a2.l(this.i.a() + 2).i(10);
            int a4 = this.i.a();
            for (int i2 = 0; i2 < a4; i2++) {
                a2.b(this.i.a(i2)).b(": ").b(this.i.b(i2)).i(10);
            }
            a2.b(a).b(": ").l(this.k).i(10);
            a2.b(b).b(": ").l(this.l).i(10);
            if (a()) {
                a2.i(10);
                a2.b(this.j.b().a()).i(10);
                a(a2, this.j.c());
                a(a2, this.j.d());
                a2.b(this.j.a().a()).i(10);
            }
            a2.close();
        }

        private boolean a() {
            return this.c.startsWith(Api.SCHEMA_HTTPS);
        }

        private void a(com.bytedance.sdk.component.a.a.d dVar, List<Certificate> list) throws IOException {
            com.bytedance.sdk.component.a.a.d dVar2 = (com.bytedance.sdk.component.a.a.d) ZeusTransformUtils.wrapperContextForParams(dVar, com.bytedance.sdk.component.a.a.d.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            try {
                dVar2.l(list2.size()).i(10);
                int size = list2.size();
                for (int i = 0; i < size; i++) {
                    dVar2.b(com.bytedance.sdk.component.a.a.f.a(((Certificate) ZeusTransformUtils.preCheckCast(list2.get(i), Certificate.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getEncoded()).b()).i(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }
    }

    /* compiled from: Cache.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class a extends ab {
        final d.c a;
        private final com.bytedance.sdk.component.a.a.e b;
        private final String c;
        private final String d;

        @Override // com.bytedance.sdk.component.a.b.ab
        public u a() {
            String str = this.c;
            if (str != null) {
                return u.a(str);
            }
            return null;
        }

        @Override // com.bytedance.sdk.component.a.b.ab
        public long b() {
            try {
                String str = this.d;
                if (str != null) {
                    return Long.parseLong(str);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.bytedance.sdk.component.a.b.ab
        public com.bytedance.sdk.component.a.a.e c() {
            return this.b;
        }
    }
}
