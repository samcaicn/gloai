package com.bytedance.sdk.component.a.b.a_.c_;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.component.a.b.aa;
import com.bytedance.sdk.component.a.b.p;
import com.bytedance.sdk.component.a.b.t;
import com.bytedance.sdk.component.a.b.w;
import com.bytedance.sdk.component.a.b.y;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.util.List;

/* compiled from: RealInterceptorChain.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class g implements t.a {
    private final List<t> a;
    private final com.bytedance.sdk.component.a.b.a_.b_.g b;
    private final c c;
    private final com.bytedance.sdk.component.a.b.a_.b_.c d;
    private final int e;
    private final y f;
    private final com.bytedance.sdk.component.a.b.e g;
    private final p h;
    private final int i;
    private final int j;
    private final int k;
    private int l;

    public g(List<t> list, com.bytedance.sdk.component.a.b.a_.b_.g gVar, c cVar, com.bytedance.sdk.component.a.b.a_.b_.c cVar2, int i, y yVar, com.bytedance.sdk.component.a.b.e eVar, p pVar, int i2, int i3, int i4) {
        List<t> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.sdk.component.a.b.e eVar2 = (com.bytedance.sdk.component.a.b.e) ZeusTransformUtils.wrapperContextForParams(eVar, com.bytedance.sdk.component.a.b.e.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = list2;
        this.d = cVar2;
        this.b = gVar;
        this.c = cVar3;
        this.e = i;
        this.f = yVar;
        this.g = eVar2;
        this.h = pVar;
        this.i = i2;
        this.j = i3;
        this.k = i4;
    }

    public com.bytedance.sdk.component.a.b.i e() {
        return this.d;
    }

    @Override // com.bytedance.sdk.component.a.b.t.a
    public int b() {
        return this.i;
    }

    @Override // com.bytedance.sdk.component.a.b.t.a
    public int c() {
        return this.j;
    }

    @Override // com.bytedance.sdk.component.a.b.t.a
    public int d() {
        return this.k;
    }

    public com.bytedance.sdk.component.a.b.a_.b_.g f() {
        return this.b;
    }

    public c g() {
        return this.c;
    }

    @Override // com.bytedance.sdk.component.a.b.t.a
    public com.bytedance.sdk.component.a.b.e call() {
        return this.g;
    }

    public p h() {
        return this.h;
    }

    @Override // com.bytedance.sdk.component.a.b.t.a
    public y a() {
        return this.f;
    }

    @Override // com.bytedance.sdk.component.a.b.t.a
    public aa a(y yVar) throws IOException {
        return a(yVar, this.b, this.c, this.d);
    }

    public aa a(y yVar, com.bytedance.sdk.component.a.b.a_.b_.g gVar, c cVar, com.bytedance.sdk.component.a.b.a_.b_.c cVar2) throws IOException {
        w a;
        c cVar3 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (this.e >= this.a.size()) {
            throw new AssertionError();
        }
        this.l++;
        if (this.c != null && !this.d.a(yVar.a())) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must retain the same host and port");
        }
        if (this.c != null && this.l > 1) {
            throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must call proceed() exactly once");
        }
        g gVar2 = new g(this.a, gVar, cVar3, cVar2, this.e + 1, yVar, this.g, this.h, this.i, this.j, this.k);
        t tVar = (t) ZeusTransformUtils.preCheckCast(this.a.get(this.e), t.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aa aaVar = null;
        try {
            aaVar = tVar.a(gVar2);
        } catch (IOException e) {
            throw e;
        } catch (Exception unused) {
        }
        if (cVar3 != null && this.e + 1 < this.a.size() && gVar2.l != 1) {
            throw new IllegalStateException("network interceptor " + tVar + " must call proceed() exactly once");
        }
        if (aaVar == null) {
            if (cVar2 != null && cVar2.e() != null) {
                a = cVar2.e();
            } else {
                a = w.a("Unknown");
            }
            return new aa.a().a(yVar).a(a).a(0).a("internal error").a();
        }
        if (aaVar.h() != null) {
            return aaVar;
        }
        throw new IllegalStateException("interceptor " + tVar + " returned a response with no body");
    }
}
