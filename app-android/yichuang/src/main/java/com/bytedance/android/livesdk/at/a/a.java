package com.bytedance.android.livesdk.at.a;

import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.n;
import com.bytedance.android.live.core.c.e;
import com.bytedance.android.live.core.c.f;
import com.bytedance.android.livesdk.u.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: RechargeMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class a {
    public static void a(int i, long j, Map<String, Object> map) {
        f.a(e.a("ttlive_charge_current_diamond_status"), i, j, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public static void b(int i, long j, Map<String, Object> map) {
        f.a(e.b("ttlive_charge_current_diamond_status"), i, j, (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public static n a(final String str) {
        return new n() { // from class: com.bytedance.android.livesdk.at.a.a.1
            public void a(HashMap<String, Object> hashMap) {
                f.a(e.a(str), 0, hashMap);
            }

            public void a(long j, HashMap<String, Object> hashMap) {
                f.a(e.a(str), 1, j, hashMap);
            }

            public void b(long j, HashMap<String, Object> hashMap) {
                f.a(e.a(str), 2, j, hashMap);
                f.a(e.b(str), 2, j, hashMap);
                com.bytedance.android.livesdk.u.a.a.a().a(b.k.n, str, 1, hashMap);
            }

            public void c(long j, HashMap<String, Object> hashMap) {
                f.a(e.a(str), 3, j, hashMap);
            }
        };
    }

    public static int a(h hVar) {
        h hVar2 = (h) ZeusTransformUtils.wrapperContextForParams(hVar, h.class, "com.byted.broadcast.lite");
        return (hVar2.getUserHonor() == null || hVar2.getUserHonor().f() != 0) ? 0 : 1;
    }
}
