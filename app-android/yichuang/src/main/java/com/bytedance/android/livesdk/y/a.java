package com.bytedance.android.livesdk.y;

import com.bytedance.android.live.core.c.e;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;

/* compiled from: LiveFollowMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    private static String a(String str) {
        return e.a(str);
    }

    private static String b(String str) {
        return e.b(str);
    }

    public static void a(int i, int i2, String str, String str2, long j) {
        String str3 = i == 1 ? "ttlive_follow" : "ttlive_unfollow";
        HashMap hashMap = new HashMap();
        hashMap.put("proponent_id", str);
        hashMap.put("adopter_id", str2);
        hashMap.put("follow_status", Integer.valueOf(i2));
        hashMap.put(IPerformanceManager.Params.room_id, Long.valueOf(j));
        f.a(a(str3), 0, hashMap);
    }

    public static void a(int i, String str, String str2, long j, Throwable th) {
        String str3;
        String str4 = i == 1 ? "ttlive_follow" : "ttlive_unfollow";
        HashMap hashMap = new HashMap();
        hashMap.put("proponent_id", str);
        hashMap.put("adopter_id", str2);
        hashMap.put(IPerformanceManager.Params.room_id, Long.valueOf(j));
        if (th != null) {
            str3 = th.getMessage();
            if (ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.c.a.class)) {
                hashMap.put("error_code", Integer.valueOf(((com.bytedance.android.live.base.c.a) ZeusTransformUtils.preCheckCast(th, com.bytedance.android.live.base.c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b()));
            }
        } else {
            str3 = "";
        }
        hashMap.put("error_msg", str3);
        f.a(a(str4), 1, hashMap);
        f.a(b(str4), 1, hashMap);
    }
}
