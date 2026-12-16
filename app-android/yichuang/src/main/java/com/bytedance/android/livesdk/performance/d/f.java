package com.bytedance.android.livesdk.performance.d;

import com.bytedance.android.livesdk.performance.PerformanceCacheData;
import com.bytedance.android.livesdk.performance.i;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: ModulesParamsComposer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class f implements com.bytedance.android.livesdk.performance.b {
    private com.bytedance.android.livesdk.performance.i a;

    public f(com.bytedance.android.livesdk.performance.i iVar) {
        this.a = iVar;
    }

    @Override // com.bytedance.android.livesdk.performance.b
    public void a(Map<String, String> map, PerformanceCacheData performanceCacheData) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (map2 == null || this.a == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            Iterator<i.a> it = this.a.a().iterator();
            while (it.hasNext()) {
                i.a aVar = (i.a) ZeusTransformUtils.preCheckCast(it.next(), i.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                jSONObject.put(aVar.a(), aVar.c());
            }
        } catch (Exception unused) {
        }
        map2.put(IPerformanceManager.Params.modules, jSONObject.toString());
    }
}
