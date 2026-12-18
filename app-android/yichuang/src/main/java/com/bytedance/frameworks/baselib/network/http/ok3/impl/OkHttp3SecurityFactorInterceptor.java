package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import glide.aa;
import glide.ac;
import glide.s_;
import glide.u_;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class OkHttp3SecurityFactorInterceptor implements u {
    public ac intercept(u.a aVar) throws IOException {
        u.a aVar2 = (u.a) ZeusTransformUtils.wrapperContextForParams(aVar, u.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        aa a = aVar2.a();
        Map<String, String> tryAddSecurityFactor = NetworkParams.tryAddSecurityFactor(a.a().toString(), a.c().e());
        if (tryAddSecurityFactor == null) {
            return aVar2.a(a);
        }
        aa.a aVar3 = new aa.a();
        aVar3.a(a.a());
        aVar3.a(a.b(), a.d());
        aVar3.a(a.e());
        s.a d = a.c().d();
        Iterator<Map.Entry<String, String>> it = tryAddSecurityFactor.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            d.a((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        aVar3.a(d.a());
        return aVar2.a(aVar3.c());
    }
}
