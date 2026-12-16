package com.bytedance.sdk.component.a.b;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RealCall.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class x implements e {
    final v a;
    final com.bytedance.sdk.component.a.b.a.c.j b;
    final y c;
    final boolean d;
    private p e;
    private boolean f;

    private x(v vVar, y yVar, boolean z) {
        this.a = vVar;
        this.c = yVar;
        this.d = z;
        this.b = new com.bytedance.sdk.component.a.b.a.c.j(vVar, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x a(v vVar, y yVar, boolean z) {
        x xVar = new x(vVar, yVar, z);
        xVar.e = vVar.x().a(xVar);
        return xVar;
    }

    @Override // com.bytedance.sdk.component.a.b.e
    public aa a() throws IOException {
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        g();
        this.e.a(this);
        try {
            try {
                this.a.s().a(this);
                aa f = f();
                if (f == null) {
                    throw new IOException("Canceled");
                }
                if (f.c != 0) {
                    return f;
                }
                throw new IOException(f.d);
            } catch (IOException e) {
                this.e.a(this, e);
                throw e;
            }
        } finally {
            this.a.s().b(this);
        }
    }

    private void g() {
        this.b.a(com.bytedance.sdk.component.a.b.a.g.e.b().a("response.body().close()"));
    }

    @Override // com.bytedance.sdk.component.a.b.e
    public void a(f fVar) {
        f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        synchronized (this) {
            if (this.f) {
                throw new IllegalStateException("Already Executed");
            }
            this.f = true;
        }
        g();
        this.e.a(this);
        this.a.s().a(new a(this, fVar2));
    }

    public boolean b() {
        return this.b.a();
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public x clone() {
        return a(this.a, this.c, this.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: RealCall.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a extends com.bytedance.sdk.component.a.b.a.b {
        final /* synthetic */ x a;
        private final f c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x xVar, f fVar) {
            super("OkHttp %s", xVar.e());
            f fVar2 = (f) ZeusTransformUtils.wrapperContextForParams(fVar, f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = xVar;
            this.c = fVar2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public String a() {
            return this.a.c.a().g();
        }

        @Override // com.bytedance.sdk.component.a.b.a.b
        public void b() {
            IOException e;
            aa f;
            boolean z = true;
            try {
                try {
                    f = this.a.f();
                } catch (IOException e2) {
                    e = e2;
                    z = false;
                }
                try {
                    if (this.a.b.a()) {
                        this.c.a(this.a, new IOException("Canceled"));
                    } else {
                        this.c.a(this.a, f);
                    }
                } catch (IOException e3) {
                    e = e3;
                    if (!z) {
                        this.a.e.a(this.a, e);
                        this.c.a(this.a, e);
                    } else {
                        com.bytedance.sdk.component.a.b.a.g.e.b().a(4, "Callback failure for " + this.a.d(), e);
                    }
                }
                if (f.c != 0) {
                } else {
                    throw new IOException(f.d);
                }
            } finally {
                this.a.a.s().b(this);
            }
        }
    }

    String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(b() ? "canceled " : "");
        sb.append(this.d ? "web socket" : "call");
        sb.append(" to ");
        sb.append(e());
        return sb.toString();
    }

    String e() {
        return this.c.a().m();
    }

    aa f() throws IOException {
        ArrayList arrayList = new ArrayList(this.a.v());
        arrayList.add(this.b);
        arrayList.add(new com.bytedance.sdk.component.a.b.a.c.a(this.a.f()));
        arrayList.add(new com.bytedance.sdk.component.a.b.a.a.a(this.a.g()));
        arrayList.add(new com.bytedance.sdk.component.a.b.a.b.a(this.a));
        if (!this.d) {
            arrayList.addAll(this.a.w());
        }
        arrayList.add(new com.bytedance.sdk.component.a.b.a.c.b(this.d));
        return new com.bytedance.sdk.component.a.b.a.c.g(arrayList, null, null, null, 0, this.c, this, this.e, this.a.a(), this.a.b(), this.a.c()).a(this.c);
    }
}
