package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.e.h;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class b {
    public static synchronized Map<String, String> a(Context context, Map<String, String> map) {
        HashMap hashMap;
        synchronized (b.class) {
            hashMap = new HashMap();
            String c = f.c.c.a.a.a.b.c(map, "tid", "");
            String c2 = f.c.c.a.a.a.b.c(map, "utdid", "");
            String c3 = f.c.c.a.a.a.b.c(map, "userId", "");
            String c4 = f.c.c.a.a.a.b.c(map, "appName", "");
            String c5 = f.c.c.a.a.a.b.c(map, "appKeyClient", "");
            String c6 = f.c.c.a.a.a.b.c(map, "tmxSessionId", "");
            String f = h.f(context);
            String c7 = f.c.c.a.a.a.b.c(map, "sessionId", "");
            hashMap.put("AC1", c);
            hashMap.put("AC2", c2);
            hashMap.put("AC3", "");
            hashMap.put("AC4", f);
            hashMap.put("AC5", c3);
            hashMap.put("AC6", c6);
            hashMap.put("AC7", "");
            hashMap.put("AC8", c4);
            hashMap.put("AC9", c5);
            if (f.c.c.a.a.a.b.g(c7)) {
                hashMap.put("AC10", c7);
            }
        }
        return hashMap;
    }
}
