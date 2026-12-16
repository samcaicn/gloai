package com.monitor.cloudmessage.f;

import com.monitor.cloudmessage.h.d;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommandReportUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    public static void a(String str, String str2, String str3, int i, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (d.a()) {
            d.b("ApmInsight", "report: commandId=".concat(String.valueOf(str2)), ", message=".concat(String.valueOf(str3)), ", code=".concat(String.valueOf(i)), ", specificParams=".concat(String.valueOf(map2)));
        }
        com.monitor.cloudmessage.g.b.b bVar = new com.monitor.cloudmessage.g.b.b(str, str2, map2 != null ? new HashMap(map2) : null);
        bVar.a(i);
        bVar.a(str3);
        com.monitor.cloudmessage.g.a.a(bVar);
    }

    public static void a(String str, com.monitor.cloudmessage.c.a aVar, String str2) {
        a(str2, aVar.c, str, 0, null);
    }
}
