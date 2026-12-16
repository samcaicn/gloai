package com.bytedance.android.livesdk.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LiveLogDataHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class g {
    public static g a;
    private Map<String, String> b = new HashMap();

    public static synchronized g a() {
        g gVar;
        synchronized (g.class) {
            if (a == null) {
                a = new g();
            }
            gVar = a;
        }
        return gVar;
    }

    private g() {
    }

    public void a(long j, String str, String str2) {
        this.b.put(j + str, str2);
    }

    public String a(long j, String str) {
        String str2 = j + str;
        return this.b.containsKey(str2) ? (String) ZeusTransformUtils.preCheckCast(this.b.get(str2), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
    }

    public boolean b(long j, String str) {
        return this.b.containsKey(j + str);
    }
}
