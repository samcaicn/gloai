package com.ss.android.b;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.bytedance.android.openbroadcast.plugin.NetWorkUtilsHook;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: LinkSelector.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class b {

    /* renamed from: d, reason: collision with root package name */
    private static b f169d = new b();
    private static Context h;
    private Map<String, a> a = new ConcurrentHashMap();
    private Map<Pattern, String> b = new LinkedHashMap();
    private boolean c = false;

    /* renamed from: e, reason: collision with root package name */
    private long f170e = 300000;

    /* renamed from: f, reason: collision with root package name */
    private int f171f = 10000;

    /* renamed from: g, reason: collision with root package name */
    private com.ss.android.b.c_.a f172g;

    private b() {
    }

    public static b a() {
        d();
        if (f169d == null) {
            f169d = new b();
        }
        return f169d;
    }

    public boolean b() {
        return this.c;
    }

    public void a(String str) {
        if (b()) {
            Iterator<Map.Entry<String, a>> it = this.a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (entry.getValue() != null) {
                    ((a) ZeusTransformUtils.preCheckCast(entry.getValue(), a.class, "com.byted.broadcast.lite")).a(str);
                }
            }
        }
    }

    public void b(String str) {
        if (b()) {
            c.a("LinkSelector", "on link api success:" + str);
        }
    }

    public void a(String str, Exception exc) {
        if (b() && c()) {
            c.b("LinkSelector", "on link api error:" + str);
            a(str);
        }
    }

    public void a(com.ss.android.b.c_.b bVar) {
        com.ss.android.b.c_.a aVar = this.f172g;
        if (aVar != null) {
            aVar.a(bVar);
        }
    }

    public static boolean c() {
        Context context = h;
        if (context == null) {
            return true;
        }
        try {
            NetworkInfo activeNetworkInfo = NetWorkUtilsHook.getActiveNetworkInfo((ConnectivityManager) ZeusTransformUtils.preCheckCast(context.getSystemService("connectivity"), ConnectivityManager.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
            if (activeNetworkInfo != null) {
                if (activeNetworkInfo.isAvailable()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            c.b("LinkSelector", "isNetworkAvailable:" + e2.toString());
            return false;
        }
    }

    private static void d() {
        if (h == null) {
            throw new IllegalStateException("LinkSelector may not been initialize! call init() in Application.onCreate() or make sure init() has been called before getInstance().");
        }
    }
}
