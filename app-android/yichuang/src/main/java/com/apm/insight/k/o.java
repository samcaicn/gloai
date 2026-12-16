package com.apm.insight.k;

import android.content.Context;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    private static File f706a = null;

    /* renamed from: b, reason: collision with root package name */
    private static volatile boolean f707b = false;

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f708c = false;
    private static String d = "exception_modules";
    private static String e = "npth";
    private static Map<String, String> f;

    public static void a(String str) {
        if (f == null) {
            f = new HashMap();
        }
        f.put(str, String.valueOf(System.currentTimeMillis()));
    }

    public static void a(boolean z, JSONArray jSONArray) {
        try {
            com.apm.insight.l.i.a(new File(com.apm.insight.l.o.j((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "apminsight/configCrash/configFile"), jSONArray, false);
        } catch (IOException unused) {
        }
        try {
            com.apm.insight.l.i.a(g(), f);
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a() {
        return f707b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean a(boolean z) {
        File g = g();
        try {
            Map<String, String> map = f;
            if (map == null) {
                map = com.apm.insight.l.i.e(g);
            }
            f = map;
            if (map == null) {
                f = new HashMap();
                return true;
            }
            if (map.size() < com.apm.insight.entity.b.c()) {
                return true;
            }
            Iterator<String> it = com.apm.insight.entity.b.d().iterator();
            while (it.hasNext()) {
                if (!f.containsKey((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"))) {
                    return true;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            boolean z2 = false;
            Iterator<Map.Entry<String, String>> it2 = f.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                try {
                    long longValue = Long.decode((String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")).longValue();
                    if (com.apm.insight.runtime.e.b((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"))) {
                        if (currentTimeMillis - longValue > com.apm.insight.runtime.e.e((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"))) {
                            z2 = true;
                        }
                    }
                } catch (Throwable th) {
                    com.apm.insight.l.q.a(th);
                }
            }
            com.apm.insight.l.q.a((Object) (z2 ? "config should be updated" : "config should not be updated"));
            return z2;
        } catch (Throwable th2) {
            Log.e("npth", NotificationCompat.CATEGORY_ERROR, th2);
            return true;
        }
    }

    public static boolean b() {
        return f708c;
    }

    public static void c() {
        try {
            if (!f707b && com.apm.insight.runtime.p.e()) {
                f708c = true;
                File file = new File(com.apm.insight.l.o.j((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "apminsight/configCrash/configFile");
                if (file.exists()) {
                    com.apm.insight.runtime.a.a(new JSONArray(com.apm.insight.l.i.c(file)), false);
                    f707b = true;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void d() {
        c();
        if (a(false)) {
            a.a();
        }
    }

    public static void e() {
        com.apm.insight.runtime.q.b().a(new Runnable() { // from class: com.apm.insight.k.o.1
            @Override // java.lang.Runnable
            public void run() {
                o.c();
                if (o.a(false)) {
                    a.a();
                }
            }
        });
    }

    public static void f() {
        Map<String, String> map = f;
        if (map != null) {
            map.clear();
        }
    }

    private static File g() {
        if (f706a == null) {
            f706a = new File(com.apm.insight.l.o.j((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.apm.insight.g.g(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")), "apminsight/configCrash/configInvalid");
        }
        return f706a;
    }
}
