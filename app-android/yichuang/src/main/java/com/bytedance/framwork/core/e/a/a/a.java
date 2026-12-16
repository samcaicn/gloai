package com.bytedance.framwork.core.e.a.a;

import android.os.Process;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.framwork.core.e.a.c.d;
import com.bytedance.framwork.core.e.a.k;
import com.bytedance.framwork.core.e.c.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: HeaderManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static volatile a a;
    private ConcurrentHashMap<Long, ConcurrentHashMap<Long, JSONObject>> b = new ConcurrentHashMap<>();
    private volatile boolean c = false;

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public long a(long j, JSONObject jSONObject) {
        long c = c();
        if (!this.b.containsKey(Long.valueOf(j))) {
            this.b.put(Long.valueOf(j), new ConcurrentHashMap<>());
        }
        ((ConcurrentHashMap) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(j)), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(Long.valueOf(c), jSONObject);
        String b = b(j, c);
        if (k.d()) {
            d.a("APM-SDK", "header init:" + j + ":" + b + " " + jSONObject);
        }
        b.a().a(b, c.a(jSONObject));
        b();
        return c;
    }

    private synchronized void b() {
        if (this.c) {
            return;
        }
        this.c = true;
        b.a().b();
    }

    public JSONObject a(long j, long j2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(j)), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (concurrentHashMap != null && concurrentHashMap.containsKey(Long.valueOf(j2))) {
            return (JSONObject) ZeusTransformUtils.preCheckCast(concurrentHashMap.get(Long.valueOf(j2)), JSONObject.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        JSONObject a2 = b.a().a(b(j, j2));
        if (k.d()) {
            d.a("APM-SDK", "header init:" + j + ":" + j2 + " " + b(j, j2));
        }
        if (!this.b.containsKey(Long.valueOf(j))) {
            this.b.put(Long.valueOf(j), new ConcurrentHashMap<>());
        }
        if (a2 != null) {
            ((ConcurrentHashMap) ZeusTransformUtils.preCheckCast(this.b.get(Long.valueOf(j)), ConcurrentHashMap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(Long.valueOf(j2), a2);
        } else {
            a2 = k.a(j);
        }
        if (a2 == null) {
            d.c("APM-SDK", "header==null " + j);
        }
        return a2;
    }

    private static long c() {
        return (System.currentTimeMillis() << 16) | Process.myPid();
    }

    private String b(long j, long j2) {
        return j + "_" + j2;
    }
}
