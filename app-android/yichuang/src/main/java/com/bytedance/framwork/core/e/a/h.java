package com.bytedance.framwork.core.e.a;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: Monitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class h {
    private static ConcurrentHashMap<Long, Long> a = new ConcurrentHashMap<>();
    private static j c;
    private volatile boolean b = false;

    public static h a() {
        return a.a;
    }

    public void a(long j, JSONObject jSONObject) {
        try {
            if (!a.containsKey(Long.valueOf(j))) {
                a.put(Long.valueOf(j), Long.valueOf(com.bytedance.framwork.core.e.a.a.a.a().a(j, k.a(j))));
            }
            b();
            try {
                if (jSONObject.getJSONObject("_debug_self") == null) {
                    jSONObject.put("_debug_self", new JSONObject());
                }
                new JSONObject().put("sdk_report_from", "apm6");
            } catch (Exception unused) {
            }
            if (k.d()) {
                com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "record:" + j + " " + jSONObject);
            }
            c.a(j, ((Long) ZeusTransformUtils.preCheckCast(a.get(Long.valueOf(j)), Long.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).longValue(), jSONObject);
        } catch (Throwable th) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "record", th);
        }
    }

    private synchronized void b() {
        if (this.b) {
            return;
        }
        this.b = true;
        if (k.d()) {
            com.bytedance.framwork.core.e.a.c.d.a("APM-SDK", "Initializing SlardarHandler...");
        }
        c = new j(com.bytedance.framwork.core.e.a.a.c(), com.bytedance.framwork.core.e.a.a.d());
        e.a().a(c);
        e.a().b();
        f.a().b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Monitor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class a {
        private static final h a = new h();
    }
}
