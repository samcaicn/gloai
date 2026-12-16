package com.alipay.apmobilesecuritysdk.d;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_15_035.dex */
public final class d {
    public static synchronized Map<String, String> a() {
        HashMap hashMap;
        synchronized (d.class) {
            hashMap = new HashMap();
            try {
                new com.alipay.apmobilesecuritysdk.c.b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    public static synchronized Map<String, String> a(Context context) {
        HashMap hashMap;
        synchronized (d.class) {
            f.c.c.a.a.d.d a = f.c.c.a.a.d.d.a();
            f.c.c.a.a.d.b e = f.c.c.a.a.d.b.e();
            hashMap = new HashMap();
            hashMap.put("AE1", a.d());
            StringBuilder sb = new StringBuilder();
            sb.append(a.e() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a.c(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", a.f());
            hashMap.put("AE5", a.g());
            hashMap.put("AE6", a.h());
            hashMap.put("AE7", a.i());
            hashMap.put("AE8", a.j());
            hashMap.put("AE9", a.k());
            hashMap.put("AE10", a.l());
            hashMap.put("AE11", a.m());
            hashMap.put("AE12", a.n());
            hashMap.put("AE13", a.o());
            hashMap.put("AE14", a.p());
            hashMap.put("AE15", a.q());
            hashMap.put("AE21", e.s());
        }
        return hashMap;
    }
}
