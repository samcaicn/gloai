package com.apm.insight;

import com.apm.insight.l.j;
import com.apm.insight.runtime.n;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class c {
    public c() {
        com.apm.insight.f.a.a();
    }

    public void a(String str) {
        a(str, "EnsureNotReachHere", null);
    }

    public void a(String str, String str2, Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        if (g.i().isEnsureEnable()) {
            com.apm.insight.f.b.a(Thread.currentThread().getStackTrace(), 5, str, str2, (Map<String, String>) map2);
        }
    }

    public void a(String str, Throwable th) {
        n.a(th, str);
    }

    public void a(Throwable th, String str) {
        if (a(th)) {
            com.apm.insight.f.b.a(th, str, true);
        }
    }

    public boolean a(Throwable th) {
        return g.i().isEnsureEnable() && !j.a(th);
    }
}
