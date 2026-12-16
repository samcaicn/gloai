package com.apm.insight.b;

import android.content.Context;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static volatile g f550a;

    /* renamed from: c, reason: collision with root package name */
    private static h f551c;

    /* renamed from: b, reason: collision with root package name */
    private final b f552b;

    private g(Context context) {
        this.f552b = new b((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        if (com.apm.insight.g.s()) {
            h hVar = new h(0);
            f551c = hVar;
            hVar.b();
        }
    }

    public static g a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f550a == null) {
            synchronized (g.class) {
                if (f550a == null) {
                    f550a = new g(context2);
                }
            }
        }
        return f550a;
    }

    public static JSONObject a(long j) {
        h hVar = f551c;
        if (hVar == null) {
            return null;
        }
        return hVar.a(j).a();
    }

    public static JSONArray c() {
        h hVar = f551c;
        if (hVar == null) {
            return null;
        }
        return hVar.c();
    }

    public static void d() {
        if (f550a == null || f550a.f552b == null) {
            return;
        }
        f550a.f552b.c();
    }

    public static void e() {
        if (f550a == null || f550a.f552b == null) {
            return;
        }
        f550a.f552b.f();
    }

    public static void f() {
        if (f550a == null || f550a.f552b == null) {
            return;
        }
        f550a.f552b.e();
    }

    public void a() {
        this.f552b.a();
    }

    public void b() {
        this.f552b.b();
    }
}
