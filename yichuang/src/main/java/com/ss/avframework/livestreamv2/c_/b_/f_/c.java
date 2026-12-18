package com.ss.avframework.livestreamv2.c_.b_.f_;

import android.content.Context;
import com.ss.avframework.livestreamv2.c_.b_.f_.e;
import com.ss.avframework.livestreamv2.c_.b_.f_.g;
import com.ss.avframework.livestreamv2.c_.b_.f_.h;
import com.ss.avframework.livestreamv2.c_.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* compiled from: InteractStaticsImpl.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class c implements a {
    private e a;
    private h b;
    private g c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f643d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f644e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f645f;

    public c(Context context, com.ss.avframework.livestreamv2.c_.b_.e_.b bVar) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        this.f643d = bVar.H();
        boolean I = bVar.I();
        this.f644e = I;
        boolean J = bVar.J();
        this.f645f = J;
        this.a = new e();
        if (I) {
            this.b = new h();
        }
        if (J) {
            this.c = new g(context2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.a
    public e.a a(j jVar) {
        e eVar = this.a;
        if (eVar != null) {
            return eVar.a(jVar);
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.a
    public g.a b() {
        g gVar = this.c;
        if (gVar != null) {
            return gVar.b();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.a
    public Map<String, h.a> a() {
        h hVar = this.b;
        if (hVar != null) {
            return hVar.a();
        }
        return null;
    }

    private d f() {
        if (this.f643d) {
            return this.a.a();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.a
    public void c() {
        d f2 = f();
        if (f2 != null) {
            f2.a();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.a
    public void d() {
        d f2 = f();
        if (f2 != null) {
            f2.b();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.a
    public void e() {
        d f2 = f();
        if (f2 != null) {
            f2.c();
        }
    }

    @Override // com.ss.avframework.livestreamv2.c_.b_.f_.a
    public void a(long[] jArr) {
        d f2 = f();
        if (f2 != null) {
            jArr[0] = f2.c;
            jArr[1] = f2.f648f;
        }
    }
}
