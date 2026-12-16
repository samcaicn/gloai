package com.apm.insight.k;

import android.content.Context;
import com.apm.insight.nativecrash.NativeImpl;
import com.apm.insight.runtime.t;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    private Context f705a;

    private l(Context context) {
        this.f705a = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
    }

    public static void a(Context context) {
        a((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), 0);
    }

    public static void a(Context context, int i) {
        com.apm.insight.runtime.q.b().a(new l((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")), i);
    }

    public static boolean a() {
        return c.a().c() || !com.apm.insight.l.a.b((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.apm.insight.b.g.e();
        } catch (Throwable unused) {
        }
        try {
            if (com.apm.insight.l.a.b(this.f705a)) {
                c.a().a(com.apm.insight.l.p.b(this.f705a));
            } else {
                NativeImpl.i();
            }
            t.a().a(com.apm.insight.g.a().b(), com.apm.insight.entity.b.b());
            if (com.apm.insight.runtime.q.b().a() == null || com.apm.insight.f.a() == null) {
            }
        } catch (Throwable th) {
            try {
                com.apm.insight.l.q.b(th);
            } finally {
                t.a().a(com.apm.insight.g.a().b(), com.apm.insight.entity.b.b());
                if (com.apm.insight.runtime.q.b().a() != null && com.apm.insight.f.a() != null) {
                    com.apm.insight.j.d.a(com.apm.insight.runtime.q.b().a(), this.f705a).a();
                }
            }
        }
    }
}
