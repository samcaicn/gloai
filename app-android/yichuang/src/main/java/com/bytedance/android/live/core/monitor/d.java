package com.bytedance.android.live.core.monitor;

import com.bytedance.android.live.core.b.a;
import java.util.HashMap;

/* compiled from: LiveImageMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class d {
    private static String a(String str) {
        return e.a(str);
    }

    private static String b(String str) {
        return e.b(str);
    }

    public static void a(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put("load_duration", Long.valueOf(j));
        hashMap.put("cache_key_with_host", Boolean.valueOf(z));
        f.a(a("ttlive_image_load_status"), 0, j, hashMap);
        a.c("LiveImageMonitor", "ImageLoadSuccess, url=" + str);
    }

    public static void b(String str, long j, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put("load_duration", Long.valueOf(j));
        hashMap.put("cache_key_with_host", Boolean.valueOf(z));
        f.a(a("ttlive_image_load_status"), 0, -1L, hashMap);
    }

    public static void a(String str, String str2, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("url", str);
        hashMap.put("error_msg", str2);
        hashMap.put("load_duration", -1);
        hashMap.put("cache_key_with_host", Boolean.valueOf(z));
        f.a(a("ttlive_image_load_status"), 1, 0L, hashMap);
        f.a(b("ttlive_image_load_status"), 1, 0L, hashMap);
        a.e("LiveImageMonitor", "ImageLoadFail, url=" + str + ", msg=" + str2);
    }
}
