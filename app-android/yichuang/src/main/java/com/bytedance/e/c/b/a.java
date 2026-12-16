package com.bytedance.e.c.b;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.e.c.d.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: UrlSecLinkCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static long a;
    private static a b;
    private Map<String, C0059a> c = new ConcurrentHashMap();
    private SharedPreferences d;

    private a() {
        SharedPreferences sharedPreferences = ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.e.c.a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getSharedPreferences("sec_config", 0);
        this.d = sharedPreferences;
        a = sharedPreferences.getLong("valid_time", 900000L);
    }

    public static a a() {
        if (b == null) {
            synchronized (a.class) {
                if (b == null) {
                    b = new a();
                }
            }
        }
        return b;
    }

    public void a(long j) {
        if (j >= 0 && j != a) {
            a = j;
            this.d.edit().putLong("valid_time", j).apply();
        }
    }

    public void a(String str, b bVar) {
        this.c.put(str, new C0059a(bVar));
    }

    public void a(String str) {
        this.c.remove(str);
        this.c.remove(str + "/");
    }

    public boolean b(String str) {
        boolean d = d(str);
        boolean d2 = str.length() > 0 ? d(str.substring(0, str.length() - 1)) : false;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("/");
        return d || d2 || d(sb.toString());
    }

    private boolean d(String str) {
        C0059a c0059a = (C0059a) ZeusTransformUtils.preCheckCast(this.c.get(str), C0059a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (c0059a == null) {
            return false;
        }
        if (System.currentTimeMillis() - c0059a.a <= a) {
            return true;
        }
        com.bytedance.e.c.e.b.b("UrlSecLinkCache", "UrlSecLinkCache url : " + str + " exceed the time limit.");
        a(str);
        return false;
    }

    public b c(String str) {
        if (!b(str)) {
            return null;
        }
        C0059a c0059a = (C0059a) ZeusTransformUtils.preCheckCast(this.c.get(str), C0059a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (c0059a == null) {
            if (str.length() > 0) {
                C0059a c0059a2 = (C0059a) ZeusTransformUtils.preCheckCast(this.c.get(str.substring(0, str.length() - 1)), C0059a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (c0059a2 != null) {
                    return c0059a2.b;
                }
            }
            if (str.length() <= 0) {
                return null;
            }
            C0059a c0059a3 = (C0059a) ZeusTransformUtils.preCheckCast(this.c.get(str + "/"), C0059a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (c0059a3 != null) {
                return c0059a3.b;
            }
            return null;
        }
        return c0059a.b;
    }

    /* compiled from: UrlSecLinkCache.java */
    /* renamed from: com.bytedance.e.c.b.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class C0059a {
        private long a = System.currentTimeMillis();
        private b b;

        C0059a(b bVar) {
            this.b = bVar;
        }
    }
}
