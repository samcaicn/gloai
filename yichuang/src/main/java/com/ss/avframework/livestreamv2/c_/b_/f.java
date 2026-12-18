package com.ss.avframework.livestreamv2.c_.b_;

import android.content.Context;
import com.ss.avframework.livestreamv2.c_.b_.e_.a;
import com.ss.avframework.livestreamv2.c_.j;
import com.ss.avframework.livestreamv2.sdkparams.o;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONObject;

/* compiled from: InteractEngineBuilder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f {
    public String a;
    public String b;
    public a.g c;

    /* renamed from: d, reason: collision with root package name */
    public Context f623d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference<com.ss.avframework.livestreamv2.c_.j> f624e;

    /* renamed from: f, reason: collision with root package name */
    public int f625f;

    /* renamed from: g, reason: collision with root package name */
    public int f626g;
    public boolean h = false;
    public o i;
    public JSONObject j;

    public f(com.ss.avframework.livestreamv2.c_.j jVar) {
        this.f624e = new WeakReference<>(null);
        this.f625f = 2;
        this.f626g = 44100;
        this.i = jVar.q().B();
        j.a q = jVar.q();
        this.f624e = new WeakReference<>(jVar);
        this.f623d = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(q.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
        this.f625f = q.al();
        this.f626g = q.ak();
        this.j = q.aU();
        this.a = jVar.q().aW();
        List<String> o = jVar.o();
        if (o == null || o.size() < 1) {
            return;
        }
        this.b = (String) ZeusTransformUtils.preCheckCast(o.get(0), String.class, "com.byted.broadcast.lite");
    }

    public com.ss.avframework.livestreamv2.c_.j a() {
        return (com.ss.avframework.livestreamv2.c_.j) ZeusTransformUtils.preCheckCast(this.f624e.get(), com.ss.avframework.livestreamv2.c_.j.class, "com.byted.broadcast.lite");
    }

    public f a(a.g gVar) {
        this.c = gVar;
        return this;
    }

    public a.g b() {
        return this.c;
    }

    public boolean c() {
        return this.h;
    }

    public f a(boolean z) {
        this.h = z;
        return this;
    }

    public JSONObject d() {
        return this.j;
    }

    public Context getContext() {
        return this.f623d;
    }

    public int e() {
        return this.f625f;
    }

    public int f() {
        return this.f626g;
    }

    public o g() {
        return this.i;
    }
}
