package com.bytedance.android.livesdk.message;

import android.text.TextUtils;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;
import java.util.Map;

/* compiled from: LiveMessageMonitor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class g {
    private static final Map<String, Object> a = new HashMap();

    public static void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("error_code", IHostAction.IBeautyValueChangeService.GENDER_MALE);
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put("stack_trace", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("error_msg", str);
        }
        com.bytedance.android.live.core.c.f.a(com.bytedance.android.live.core.c.e.b("ttlive_fetch_message"), 1, hashMap);
        a(com.bytedance.android.live.core.c.e.b("ttlive_fetch_message"), hashMap);
    }

    public static void a(Throwable th, String str) {
        HashMap hashMap = new HashMap();
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        hashMap.put("error_code", IHostAction.IBeautyValueChangeService.GENDER_FEMALE);
        hashMap.put("method_name", str);
        hashMap.put("error_msg", th.getMessage());
        hashMap.put("stack_trace", stringWriter.toString());
        com.bytedance.android.live.core.c.f.a(com.bytedance.android.live.core.c.e.b("ttlive_fetch_message"), 1, hashMap);
        a(com.bytedance.android.live.core.c.e.b("ttlive_fetch_message"), hashMap);
    }

    private static void a(String str, Map<String, Object> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        map2.put("event_name", str.toUpperCase());
        com.bytedance.android.livesdk.u.j.b().c("ttlive_msg", map2);
    }

    public static void a(String str, String str2, long j) {
        Map<String, Object> map = a;
        map.put("event_name", str);
        map.put("method", str2);
        map.put("msg_id", Long.valueOf(j));
        com.bytedance.android.livesdk.u.j.b().b("ttlive_msg", map);
    }
}
